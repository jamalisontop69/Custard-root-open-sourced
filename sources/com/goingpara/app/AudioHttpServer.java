package com.goingpara.app;

import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
final class AudioHttpServer {
    private static final int MAX_HEADER_LINES = 64;
    private static final String YT_PLAYER_HTML = "<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><style>html,body{margin:0;background:#000;overflow:hidden}#yt{width:100vw;height:100vh}</style></head><body><div id=\"yt\"></div><script>var q=new URLSearchParams(location.search);var vid=q.get('v')||'';function send(t,d){try{var o={src:'gp-yt',type:t};if(d){for(var k in d)o[k]=d[k];}parent.postMessage(o,'*');}catch(e){}}var player,ready=false;function onApi(){player=new YT.Player('yt',{videoId:vid,width:'320',height:'180',playerVars:{autoplay:1,controls:0,playsinline:1,disablekb:1,iv_load_policy:3,modestbranding:1,rel:0,fs:0,enablejsapi:1,origin:location.origin},events:{onReady:function(){ready=true;send('ready',{duration:player.getDuration()});if(vid){try{player.loadVideoById(vid);player.playVideo();}catch(e){}}},onStateChange:function(e){send('state',{state:e.data,duration:player.getDuration()});},onError:function(e){send('error',{code:e.data});}}});}var tag=document.createElement('script');tag.src='https://www.youtube.com/iframe_api';document.head.appendChild(tag);window.onYouTubeIframeAPIReady=onApi;setInterval(function(){if(ready&&player&&player.getCurrentTime){try{send('time',{cur:player.getCurrentTime()||0,dur:player.getDuration()||0});}catch(e){}}},500);window.addEventListener('message',function(ev){var d=ev.data;if(!d||d.src!=='gp-yt-parent')return;if(!ready)return;try{if(d.cmd==='play'){if(d.id){player.loadVideoById(d.id);}player.playVideo();}else if(d.cmd==='pause'){player.pauseVideo();}else if(d.cmd==='seek'){player.seekTo(Number(d.t)||0,true);}else if(d.cmd==='volume'){var v=Number(d.v);if(v>0){player.unMute();player.setVolume(v);}else{player.mute();}}else if(d.cmd==='load'){player.loadVideoById(d.id);}else if(d.cmd==='stop'){player.stopVideo();}}catch(e){send('error',{code:'cmd'});}});</script></body></html>";
    private final Resolver resolver;
    private volatile boolean running = true;
    private final String token = UUID.randomUUID().toString().replace("-", "");
    private final ServerSocket server = new ServerSocket(0, 16, InetAddress.getByName("127.0.0.1"));

    interface Resolver {
        File resolve(String str);
    }

    AudioHttpServer(Resolver resolver) throws IOException {
        this.resolver = resolver;
        Thread thread = new Thread(new Runnable() { // from class: com.goingpara.app.AudioHttpServer.1
            @Override // java.lang.Runnable
            public void run() {
                AudioHttpServer.this.acceptLoop();
            }
        }, "custard-audio-http");
        thread.setDaemon(true);
        thread.start();
    }

    String ytPlayerUrl() {
        try {
            return "http://127.0.0.1:" + this.server.getLocalPort() + "/yt/" + this.token + "/player";
        } catch (Throwable unused) {
            return "";
        }
    }

    String proxyUrl(String str) {
        try {
            return "http://127.0.0.1:" + this.server.getLocalPort() + "/y/" + this.token + "/" + URLEncoder.encode(str, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    String urlFor(String str) {
        try {
            return "http://127.0.0.1:" + this.server.getLocalPort() + "/a/" + this.token + "/" + URLEncoder.encode(str, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    void stop() {
        this.running = false;
        try {
            this.server.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acceptLoop() {
        final Socket socketAccept;
        while (this.running) {
            try {
                socketAccept = this.server.accept();
                try {
                    Thread thread = new Thread(new Runnable() { // from class: com.goingpara.app.AudioHttpServer.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AudioHttpServer.this.handle(socketAccept);
                        }
                    }, "custard-audio-req");
                    thread.setDaemon(true);
                    thread.start();
                } catch (Throwable unused) {
                    if (!this.running) {
                        return;
                    }
                    if (socketAccept != null) {
                        try {
                            socketAccept.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            } catch (Throwable unused3) {
                socketAccept = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f7 A[Catch: NumberFormatException -> 0x0207, all -> 0x02df, TRY_LEAVE, TryCatch #4 {NumberFormatException -> 0x0207, blocks: (B:89:0x01bd, B:105:0x01f7, B:92:0x01c9, B:94:0x01d5), top: B:182:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0202  */
    /* JADX WARN: Code duplicated, block: B:109:0x0205  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ec  */
    public void handle(Socket socket) {
        String str;
        boolean z2;
        long jMax;
        long j2;
        int i2;
        long j3;
        String line;
        try {
            try {
                socket.setSoTimeout(8000);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream(), "ISO-8859-1"));
                String line2 = bufferedReader.readLine();
                if (line2 == null) {
                    try {
                        socket.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                String strTrim = null;
                for (int i3 = 0; i3 < MAX_HEADER_LINES && (line = bufferedReader.readLine()) != null && line.length() != 0; i3++) {
                    int iIndexOf = line.indexOf(58);
                    if (iIndexOf > 0 && line.substring(0, iIndexOf).trim().equalsIgnoreCase("Range")) {
                        strTrim = line.substring(iIndexOf + 1).trim();
                    }
                }
                String[] strArrSplit = line2.split(" ");
                if (strArrSplit.length < 2) {
                    sendError(socket, 400, "Bad request");
                    try {
                        socket.close();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                String str4 = "/yt/" + this.token + "/";
                if (str3.startsWith(str4)) {
                    String strSubstring = str3.substring(str4.length());
                    int iIndexOf2 = strSubstring.indexOf(63);
                    if (iIndexOf2 >= 0) {
                        strSubstring = strSubstring.substring(0, iIndexOf2);
                    }
                    if (strSubstring.equals("player")) {
                        sendYtPlayer(socket, "HEAD".equalsIgnoreCase(str2));
                    } else {
                        sendError(socket, 404, "Not found");
                    }
                    try {
                        socket.close();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                String str5 = "/y/" + this.token + "/";
                if (str3.startsWith(str5)) {
                    String strSubstring2 = str3.substring(str5.length());
                    int iIndexOf3 = strSubstring2.indexOf(63);
                    if (iIndexOf3 >= 0) {
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    }
                    try {
                        proxyStream(socket, str2, URLDecoder.decode(strSubstring2, "UTF-8"), strTrim);
                        try {
                            socket.close();
                            return;
                        } catch (Throwable unused4) {
                            return;
                        }
                    } catch (Throwable unused5) {
                        sendError(socket, 400, "Bad url");
                        try {
                            socket.close();
                            return;
                        } catch (Throwable unused6) {
                            return;
                        }
                    }
                }
                String str6 = "/a/" + this.token + "/";
                if (!str3.startsWith(str6)) {
                    sendError(socket, 403, "Forbidden");
                    try {
                        socket.close();
                        return;
                    } catch (Throwable unused7) {
                        return;
                    }
                }
                String strSubstring3 = str3.substring(str6.length());
                int iIndexOf4 = strSubstring3.indexOf(63);
                if (iIndexOf4 >= 0) {
                    strSubstring3 = strSubstring3.substring(0, iIndexOf4);
                }
                try {
                    try {
                        File fileResolve = this.resolver.resolve(URLDecoder.decode(strSubstring3, "UTF-8"));
                        if (fileResolve == null) {
                            sendError(socket, 404, "Not found");
                            try {
                                socket.close();
                                return;
                            } catch (Throwable unused8) {
                                return;
                            }
                        }
                        long length = fileResolve.length();
                        if (length <= 0) {
                            sendError(socket, 404, "Empty");
                            try {
                                socket.close();
                                return;
                            } catch (Throwable unused9) {
                                return;
                            }
                        }
                        long jMin = length - 1;
                        if (strTrim == null || !strTrim.toLowerCase(Locale.US).startsWith("bytes=")) {
                            str = "HEAD";
                            z2 = false;
                            jMax = 0;
                        } else {
                            String strTrim2 = strTrim.substring(6).trim();
                            int iIndexOf5 = strTrim2.indexOf(44);
                            if (iIndexOf5 >= 0) {
                                strTrim2 = strTrim2.substring(0, iIndexOf5);
                            }
                            int iIndexOf6 = strTrim2.indexOf(45);
                            if (iIndexOf6 >= 0) {
                                String strTrim3 = strTrim2.substring(0, iIndexOf6).trim();
                                String strTrim4 = strTrim2.substring(iIndexOf6 + 1).trim();
                                try {
                                    try {
                                        if (strTrim3.length() == 0) {
                                            long j4 = Long.parseLong(strTrim4);
                                            str = "HEAD";
                                            if (j4 > 0) {
                                                jMax = Math.max(0L, length - j4);
                                            } else {
                                                jMax = 0;
                                            }
                                            j3 = 0;
                                            if (jMax < j3) {
                                                jMax = 0;
                                            }
                                            if (jMin >= length) {
                                                jMin = jMin;
                                            }
                                            if (jMax > jMin) {
                                                sendError(socket, 416, "Range not satisfiable");
                                                try {
                                                    socket.close();
                                                    return;
                                                } catch (Throwable unused10) {
                                                    return;
                                                }
                                            }
                                            jMin = jMin;
                                            z2 = true;
                                        } else {
                                            str = "HEAD";
                                            long j5 = Long.parseLong(strTrim3);
                                            if (strTrim4.length() > 0) {
                                                j3 = 0;
                                                jMin = Math.min(jMin, Long.parseLong(strTrim4));
                                                jMax = j5;
                                            } else {
                                                jMax = j5;
                                            }
                                            if (jMax < j3) {
                                                jMax = 0;
                                            }
                                            if (jMin >= length) {
                                                jMin = jMin;
                                            }
                                            if (jMax > jMin) {
                                                sendError(socket, 416, "Range not satisfiable");
                                                socket.close();
                                                return;
                                            } else {
                                                jMin = jMin;
                                                z2 = true;
                                            }
                                        }
                                        j3 = 0;
                                        if (jMax < j3) {
                                            jMax = 0;
                                        }
                                        if (jMin >= length) {
                                            jMin = jMin;
                                        }
                                        if (jMax > jMin) {
                                            sendError(socket, 416, "Range not satisfiable");
                                            socket.close();
                                            return;
                                        } else {
                                            jMin = jMin;
                                            z2 = true;
                                        }
                                    } catch (NumberFormatException unused11) {
                                        z2 = false;
                                        jMax = 0;
                                    }
                                } catch (NumberFormatException unused12) {
                                    str = "HEAD";
                                }
                            } else {
                                str = "HEAD";
                                z2 = false;
                                jMax = 0;
                            }
                        }
                        long j6 = (jMin - jMax) + 1;
                        OutputStream outputStream = socket.getOutputStream();
                        StringBuilder sb = new StringBuilder();
                        sb.append(z2 ? "HTTP/1.1 206 Partial Content\r\n" : "HTTP/1.1 200 OK\r\n");
                        sb.append("Content-Type: ");
                        sb.append(mimeFor(fileResolve.getName()));
                        sb.append("\r\n");
                        sb.append("Accept-Ranges: bytes\r\n");
                        sb.append("Access-Control-Allow-Origin: *\r\n");
                        sb.append("Content-Length: ");
                        sb.append(j6);
                        sb.append("\r\n");
                        if (z2) {
                            sb.append("Content-Range: bytes ");
                            sb.append(jMax);
                            sb.append('-');
                            sb.append(jMin);
                            sb.append('/');
                            sb.append(length);
                            sb.append("\r\n");
                        }
                        sb.append("Cache-Control: no-store\r\n");
                        sb.append("Connection: close\r\n\r\n");
                        outputStream.write(sb.toString().getBytes("ISO-8859-1"));
                        if (!str.equalsIgnoreCase(str2)) {
                            FileInputStream fileInputStream = new FileInputStream(fileResolve);
                            long j7 = 0;
                            while (true) {
                                if (j7 >= jMax) {
                                    j2 = 0;
                                    break;
                                }
                                try {
                                    long jSkip = fileInputStream.skip(jMax - j7);
                                    j2 = 0;
                                    if (jSkip <= 0) {
                                        break;
                                    } else {
                                        j7 += jSkip;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable unused13) {
                                    }
                                    throw th;
                                }
                            }
                            byte[] bArr = new byte[32768];
                            while (j6 > j2 && (i2 = fileInputStream.read(bArr, 0, (int) Math.min(32768, j6))) > 0) {
                                outputStream.write(bArr, 0, i2);
                                j6 -= (long) i2;
                            }
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused14) {
                            }
                        }
                        try {
                            outputStream.flush();
                        } catch (Throwable unused15) {
                        }
                        socket.close();
                        return;
                    } catch (Throwable unused16) {
                        socket.close();
                    }
                } catch (Throwable unused17) {
                    sendError(socket, 400, "Bad path");
                    try {
                        socket.close();
                        return;
                    } catch (Throwable unused18) {
                        return;
                    }
                }
            } catch (Throwable unused19) {
            }
            return;
        } catch (Throwable unused20) {
            return;
        }
        socket.close();
    }

    private void proxyStream(Socket socket, String str, String str2, String str3) {
        String str4;
        String str5;
        HttpURLConnection httpURLConnection = null;
        try {
            if (str2 != null) {
                try {
                    if (str2.startsWith("https://")) {
                        URL url = new URL(str2);
                        String lowerCase = url.getHost() == null ? "" : url.getHost().toLowerCase(Locale.US);
                        if (!lowerCase.endsWith(".googlevideo.com") && !lowerCase.equals("googlevideo.com")) {
                            sendError(socket, 403, "Host not allowed");
                            return;
                        }
                        StringBuilder sb = new StringBuilder("proxy req ");
                        sb.append(str);
                        sb.append(" host=");
                        sb.append(lowerCase);
                        sb.append(" range=");
                        sb.append(str3);
                        sb.append(" q=");
                        if (str2.contains("c=IOS")) {
                            str4 = "IOS";
                        } else {
                            str4 = str2.contains("c=ANDROID_VR") ? "VR" : "?";
                        }
                        sb.append(str4);
                        sb.append(" rn=");
                        sb.append(str2.contains("rn=") ? "y" : "n");
                        Log.i("custard-ui", sb.toString());
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                        try {
                            httpURLConnection2.setConnectTimeout(12000);
                            httpURLConnection2.setReadTimeout(20000);
                            httpURLConnection2.setInstanceFollowRedirects(true);
                            if (str2.contains("c=IOS") || str2.contains("c%3DIOS")) {
                                str5 = "com.google.ios.youtube/20.10.4 (iPhone16,2; U; CPU iOS 18_3_2 like Mac OS X;)";
                            } else {
                                str5 = str2.contains("c=ANDROID_VR") ? "com.google.android.apps.youtube.vr.oculus/1.60.19 (Linux; U; Android 12; GB) gzip" : "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36";
                            }
                            httpURLConnection2.setRequestProperty("User-Agent", str5);
                            if (str3 != null && str3.length() > 0) {
                                httpURLConnection2.setRequestProperty("Range", str3);
                            }
                            int responseCode = httpURLConnection2.getResponseCode();
                            if (responseCode != 200 && responseCode != 206) {
                                Log.w("custard-ui", "proxy upstream " + responseCode + " ua=" + str5.substring(0, Math.min(18, str5.length())) + " range=" + str3 + " cIOS=" + str2.contains("c=IOS"));
                                StringBuilder sb2 = new StringBuilder("Upstream ");
                                sb2.append(responseCode);
                                sendError(socket, 502, sb2.toString());
                                if (httpURLConnection2 != null) {
                                    try {
                                        httpURLConnection2.disconnect();
                                        return;
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            InputStream inputStream = httpURLConnection2.getInputStream();
                            OutputStream outputStream = socket.getOutputStream();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(responseCode == 206 ? "HTTP/1.1 206 Partial Content\r\n" : "HTTP/1.1 200 OK\r\n");
                            String contentType = httpURLConnection2.getContentType();
                            if (contentType == null || contentType.length() == 0) {
                                contentType = "audio/mp4";
                            }
                            sb3.append("Content-Type: ");
                            sb3.append(contentType);
                            sb3.append("\r\n");
                            long contentLengthLong = httpURLConnection2.getContentLengthLong();
                            if (contentLengthLong > 0) {
                                sb3.append("Content-Length: ");
                                sb3.append(contentLengthLong);
                                sb3.append("\r\n");
                            }
                            String headerField = httpURLConnection2.getHeaderField("Content-Range");
                            if (headerField != null && headerField.length() > 0) {
                                sb3.append("Content-Range: ");
                                sb3.append(headerField);
                                sb3.append("\r\n");
                            }
                            sb3.append("Accept-Ranges: bytes\r\nAccess-Control-Allow-Origin: *\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n");
                            outputStream.write(sb3.toString().getBytes("ISO-8859-1"));
                            if (!"HEAD".equalsIgnoreCase(str)) {
                                byte[] bArr = new byte[32768];
                                while (true) {
                                    int i2 = inputStream.read(bArr);
                                    if (i2 <= 0) {
                                        break;
                                    } else {
                                        outputStream.write(bArr, 0, i2);
                                    }
                                }
                                outputStream.flush();
                            }
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection2;
                            try {
                                Log.w("custard-ui", "proxy stream failed: " + th);
                                if (httpURLConnection == null) {
                                    return;
                                } else {
                                    httpURLConnection.disconnect();
                                }
                            } catch (Throwable th2) {
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            sendError(socket, 400, "Bad url");
        } catch (Throwable unused4) {
        }
    }

    private static void sendYtPlayer(Socket socket, boolean z2) {
        try {
            byte[] bytes = YT_PLAYER_HTML.getBytes("UTF-8");
            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(("HTTP/1.1 200 OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: " + bytes.length + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes("ISO-8859-1"));
            if (!z2) {
                outputStream.write(bytes);
            }
            outputStream.flush();
        } catch (Throwable unused) {
        }
    }

    private static void sendError(Socket socket, int i2, String str) {
        try {
            OutputStream outputStream = socket.getOutputStream();
            byte[] bytes = str.getBytes("UTF-8");
            outputStream.write(("HTTP/1.1 " + i2 + " " + str + "\r\nContent-Type: text/plain\r\nContent-Length: " + bytes.length + "\r\nConnection: close\r\n\r\n").getBytes("ISO-8859-1"));
            outputStream.write(bytes);
            outputStream.flush();
        } catch (Throwable unused) {
        }
    }

    static String mimeFor(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        if (lowerCase.endsWith(".mp3")) {
            return "audio/mpeg";
        }
        if (lowerCase.endsWith(".m4a") || lowerCase.endsWith(".aac") || lowerCase.endsWith(".mp4")) {
            return "audio/mp4";
        }
        if (lowerCase.endsWith(".ogg") || lowerCase.endsWith(".opus")) {
            return "audio/ogg";
        }
        if (lowerCase.endsWith(".wav")) {
            return "audio/wav";
        }
        return lowerCase.endsWith(".flac") ? "audio/flac" : "application/octet-stream";
    }
}
