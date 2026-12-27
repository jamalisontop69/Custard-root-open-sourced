package com.goingpara.app;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.sukisu.nova.Natives;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class GoingparaActivity extends Activity {
    private static final String DISCORD_URL = "https://discord.gg/WAEUHwFyha";
    private static final String KSUD = "/data/adb/ksud";
    private static final long MAX_AUDIO_FILE = 100663296;
    private static final int MAX_CHUNK = 393216;
    private static final long MAX_IMPORT_FILE = 134217728;
    private static final int MAX_IMPORT_FILES = 64;
    private static final int MAX_ZIP_BYTES = 33554432;
    private static final int REQ_AUDIO = 4202;
    private static final int REQ_AUDIO_IMPORT = 4203;
    private static final int REQ_ZIP = 4201;
    private static final String TAG = "custard-ui";
    private static final String UI_URL = "file:///android_asset/ui/index.html";
    private static final String YT_API_KEY = "AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8";
    private static final String[] YT_INVIDIOUS_BASES = {"https://yt.chocolatemoo53.com", "https://invidious.darkness.services", "https://inv.nadeko.net", "https://invidious.nerdvpn.de", "https://invidious.f5.si", "https://yewtu.be"};
    private volatile boolean adbChecking;
    private volatile boolean adbConnected;
    private AudioHttpServer audioServer;
    private volatile boolean bridgeLogged;
    private NsdManager.DiscoveryListener connectDisc;
    private volatile boolean discoveryRunning;
    private long lastAdbCheck;
    private long lastAutoConnectAt;
    private WifiManager.MulticastLock multicast;
    private NsdManager nsd;
    private volatile boolean pairFailed;
    private volatile boolean pairing;
    private NsdManager.DiscoveryListener pairingDisc;
    private volatile boolean polling;
    private volatile boolean postDoneHandled;
    private SharedPreferences prefs;
    private volatile boolean rootCheckBusy;
    private volatile boolean rootLive;
    private volatile boolean rootRebootTriggered;
    private volatile boolean rootRequested;
    private long rootRequestedAt;
    private long startedAt;
    private WebView web;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private volatile String adbSerial = "";
    private volatile String pairEndpoint = "";
    private volatile String connectEndpoint = "";
    private volatile String pairStatus = "";
    private volatile String rootStartError = "";
    private volatile String wifiDbgText = "";
    private final Map<String, String> iconCache = new HashMap();
    private final Runnable poller = new Runnable() { // from class: com.goingpara.app.GoingparaActivity.1
        @Override // java.lang.Runnable
        public void run() {
            if (GoingparaActivity.this.polling) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!GoingparaActivity.this.adbChecking && jUptimeMillis - GoingparaActivity.this.lastAdbCheck > 2500) {
                    GoingparaActivity.this.lastAdbCheck = jUptimeMillis;
                    GoingparaActivity.this.kickAdbCheck();
                }
                if (!GoingparaActivity.this.rootCheckBusy) {
                    GoingparaActivity.this.checkRootLive();
                }
                if (GoingparaActivity.this.rootRequested && jUptimeMillis - GoingparaActivity.this.rootRequestedAt > 6000 && !"RUNNING".equals(GoingparaActivity.this.stateName())) {
                    GoingparaActivity.this.rootRequested = false;
                }
                GoingparaActivity.this.handleRootDone();
                GoingparaActivity.this.ui.postDelayed(this, 500L);
            }
        }
    };
    private final ConcurrentHashMap<String, String> ytAudioCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> ytAudioCacheAt = new ConcurrentHashMap<>();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.prefs = getSharedPreferences("goingpara", 0);
        SharedPreferences sharedPreferences = getSharedPreferences("tiramisu_settings", 0);
        if (!sharedPreferences.contains("root_on_boot")) {
            sharedPreferences.edit().putBoolean("root_on_boot", true).apply();
        }
        getWindow().setBackgroundDrawableResource(R.color.black);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundResource(R.color.black);
        WebView webView = new WebView(this);
        this.web = webView;
        webView.setBackgroundColor(-15332087);
        WebSettings settings = this.web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setAllowContentAccess(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setCacheMode(2);
        settings.setTextZoom(100);
        this.web.setWebViewClient(new WebViewClient() { // from class: com.goingpara.app.GoingparaActivity.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (str == null) {
                    return false;
                }
                if (!str.startsWith("http://") && !str.startsWith("https://")) {
                    return false;
                }
                GoingparaActivity.this.openExternal(str);
                return true;
            }
        });
        this.web.setWebChromeClient(new WebChromeClient() { // from class: com.goingpara.app.GoingparaActivity.3
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                if (consoleMessage == null) {
                    return true;
                }
                Log.i(GoingparaActivity.TAG, "js " + consoleMessage.message() + " @" + consoleMessage.lineNumber());
                return true;
            }
        });
        this.web.addJavascriptInterface(new Bridge(this, null), "Custard");
        frameLayout.addView(this.web, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        try {
            this.audioServer = new AudioHttpServer(new AudioHttpServer.Resolver() { // from class: com.goingpara.app.GoingparaActivity.4
                @Override // com.goingpara.app.AudioHttpServer.Resolver
                public File resolve(String str) {
                    return GoingparaActivity.this.resolveAudioPath(str);
                }
            });
            Log.i(TAG, "audio server ready · yt=" + this.audioServer.ytPlayerUrl());
        } catch (Throwable th) {
            Log.w(TAG, "audio server failed to start: " + th);
            this.audioServer = null;
        }
        checkRootLive();
        refreshWifiDbg();
        setupDiscovery();
        this.web.loadUrl(UI_URL);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.polling = true;
        this.ui.removeCallbacks(this.poller);
        this.ui.post(this.poller);
        startDiscovery();
        if (this.prefs.getBoolean("keep_adb", true)) {
            keepWirelessDebugging(false);
        }
        WebView webView = this.web;
        if (webView != null) {
            webView.onResume();
        }
        jsEvent("state", null);
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.polling = false;
        this.ui.removeCallbacks(this.poller);
        stopDiscovery();
        WebView webView = this.web;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.polling = false;
        this.ui.removeCallbacksAndMessages(null);
        stopDiscovery();
        AudioHttpServer audioHttpServer = this.audioServer;
        if (audioHttpServer != null) {
            try {
                audioHttpServer.stop();
            } catch (Throwable unused) {
            }
            this.audioServer = null;
        }
        WifiManager.MulticastLock multicastLock = this.multicast;
        if (multicastLock != null) {
            try {
                if (multicastLock.isHeld()) {
                    this.multicast.release();
                }
            } catch (Throwable unused2) {
            }
            this.multicast = null;
        }
        WebView webView = this.web;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("Custard");
                this.web.destroy();
            } catch (Throwable unused3) {
            }
            this.web = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WebView webView = this.web;
        if (webView != null) {
            webView.evaluateJavascript("(function(){var m=document.getElementById('modalBackdrop');if(m){var x=document.getElementById('modalX');if(x){x.click();return '1';}}return '0';})()", new ValueCallback<String>() { // from class: com.goingpara.app.GoingparaActivity.5
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str) {
                    if ("\"1\"".equals(str)) {
                        return;
                    }
                    GoingparaActivity.this.finishAfterBack();
                }
            });
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAfterBack() {
        try {
            super.onBackPressed();
        } catch (Throwable unused) {
        }
    }

    private void js(final String str) {
        if (this.web == null) {
            return;
        }
        this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.6
            @Override // java.lang.Runnable
            public void run() {
                WebView webView = GoingparaActivity.this.web;
                if (webView == null) {
                    return;
                }
                try {
                    webView.evaluateJavascript(str, null);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jsEvent(String str, JSONObject jSONObject) {
        js("window.custardEvent && window.custardEvent(" + JSONObject.quote(str) + "," + JSONObject.quote(jSONObject == null ? "{}" : jSONObject.toString()) + ");");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jsToast(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("msg", str);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("kind", str2);
            jsEvent("toast", jSONObject);
        } catch (Throwable unused) {
        }
    }

    private final class Bridge {
        private Bridge() {
        }

        /* synthetic */ Bridge(GoingparaActivity goingparaActivity, Bridge bridge) {
            this();
        }

        @JavascriptInterface
        public String getState() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6 = "";
            try {
                int kernelUAPIVersion = 0;
                if (!GoingparaActivity.this.bridgeLogged) {
                    GoingparaActivity.this.bridgeLogged = true;
                    Log.i(GoingparaActivity.TAG, "bridge online; onboarded=" + GoingparaActivity.this.prefs.getBoolean("onboarded", false) + " adb=" + GoingparaActivity.this.adbConnected + " root=" + GoingparaActivity.this.rootLive + " state=" + GoingparaActivity.this.stateName());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("onboarded", GoingparaActivity.this.prefs.getBoolean("onboarded", false));
                jSONObject.put("pairHost", GoingparaActivity.this.prefs.getString("pair_host", ""));
                jSONObject.put("pairing", GoingparaActivity.this.pairing);
                jSONObject.put("pairFailed", GoingparaActivity.this.pairFailed);
                if (GoingparaActivity.this.pairStatus != null) {
                    str = GoingparaActivity.this.pairStatus;
                } else {
                    str = "";
                }
                jSONObject.put("pairStatus", str);
                jSONObject.put("adbConnected", GoingparaActivity.this.adbConnected);
                if (GoingparaActivity.this.adbSerial != null) {
                    str2 = GoingparaActivity.this.adbSerial;
                } else {
                    str2 = "";
                }
                jSONObject.put("adbSerial", str2);
                if (GoingparaActivity.this.pairEndpoint != null) {
                    str3 = GoingparaActivity.this.pairEndpoint;
                } else {
                    str3 = "";
                }
                jSONObject.put("pairEndpoint", str3);
                if (GoingparaActivity.this.connectEndpoint != null) {
                    str4 = GoingparaActivity.this.connectEndpoint;
                } else {
                    str4 = "";
                }
                jSONObject.put("connectEndpoint", str4);
                String strStateName = GoingparaActivity.this.stateName();
                jSONObject.put("rootState", strStateName);
                jSONObject.put("rootMessage", GoingparaActivity.this.stateMessage());
                jSONObject.put("rootLog", GoingparaActivity.this.stateLog());
                jSONObject.put("rootLive", GoingparaActivity.this.rootLive || strStateName.equals("DONE"));
                if (GoingparaActivity.this.rootStartError != null) {
                    str5 = GoingparaActivity.this.rootStartError;
                } else {
                    str5 = "";
                }
                jSONObject.put("rootStartError", str5);
                jSONObject.put("rootOnBoot", GoingparaActivity.this.readRootOnBoot());
                jSONObject.put("keepAdb", GoingparaActivity.this.prefs.getBoolean("keep_adb", true));
                if (GoingparaActivity.this.wifiDbgText != null) {
                    str6 = GoingparaActivity.this.wifiDbgText;
                }
                jSONObject.put("wifiDbgText", str6);
                try {
                    kernelUAPIVersion = Natives.getKernelUAPIVersion();
                } catch (Throwable unused) {
                }
                jSONObject.put("kernelApi", kernelUAPIVersion);
                jSONObject.put("versionName", GoingparaActivity.this.versionName());
                return jSONObject.toString();
            } catch (Throwable unused2) {
                return "{}";
            }
        }

        @JavascriptInterface
        public void setOnboarded(boolean z2) {
            GoingparaActivity.this.prefs.edit().putBoolean("onboarded", z2).apply();
        }

        @JavascriptInterface
        public void pair(String str, String str2) {
            GoingparaActivity.this.doPair(str == null ? "" : str.trim(), str2 != null ? str2.trim() : "");
        }

        @JavascriptInterface
        public void reconnect() {
            GoingparaActivity.this.doReconnect(true);
        }

        @JavascriptInterface
        public void openDevSettings() {
            GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.Bridge.1
                @Override // java.lang.Runnable
                public void run() {
                    GoingparaActivity.this.openDevSettings();
                }
            });
        }

        @JavascriptInterface
        public void openDiscord() {
            GoingparaActivity.this.openExternal(GoingparaActivity.DISCORD_URL);
        }

        @JavascriptInterface
        public void openManager() {
            GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.Bridge.2
                @Override // java.lang.Runnable
                public void run() {
                    GoingparaActivity.this.launchManagerApp();
                }
            });
        }

        @JavascriptInterface
        public void startRoot() {
            GoingparaActivity.this.onRootTap();
        }

        @JavascriptInterface
        public void setRootOnBoot(boolean z2) {
            GoingparaActivity.this.setRootOnBootPref(z2);
        }

        @JavascriptInterface
        public void setKeepAdb(boolean z2) {
            GoingparaActivity.this.prefs.edit().putBoolean("keep_adb", z2).apply();
            if (z2) {
                GoingparaActivity.this.keepWirelessDebugging(false);
            }
            GoingparaActivity.this.refreshWifiDbg();
        }

        @JavascriptInterface
        public String getWifiDebug() {
            GoingparaActivity.this.refreshWifiDbg();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("text", GoingparaActivity.this.wifiDbgText == null ? "" : GoingparaActivity.this.wifiDbgText);
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "{}";
            }
        }

        @JavascriptInterface
        public String getKernel() {
            return GoingparaActivity.this.kernelJson();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JavascriptInterface
        public String setKernel(String str, boolean z2) {
            boolean selinuxHideEnabled;
            if (str == null) {
                str = "";
            }
            try {
                switch (str.hashCode()) {
                    case -2088302462:
                        selinuxHideEnabled = !str.equals("default_umount") ? false : Natives.setDefaultUmountModules(z2);
                        break;
                    case -1270837889:
                        if (str.equals("selinux_hide")) {
                            selinuxHideEnabled = Natives.setSelinuxHideEnabled(z2);
                        }
                        break;
                    case -1064689914:
                        if (str.equals("kernel_umount")) {
                            selinuxHideEnabled = Natives.setKernelUmountEnabled(z2);
                        }
                        break;
                    case 3682:
                        if (str.equals("su")) {
                            selinuxHideEnabled = Natives.setSuEnabled(z2);
                        }
                        break;
                    case 761737816:
                        if (str.equals("avc_spoof")) {
                            selinuxHideEnabled = Natives.setAvcSpoofEnabled(z2);
                        }
                        break;
                    case 1294336424:
                        if (str.equals("mount_hide")) {
                            selinuxHideEnabled = Natives.setMountHideEnabled(z2);
                        }
                        break;
                    default:
                        break;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ok", selinuxHideEnabled);
                jSONObject.put("value", z2);
                if (!selinuxHideEnabled) {
                    jSONObject.put("msg", "Kernel rejected the change");
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ok", false);
                    jSONObject2.put("value", z2);
                    jSONObject2.put("msg", "Kernel error: " + th);
                    return jSONObject2.toString();
                } catch (Throwable unused) {
                    return "{\"ok\":false}";
                }
            }
        }

        @JavascriptInterface
        public String getApps() {
            boolean z2;
            String string;
            try {
                JSONArray jSONArray = new JSONArray();
                PackageManager packageManager = GoingparaActivity.this.getPackageManager();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
                ArrayList arrayList = new ArrayList();
                Iterator<ApplicationInfo> it = installedApplications.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ApplicationInfo next = it.next();
                    if (next != null && next.packageName != null && next.packageName.length() != 0) {
                        boolean z3 = (next.flags & 1) != 0;
                        try {
                            Natives.Profile appProfile = Natives.getAppProfile(next.packageName, next.uid);
                            z2 = appProfile != null && appProfile.allowSu;
                        } catch (Throwable unused) {
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("pkg", next.packageName);
                        jSONObject.put("uid", next.uid);
                        jSONObject.put("system", z3);
                        jSONObject.put("allowSu", z2);
                        try {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(next);
                            string = applicationLabel == null ? next.packageName : applicationLabel.toString();
                        } catch (Throwable unused2) {
                            string = next.packageName;
                        }
                        jSONObject.put("label", string);
                        String strIconDataUri = (String) GoingparaActivity.this.iconCache.get(next.packageName);
                        if (strIconDataUri == null) {
                            strIconDataUri = GoingparaActivity.this.iconDataUri(packageManager, next);
                            GoingparaActivity.this.iconCache.put(next.packageName, strIconDataUri == null ? "" : strIconDataUri);
                        }
                        if (strIconDataUri != null && strIconDataUri.length() > 0) {
                            jSONObject.put("icon", strIconDataUri);
                        }
                        arrayList.add(jSONObject);
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ok", false);
                        jSONObject2.put("msg", "Could not load apps: " + th);
                        return jSONObject2.toString();
                    } catch (Throwable unused3) {
                        return "{\"ok\":false}";
                    }
                }
                Collections.sort(arrayList, new Comparator<JSONObject>() { // from class: com.goingpara.app.GoingparaActivity.Bridge.3
                    @Override // java.util.Comparator
                    public int compare(JSONObject jSONObject3, JSONObject jSONObject4) {
                        boolean zOptBoolean = jSONObject3.optBoolean("allowSu", false);
                        if (zOptBoolean != jSONObject4.optBoolean("allowSu", false)) {
                            return zOptBoolean ? -1 : 1;
                        }
                        return jSONObject3.optString("label", "").compareToIgnoreCase(jSONObject4.optString("label", ""));
                    }
                });
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    jSONArray.put((JSONObject) it2.next());
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ok", true);
                jSONObject3.put("list", jSONArray);
                return jSONObject3.toString();
            } catch (Throwable th) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("ok", false);
                jSONObject4.put("msg", "Could not load apps: " + th);
                return jSONObject4.toString();
            }
        }

        @JavascriptInterface
        public String setAllowSu(String str, int i2, boolean z2) {
            try {
                Natives.Profile appProfile = Natives.getAppProfile(str, i2);
                if (appProfile == null) {
                    appProfile = new Natives.Profile(str);
                }
                appProfile.name = str;
                appProfile.currentUid = i2;
                appProfile.allowSu = z2;
                boolean appProfile2 = Natives.setAppProfile(appProfile);
                Natives.Profile appProfile3 = Natives.getAppProfile(str, i2);
                boolean z3 = true;
                boolean z4 = appProfile3 != null && appProfile3.allowSu == z2;
                if (!appProfile2 || !z4) {
                    z3 = false;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ok", z3);
                if (!z3) {
                    jSONObject.put("msg", "Kernel rejected the change for " + str);
                }
                return jSONObject.toString();
            } catch (Throwable th) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ok", false);
                    jSONObject2.put("msg", "Profile update failed: " + th);
                    return jSONObject2.toString();
                } catch (Throwable unused) {
                    return "{\"ok\":false}";
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0071  */
        @JavascriptInterface
        public String getModules() {
            JSONArray jSONArray;
            String str = "enabled";
            try {
                RootShell.Result resultRun = RootShell.run("/data/adb/ksud module list 2>&1", 15000L);
                int iLastIndexOf = -1;
                int iIndexOf = resultRun.out == null ? -1 : resultRun.out.indexOf(91);
                if (resultRun.out != null) {
                    iLastIndexOf = resultRun.out.lastIndexOf(93);
                }
                String strTrim = "";
                if (iIndexOf < 0 || iLastIndexOf < iIndexOf) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ok", false);
                    if (resultRun.out != null) {
                        strTrim = resultRun.out.trim();
                    }
                    if (strTrim.length() == 0) {
                        strTrim = "Could not read module list (root required).";
                    }
                    jSONObject.put("msg", strTrim);
                    return jSONObject.toString();
                }
                boolean z2 = true;
                JSONArray jSONArray2 = new JSONArray(resultRun.out.substring(iIndexOf, iLastIndexOf + 1));
                JSONArray jSONArray3 = new JSONArray();
                int i2 = 0;
                while (i2 < jSONArray2.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray = jSONArray2;
                    } else {
                        String strOptString = jSONObjectOptJSONObject.optString("id", "");
                        if (strOptString.length() != 0) {
                            jSONArray = jSONArray2;
                            if (strOptString.matches("[A-Za-z0-9._-]+")) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("id", strOptString);
                                jSONObject2.put("name", jSONObjectOptJSONObject.optString("name", strOptString));
                                jSONObject2.put("version", jSONObjectOptJSONObject.optString("version", ""));
                                jSONObject2.put("author", jSONObjectOptJSONObject.optString("author", ""));
                                jSONObject2.put("description", jSONObjectOptJSONObject.optString("description", ""));
                                jSONObject2.put(str, "true".equalsIgnoreCase(jSONObjectOptJSONObject.optString(str, "false")));
                                jSONObject2.put("removePending", "true".equalsIgnoreCase(jSONObjectOptJSONObject.optString("remove", "false")));
                                jSONObject2.put("hasAction", "true".equalsIgnoreCase(jSONObjectOptJSONObject.optString("action", "false")));
                                jSONArray3.put(jSONObject2);
                            }
                        } else {
                            jSONArray = jSONArray2;
                        }
                    }
                    i2++;
                    jSONArray2 = jSONArray;
                    str = str;
                    z2 = true;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ok", z2);
                jSONObject3.put("list", jSONArray3);
                return jSONObject3.toString();
            } catch (Throwable th) {
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("ok", false);
                    jSONObject4.put("msg", "Could not read module list: " + th);
                    return jSONObject4.toString();
                } catch (Throwable unused) {
                    return "{\"ok\":false}";
                }
            }
        }

        @JavascriptInterface
        public String runModuleCmd(String str) {
            String strTrim;
            String strTrim2 = "";
            if (str == null) {
                strTrim = "";
            } else {
                try {
                    strTrim = str.trim();
                } catch (Throwable th) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("ok", false);
                        jSONObject.put("out", String.valueOf(th));
                        return jSONObject.toString();
                    } catch (Throwable unused) {
                        return "{\"ok\":false}";
                    }
                }
            }
            if (!strTrim.matches("^module (enable|disable|action|uninstall|undo-uninstall) [A-Za-z0-9._-]+$")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ok", false);
                jSONObject2.put("out", "rejected command");
                return jSONObject2.toString();
            }
            RootShell.Result resultRun = RootShell.run("/data/adb/ksud " + strTrim + " 2>&1", 30000L);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ok", resultRun.code == 0 && !resultRun.timedOut);
            if (resultRun.out != null) {
                strTrim2 = resultRun.out.trim();
            }
            jSONObject3.put("out", strTrim2);
            return jSONObject3.toString();
        }

        @JavascriptInterface
        public void pickModule() {
            GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.Bridge.4
                @Override // java.lang.Runnable
                public void run() {
                    GoingparaActivity.this.pickZip();
                }
            });
        }

        @JavascriptInterface
        public String getAudioPermission() {
            try {
                boolean z2 = GoingparaActivity.this.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0 || GoingparaActivity.this.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("granted", z2);
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "{\"granted\":false}";
            }
        }

        @JavascriptInterface
        public void requestAudioPermission() {
            GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.Bridge.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        GoingparaActivity.this.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO", "android.permission.READ_EXTERNAL_STORAGE"}, GoingparaActivity.REQ_AUDIO);
                    } catch (Throwable th) {
                        GoingparaActivity.this.jsToast("Permission request failed: " + th, "bad");
                    }
                }
            });
        }

        @JavascriptInterface
        public String getAudioLibrary() {
            return GoingparaActivity.this.audioLibraryJson();
        }

        @JavascriptInterface
        public String getAudioChunk(String str, long j2, int i2) {
            return GoingparaActivity.this.audioChunkJson(str, j2, i2);
        }

        @JavascriptInterface
        public String getYtAudio(String str) {
            return GoingparaActivity.this.resolveYtAudio(str);
        }

        @JavascriptInterface
        public String getYtPlayerUrl() {
            return GoingparaActivity.this.audioServer != null ? GoingparaActivity.this.audioServer.ytPlayerUrl() : "";
        }

        @JavascriptInterface
        public String searchMusic(String str) {
            return GoingparaActivity.this.youtubeSearchJson(str);
        }

        @JavascriptInterface
        public void importAudio() {
            GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.Bridge.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("audio/*");
                        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                        intent.addFlags(1);
                        GoingparaActivity.this.startActivityForResult(Intent.createChooser(intent, "Select audio files"), GoingparaActivity.REQ_AUDIO_IMPORT);
                    } catch (Throwable th) {
                        GoingparaActivity.this.jsToast("No file picker available: " + th, "bad");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File importedMusicDir() {
        File externalFilesDir = getExternalFilesDir("Music");
        if (externalFilesDir == null) {
            externalFilesDir = new File(getFilesDir(), "Music");
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir;
    }

    private void addAudioRow(JSONArray jSONArray, HashSet<String> hashSet, String str, String str2, String str3, String str4, long j2, long j3) {
        if (str == null || str.length() == 0 || hashSet.contains(str) || audioMime(str).length() == 0) {
            return;
        }
        hashSet.add(str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("title", str2);
            jSONObject.put("artist", str3);
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("album", str4);
            jSONObject.put("duration", j2);
            jSONObject.put("size", j3);
            jSONObject.put("path", str);
            AudioHttpServer audioHttpServer = this.audioServer;
            jSONObject.put("url", audioHttpServer != null ? audioHttpServer.urlFor(str) : "");
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:59:0x011b A[Catch: all -> 0x0193, TryCatch #2 {all -> 0x0193, blocks: (B:3:0x0003, B:57:0x0111, B:59:0x011b, B:62:0x012a, B:64:0x012e, B:67:0x0135, B:69:0x013d, B:72:0x0146, B:74:0x0152, B:75:0x0156, B:77:0x0179, B:78:0x0180), top: B:92:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x012a A[Catch: all -> 0x0193, TryCatch #2 {all -> 0x0193, blocks: (B:3:0x0003, B:57:0x0111, B:59:0x011b, B:62:0x012a, B:64:0x012e, B:67:0x0135, B:69:0x013d, B:72:0x0146, B:74:0x0152, B:75:0x0156, B:77:0x0179, B:78:0x0180), top: B:92:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0175  */
    public String audioLibraryJson() {
        File[] fileArrListFiles;
        int length;
        int i2;
        File file;
        try {
            JSONArray jSONArray = new JSONArray();
            HashSet<String> hashSet = new HashSet<>();
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorQuery = getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "title", "artist", "album", "duration", "_data", "_size"}, "is_music != 0", null, "title COLLATE NOCASE ASC");
                    if (cursorQuery != null) {
                        try {
                            int columnIndex = cursorQuery.getColumnIndex("title");
                            int columnIndex2 = cursorQuery.getColumnIndex("artist");
                            int columnIndex3 = cursorQuery.getColumnIndex("album");
                            int columnIndex4 = cursorQuery.getColumnIndex("duration");
                            int columnIndex5 = cursorQuery.getColumnIndex("_data");
                            int columnIndex6 = cursorQuery.getColumnIndex("_size");
                            while (cursorQuery.moveToNext() && jSONArray.length() < 5000) {
                                String string = columnIndex5 >= 0 ? cursorQuery.getString(columnIndex5) : null;
                                if (string != null && string.length() != 0) {
                                    long j2 = columnIndex6 >= 0 ? cursorQuery.getLong(columnIndex6) : 0L;
                                    if (j2 <= MAX_AUDIO_FILE) {
                                        String string2 = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : null;
                                        String string3 = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : null;
                                        String string4 = columnIndex3 >= 0 ? cursorQuery.getString(columnIndex3) : null;
                                        long j3 = columnIndex4 >= 0 ? cursorQuery.getLong(columnIndex4) : 0L;
                                        if (string2 == null || string2.length() == 0) {
                                            string2 = new File(string).getName();
                                        }
                                        int i3 = columnIndex6;
                                        int i4 = columnIndex5;
                                        String str = string4;
                                        int i5 = columnIndex3;
                                        int i6 = columnIndex4;
                                        long j4 = j3;
                                        int i7 = columnIndex;
                                        int i8 = columnIndex2;
                                        addAudioRow(jSONArray, hashSet, string, string2, (string3 == null || string3.length() == 0) ? "Unknown artist" : string3, str, j4, j2);
                                        columnIndex3 = i5;
                                        columnIndex = i7;
                                        columnIndex2 = i8;
                                        columnIndex5 = i4;
                                        columnIndex6 = i3;
                                        columnIndex4 = i6;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            fileArrListFiles = importedMusicDir().listFiles();
                            if (fileArrListFiles != null) {
                                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.goingpara.app.GoingparaActivity.7
                                    @Override // java.util.Comparator
                                    public int compare(File file2, File file3) {
                                        return file2.getName().compareToIgnoreCase(file3.getName());
                                    }
                                });
                                i2 = 0;
                                for (length = fileArrListFiles.length; i2 < length; length = length) {
                                    file = fileArrListFiles[i2];
                                    if (file == null) {
                                    }
                                    i2++;
                                }
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("ok", true);
                            jSONObject.put("list", jSONArray);
                            return jSONObject.toString();
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
            fileArrListFiles = importedMusicDir().listFiles();
            if (fileArrListFiles != null) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.goingpara.app.GoingparaActivity.7
                    @Override // java.util.Comparator
                    public int compare(File file2, File file3) {
                        return file2.getName().compareToIgnoreCase(file3.getName());
                    }
                });
                i2 = 0;
                while (i2 < length) {
                    file = fileArrListFiles[i2];
                    if (file == null && file.isFile() && file.length() > 0 && file.length() <= MAX_AUDIO_FILE) {
                        String name = file.getName();
                        int iLastIndexOf = name.lastIndexOf(46);
                        if (iLastIndexOf > 0) {
                            name = name.substring(0, iLastIndexOf);
                        }
                        addAudioRow(jSONArray, hashSet, file.getAbsolutePath(), name, "Imported", "On this headset", 0L, file.length());
                    }
                    i2++;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ok", true);
            jSONObject2.put("list", jSONArray);
            return jSONObject2.toString();
        } catch (Throwable th) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ok", false);
                jSONObject3.put("msg", "Library read failed: " + th);
                return jSONObject3.toString();
            } catch (Throwable unused4) {
                return "{\"ok\":false}";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String youtubeSearchJson(String str) {
        String str2;
        String strTrim;
        String str3;
        JSONArray jSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject2;
        String str4 = "contents";
        String str5 = "ok";
        int i2 = 0;
        if (str == null) {
            strTrim = "";
        } else {
            try {
                strTrim = str.trim();
            } catch (Throwable th) {
                th = th;
                str2 = "ok";
            }
        }
        boolean z2 = true;
        if (strTrim.length() == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ok", true);
            jSONObject.put("list", new JSONArray());
            return jSONObject.toString();
        }
        if (strTrim.length() > 120) {
            strTrim = strTrim.substring(0, 120);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://www.youtube.com/results?search_query=" + URLEncoder.encode(strTrim, "UTF-8") + "&hl=en&gl=US&sp=EgIQAQ%253D%253D").openConnection();
        httpURLConnection.setConnectTimeout(9000);
        httpURLConnection.setReadTimeout(12000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36");
        httpURLConnection.setRequestProperty("Accept-Language", "en-US,en;q=0.9");
        httpURLConnection.setRequestProperty("Accept", "text/html,application/xhtml+xml");
        InputStream inputStream = httpURLConnection.getInputStream();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 <= 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
            if (byteArrayOutputStream.size() > 6291456) {
                break;
            }
            str4 = str4;
        }
        try {
            inputStream.close();
        } catch (Throwable unused) {
        }
        String str6 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
        int iIndexOf = str6.indexOf("ytInitialData = ");
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (iIndexOf >= 0) {
            try {
                String strExtractJsonObject = extractJsonObject(str6, str6.indexOf(123, iIndexOf));
                if (strExtractJsonObject != null) {
                    try {
                        jSONArray = new JSONObject(strExtractJsonObject).getJSONObject(str4).getJSONObject("twoColumnSearchResultsRenderer").getJSONObject("primaryContents").getJSONObject("sectionListRenderer").getJSONArray(str4);
                    } catch (Throwable unused2) {
                        jSONArray = null;
                    }
                    if (jSONArray != null) {
                        int i4 = 0;
                        while (i4 < jSONArray.length()) {
                            if (jSONArray2.length() >= 30) {
                                break;
                            }
                            JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i4);
                            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("itemSectionRenderer")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str4)) != null) {
                                int i5 = i2;
                                for (int i6 = 30; i5 < jSONArrayOptJSONArray.length() && jSONArray2.length() < i6; i6 = 30) {
                                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i5) == null ? null : jSONArrayOptJSONArray.optJSONObject(i5).optJSONObject("videoRenderer");
                                    if (jSONObjectOptJSONObject4 == null) {
                                        str3 = str5;
                                    } else {
                                        String strOptString = jSONObjectOptJSONObject4.optString("videoId", "");
                                        if (strOptString.length() == 0) {
                                            str3 = str5;
                                        } else {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("id", strOptString);
                                            jSONObject3.put("title", firstRunText(jSONObjectOptJSONObject4.optJSONObject("title")));
                                            String strFirstRunText = firstRunText(jSONObjectOptJSONObject4.optJSONObject("ownerText"));
                                            if (strFirstRunText.length() == 0) {
                                                strFirstRunText = firstRunText(jSONObjectOptJSONObject4.optJSONObject("longBylineText"));
                                            }
                                            jSONObject3.put("artist", strFirstRunText);
                                            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("lengthText");
                                            str3 = str5;
                                            try {
                                                jSONObject3.put("duration", parseDurationMs(jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("simpleText", "") : ""));
                                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("thumbnail");
                                                jSONObject3.put("thumb", (jSONObjectOptJSONObject6 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray("thumbnails")) == null || jSONArrayOptJSONArray2.length() <= 0 || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(jSONArrayOptJSONArray2.length() - 1)) == null) ? "" : jSONObjectOptJSONObject2.optString("url", ""));
                                                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject4.optJSONObject("viewCountText");
                                                jSONObject3.put("views", jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optString("simpleText", "") : "");
                                                jSONArray2.put(jSONObject3);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                str2 = str3;
                                                JSONObject jSONObject4 = new JSONObject();
                                                jSONObject4.put(str2, false);
                                                jSONObject4.put("msg", "Search failed: " + th.getMessage());
                                                return jSONObject4.toString();
                                            }
                                        }
                                    }
                                    i5++;
                                    str4 = str4;
                                    str5 = str3;
                                }
                            }
                            i4++;
                            str4 = str4;
                            str5 = str5;
                            i2 = 0;
                            z2 = true;
                        }
                    }
                }
                str2 = str5;
                try {
                    jSONObject2.put(str2, z2);
                    jSONObject2.put("list", jSONArray2);
                    return jSONObject2.toString();
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                str3 = str5;
            }
        } else {
            str2 = str5;
            jSONObject2.put(str2, z2);
            jSONObject2.put("list", jSONArray2);
            return jSONObject2.toString();
        }
        try {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(str2, false);
            jSONObject5.put("msg", "Search failed: " + th.getMessage());
            return jSONObject5.toString();
        } catch (Throwable unused3) {
            return "{\"ok\":false}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:139:0x03bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x03bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0399 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x039c A[SYNTHETIC] */
    public String resolveYtAudio(String str) {
        String str2;
        String strResolveYtAudioInvidious;
        String str3;
        String[][] strArr;
        HttpURLConnection httpURLConnection;
        String str4;
        String str5;
        long j2;
        JSONArray jSONArray;
        int i2;
        int i3;
        String str6 = " ";
        String str7 = "title";
        String str8 = "UTF-8";
        String str9 = "ios";
        String str10 = "msg";
        String strTrim = str == null ? "" : str.trim();
        char c2 = 0;
        try {
            if (!strTrim.matches("[A-Za-z0-9_-]{11}")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ok", false);
                jSONObject.put("msg", "Bad video id");
                return jSONObject.toString();
            }
            Long l2 = this.ytAudioCacheAt.get(strTrim);
            String str11 = this.ytAudioCache.get(strTrim);
            if (str11 != null && l2 != null && System.currentTimeMillis() - l2.longValue() < 1500000) {
                return str11;
            }
            String[][] strArr2 = {new String[]{"IOS", "20.10.4", "5", "com.google.ios.youtube/20.10.4 (iPhone16,2; U; CPU iOS 18_3_2 like Mac OS X;)", "ios"}, new String[]{"ANDROID_VR", "1.60.19", "28", "com.google.android.apps.youtube.vr.oculus/1.60.19 (Linux; U; Android 12; GB) gzip", "vr"}};
            String strValueOf = "unknown";
            int i4 = 0;
            while (true) {
                String str12 = TAG;
                if (i4 >= 2) {
                    Log.w(TAG, "yt audio clients failed (" + strValueOf + ")", null);
                    break;
                }
                String[] strArr3 = strArr2[i4];
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    strArr = strArr2;
                    try {
                        jSONObject2.put("clientName", strArr3[c2]);
                        jSONObject2.put("clientVersion", strArr3[1]);
                        jSONObject2.put("hl", "en");
                        jSONObject2.put("gl", "US");
                        str3 = str9;
                        str2 = str10;
                        if (str9.equals(strArr3[4])) {
                            try {
                                jSONObject2.put("deviceMake", "Apple");
                                jSONObject2.put("deviceModel", "iPhone16,2");
                                jSONObject2.put("osName", "iPhone");
                                jSONObject2.put("osVersion", "18.3.2.22D82");
                            } catch (Throwable th) {
                                th = th;
                                i4 = i4;
                                httpURLConnection = null;
                                try {
                                    strValueOf = String.valueOf(th);
                                    if (httpURLConnection != null) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    i4++;
                                    str8 = str8;
                                    strArr2 = strArr;
                                    str9 = str3;
                                    str10 = str2;
                                    str6 = str6;
                                    str7 = str7;
                                    c2 = 0;
                                } catch (Throwable th2) {
                                    if (httpURLConnection != null) {
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    try {
                                        throw th2;
                                    } catch (Throwable unused3) {
                                    }
                                }
                            }
                        } else {
                            jSONObject2.put("androidSdkVersion", 32);
                            jSONObject2.put("osName", "Android");
                            jSONObject2.put("osVersion", "12");
                            jSONObject2.put("deviceMake", "Oculus");
                            jSONObject2.put("deviceModel", "Quest 3");
                        }
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("client", jSONObject2);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("context", jSONObject3);
                            jSONObject4.put("videoId", strTrim);
                            jSONObject4.put("contentCheckOk", true);
                            jSONObject4.put("racyCheckOk", true);
                            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://www.youtube.com/youtubei/v1/player?key=AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8&prettyPrint=false").openConnection();
                            try {
                                httpURLConnection2.setRequestMethod("POST");
                                httpURLConnection2.setDoOutput(true);
                                httpURLConnection2.setConnectTimeout(9000);
                                httpURLConnection2.setReadTimeout(12000);
                                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                                httpURLConnection2.setRequestProperty("User-Agent", strArr3[3]);
                                httpURLConnection2.setRequestProperty("X-YouTube-Client-Name", strArr3[2]);
                                httpURLConnection2.setRequestProperty("X-YouTube-Client-Version", strArr3[1]);
                                httpURLConnection2.setRequestProperty("Origin", "https://www.youtube.com");
                                byte[] bytes = jSONObject4.toString().getBytes(str8);
                                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                                OutputStream outputStream = httpURLConnection2.getOutputStream();
                                outputStream.write(bytes);
                                outputStream.close();
                                int responseCode = httpURLConnection2.getResponseCode();
                                if (responseCode != 200) {
                                    strValueOf = "HTTP " + responseCode;
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    str6 = str6;
                                    str7 = str7;
                                    str8 = str8;
                                } else {
                                    InputStream inputStream = httpURLConnection2.getInputStream();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[16384];
                                    do {
                                        int i5 = inputStream.read(bArr);
                                        if (i5 <= 0) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i5);
                                    } while (byteArrayOutputStream.size() <= 4194304);
                                    inputStream.close();
                                    JSONObject jSONObject5 = new JSONObject(byteArrayOutputStream.toString(str8));
                                    JSONObject jSONObjectOptJSONObject = jSONObject5.optJSONObject("playabilityStatus");
                                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("status", "?") : "?";
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject5.optJSONObject("streamingData");
                                    if (jSONObjectOptJSONObject2 == null) {
                                        if (httpURLConnection2 != null) {
                                            try {
                                                httpURLConnection2.disconnect();
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                        str8 = str8;
                                        str4 = strOptString;
                                    } else {
                                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("adaptiveFormats");
                                        if (jSONArrayOptJSONArray == null) {
                                            jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("formats");
                                        }
                                        if (jSONArrayOptJSONArray == null) {
                                            if (httpURLConnection2 != null) {
                                                httpURLConnection2.disconnect();
                                            }
                                            str8 = str8;
                                            str4 = strOptString;
                                        } else {
                                            str8 = str8;
                                            int i6 = -1;
                                            str4 = strOptString;
                                            String strProxyUrl = null;
                                            int i7 = 0;
                                            int i8 = 0;
                                            String str13 = "";
                                            while (true) {
                                                try {
                                                    JSONArray jSONArray2 = jSONArrayOptJSONArray;
                                                    str5 = str12;
                                                    if (i7 >= jSONArrayOptJSONArray.length()) {
                                                        break;
                                                    }
                                                    String[] strArr4 = strArr3;
                                                    str6 = str6;
                                                    try {
                                                        JSONObject jSONObjectOptJSONObject3 = jSONArray2.optJSONObject(i7);
                                                        if (jSONObjectOptJSONObject3 == null) {
                                                            i3 = i6;
                                                            jSONArray = jSONArray2;
                                                            str7 = str7;
                                                        } else {
                                                            jSONArray = jSONArray2;
                                                            String strOptString2 = jSONObjectOptJSONObject3.optString("mimeType", "");
                                                            str7 = str7;
                                                            try {
                                                                if (strOptString2.startsWith("audio/")) {
                                                                    String strOptString3 = jSONObjectOptJSONObject3.optString("url", "");
                                                                    if (strOptString3.length() == 0) {
                                                                        i3 = i6;
                                                                    } else {
                                                                        int iOptInt = jSONObjectOptJSONObject3.optInt("bitrate", 0);
                                                                        i2 = (strOptString2.startsWith("audio/mp4") ? 100000000 : 0) + iOptInt;
                                                                        i3 = i6;
                                                                        if (i2 > i3) {
                                                                            str13 = strOptString2;
                                                                            i8 = iOptInt;
                                                                            strProxyUrl = strOptString3;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i3 = i6;
                                                                }
                                                                i7++;
                                                                str12 = str5;
                                                                i6 = i2;
                                                                strArr3 = strArr4;
                                                                str6 = str6;
                                                                jSONArrayOptJSONArray = jSONArray;
                                                                str7 = str7;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                            }
                                                        }
                                                        i2 = i3;
                                                        i7++;
                                                        str12 = str5;
                                                        i6 = i2;
                                                        strArr3 = strArr4;
                                                        str6 = str6;
                                                        jSONArrayOptJSONArray = jSONArray;
                                                        str7 = str7;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        str7 = str7;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    str6 = str6;
                                                }
                                                str7 = str7;
                                                httpURLConnection = httpURLConnection2;
                                                strValueOf = String.valueOf(th);
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                            }
                                            if (strProxyUrl != null) {
                                                AudioHttpServer audioHttpServer = this.audioServer;
                                                if (audioHttpServer != null) {
                                                    strProxyUrl = audioHttpServer.proxyUrl(strProxyUrl);
                                                }
                                                JSONObject jSONObject6 = new JSONObject();
                                                jSONObject6.put("ok", true);
                                                jSONObject6.put("url", strProxyUrl);
                                                jSONObject6.put("mime", str13);
                                                jSONObject6.put("bitrate", i8);
                                                jSONObject6.put("source", "yt-" + strArr3[4]);
                                                JSONObject jSONObjectOptJSONObject4 = jSONObject5.optJSONObject("videoDetails");
                                                if (jSONObjectOptJSONObject4 != null) {
                                                    jSONObject6.put(str7, jSONObjectOptJSONObject4.optString(str7, ""));
                                                    jSONObject6.put("artist", jSONObjectOptJSONObject4.optString("author", ""));
                                                    try {
                                                        j2 = Long.parseLong(jSONObjectOptJSONObject4.optString("lengthSeconds", "0"));
                                                    } catch (Throwable unused6) {
                                                        j2 = 0;
                                                    }
                                                    jSONObject6.put("duration", j2 * 1000);
                                                }
                                                String string = jSONObject6.toString();
                                                this.ytAudioCache.put(strTrim, string);
                                                this.ytAudioCacheAt.put(strTrim, Long.valueOf(System.currentTimeMillis()));
                                                if (this.ytAudioCache.size() > 80) {
                                                    this.ytAudioCache.clear();
                                                    this.ytAudioCacheAt.clear();
                                                }
                                                Log.i(str5, "yt audio resolved via " + strArr3[0] + str6 + str13 + str6 + i8);
                                                if (httpURLConnection2 != null) {
                                                    try {
                                                        httpURLConnection2.disconnect();
                                                    } catch (Throwable unused7) {
                                                    }
                                                }
                                                return string;
                                            }
                                            if (httpURLConnection2 != null) {
                                                try {
                                                    httpURLConnection2.disconnect();
                                                } catch (Throwable unused8) {
                                                }
                                            }
                                            str7 = str7;
                                            httpURLConnection = httpURLConnection2;
                                            strValueOf = String.valueOf(th);
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                        }
                                    }
                                    str6 = str6;
                                    str7 = str7;
                                    strValueOf = str4;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                str6 = str6;
                                str7 = str7;
                                str8 = str8;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            str6 = str6;
                            str7 = str7;
                            str8 = str8;
                            httpURLConnection = null;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str3 = str9;
                        str2 = str10;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    str3 = str9;
                    str2 = str10;
                    strArr = strArr2;
                }
                i4++;
                str8 = str8;
                strArr2 = strArr;
                str9 = str3;
                str10 = str2;
                str6 = str6;
                str7 = str7;
                c2 = 0;
                strResolveYtAudioInvidious = resolveYtAudioInvidious(strTrim);
                if (strResolveYtAudioInvidious != null) {
                    return strResolveYtAudioInvidious;
                }
                try {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("ok", false);
                    jSONObject7.put(str2, "No audio stream available");
                    return jSONObject7.toString();
                } catch (Throwable unused9) {
                    return "{\"ok\":false,\"msg\":\"No audio stream available\"}";
                }
            }
            str2 = str10;
            strResolveYtAudioInvidious = resolveYtAudioInvidious(strTrim);
            if (strResolveYtAudioInvidious != null) {
                return strResolveYtAudioInvidious;
            }
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("ok", false);
            jSONObject8.put(str2, "No audio stream available");
            return jSONObject8.toString();
        } catch (Throwable unused10) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private String resolveYtAudioInvidious(String str) {
        String[] strArr;
        int i2;
        int i3;
        int i4;
        long j2;
        String[] strArr2 = YT_INVIDIOUS_BASES;
        int length = strArr2.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            HttpURLConnection httpURLConnection = null;
            String strProxyUrl = null;
            if (i6 >= length) {
                return null;
            }
            String str2 = strArr2[i6];
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(String.valueOf(str2) + "/api/v1/videos/" + str + "?fields=title,author,lengthSeconds,adaptiveFormats").openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(4500);
                    httpURLConnection2.setReadTimeout(6000);
                    httpURLConnection2.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36");
                    httpURLConnection2.setRequestProperty("Accept", "application/json");
                    if (httpURLConnection2.getResponseCode() != 200) {
                        if (httpURLConnection2 != null) {
                            try {
                                httpURLConnection2.disconnect();
                            } catch (Throwable unused) {
                            }
                        }
                        strArr = strArr2;
                        i2 = length;
                        i3 = i5;
                        i4 = i6;
                    } else {
                        InputStream inputStream = httpURLConnection2.getInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int i7 = inputStream.read(bArr);
                            if (i7 > 0) {
                                byteArrayOutputStream.write(bArr, i5, i7);
                                if (byteArrayOutputStream.size() > 6291456) {
                                    break;
                                }
                                this = this;
                                str = str;
                            } else {
                                break;
                            }
                        }
                        try {
                            inputStream.close();
                        } catch (Throwable unused2) {
                        }
                        JSONObject jSONObject = new JSONObject(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("adaptiveFormats");
                        if (jSONArrayOptJSONArray == null) {
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            strArr = strArr2;
                            i2 = length;
                            i3 = i5;
                            i4 = i6;
                        } else {
                            int i8 = -1;
                            strArr = strArr2;
                            int i9 = i5;
                            int i10 = -1;
                            String str3 = "";
                            while (true) {
                                try {
                                    i2 = length;
                                    i4 = i6;
                                    if (i9 >= jSONArrayOptJSONArray.length()) {
                                        break;
                                    }
                                    try {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                                        if (jSONObjectOptJSONObject != null) {
                                            String strOptString = jSONObjectOptJSONObject.optString("type", jSONObjectOptJSONObject.optString("mimeType", ""));
                                            if (strOptString.startsWith("audio/")) {
                                                String strOptString2 = jSONObjectOptJSONObject.optString("url", "");
                                                if (strOptString2.length() != 0) {
                                                    try {
                                                        String host = new URL(strOptString2).getHost();
                                                        if (host != null) {
                                                            String lowerCase = host.toLowerCase(Locale.US);
                                                            if (lowerCase.endsWith(".googlevideo.com") || lowerCase.equals("googlevideo.com")) {
                                                                i3 = 0;
                                                                try {
                                                                    int iOptInt = jSONObjectOptJSONObject.optInt("bitrate", 0);
                                                                    int i11 = (strOptString.startsWith("audio/mp4") ? 100000000 : 0) + iOptInt;
                                                                    if (i11 > i10) {
                                                                        str3 = strOptString;
                                                                        i8 = iOptInt;
                                                                        i10 = i11;
                                                                        strProxyUrl = strOptString2;
                                                                    }
                                                                } catch (Throwable unused3) {
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable unused4) {
                                                    }
                                                }
                                                i9++;
                                                this = this;
                                                str = str;
                                                length = i2;
                                                i6 = i4;
                                            }
                                        }
                                        i9++;
                                        this = this;
                                        str = str;
                                        length = i2;
                                        i6 = i4;
                                    } catch (Throwable unused5) {
                                        i3 = 0;
                                    }
                                } catch (Throwable unused6) {
                                    i2 = length;
                                    i4 = i6;
                                }
                                i3 = 0;
                                httpURLConnection = httpURLConnection2;
                                if (httpURLConnection != null) {
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Throwable unused7) {
                                    }
                                }
                            }
                            if (strProxyUrl != null) {
                                AudioHttpServer audioHttpServer = this.audioServer;
                                if (audioHttpServer != null) {
                                    strProxyUrl = audioHttpServer.proxyUrl(strProxyUrl);
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("ok", true);
                                jSONObject2.put("url", strProxyUrl);
                                jSONObject2.put("mime", str3);
                                jSONObject2.put("bitrate", i8);
                                jSONObject2.put("source", "invidious");
                                jSONObject2.put("title", jSONObject.optString("title", ""));
                                jSONObject2.put("artist", jSONObject.optString("author", ""));
                                try {
                                    j2 = Long.parseLong(jSONObject.optString("lengthSeconds", "0"));
                                } catch (Throwable unused8) {
                                    j2 = 0;
                                }
                                jSONObject2.put("duration", j2 * 1000);
                                String string = jSONObject2.toString();
                                this.ytAudioCache.put(str, string);
                                this.ytAudioCacheAt.put(str, Long.valueOf(System.currentTimeMillis()));
                                if (this.ytAudioCache.size() > 80) {
                                    this.ytAudioCache.clear();
                                    this.ytAudioCacheAt.clear();
                                }
                                Log.i(TAG, "yt audio via invidious " + str2);
                                if (httpURLConnection2 != null) {
                                    try {
                                        httpURLConnection2.disconnect();
                                    } catch (Throwable unused9) {
                                    }
                                }
                                return string;
                            }
                            if (httpURLConnection2 != null) {
                                try {
                                    httpURLConnection2.disconnect();
                                } catch (Throwable unused10) {
                                }
                            }
                            i3 = 0;
                        }
                    }
                } catch (Throwable unused11) {
                    strArr = strArr2;
                    i2 = length;
                    i3 = i5;
                    i4 = i6;
                }
            } catch (Throwable unused12) {
                strArr = strArr2;
                i2 = length;
                i3 = i5;
                i4 = i6;
            }
            i6 = i4 + 1;
            i5 = i3;
            strArr2 = strArr;
            length = i2;
        }
    }

    private static String firstRunText(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return "";
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("runs");
            return (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? jSONObject.optString("simpleText", "") : jSONObjectOptJSONObject.optString("text", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    private static long parseDurationMs(String str) {
        long j2 = 0;
        if (str == null) {
            return 0L;
        }
        try {
            long j3 = 0;
            for (String str2 : str.trim().split(":")) {
                j3 = (j3 * 60) + Long.parseLong(str2.trim());
            }
            j2 = 1000;
            return j3 * 1000;
        } catch (Throwable unused) {
            return j2;
        }
    }

    private static String extractJsonObject(String str, int i2) {
        if (i2 < 0 || i2 >= str.length() || str.charAt(i2) != '{') {
            return null;
        }
        boolean z2 = false;
        boolean z3 = false;
        int i3 = 0;
        for (int i4 = i2; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z2) {
                if (z3) {
                    z3 = false;
                } else if (cCharAt == '\\') {
                    z3 = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '{') {
                i3++;
            } else if (cCharAt == '}' && (i3 = i3 - 1) == 0) {
                return str.substring(i2, i4 + 1);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File resolveAudioPath(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() == 0 || str.indexOf(0) >= 0 || audioMime(str).length() == 0) {
                return null;
            }
            File file = new File(str);
            if (file.exists() && file.isFile() && file.length() > 0 && file.length() <= MAX_AUDIO_FILE) {
                String canonicalPath = file.getCanonicalPath();
                boolean zStartsWith = canonicalPath.startsWith(String.valueOf(importedMusicDir().getCanonicalPath()) + File.separator);
                if (!zStartsWith) {
                    zStartsWith = canonicalPath.startsWith(String.valueOf(new File("/storage/emulated/0").getCanonicalPath()) + File.separator);
                }
                if (zStartsWith) {
                    return file;
                }
                return null;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String audioMime(String str) {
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
        return lowerCase.endsWith(".flac") ? "audio/flac" : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    public String audioChunkJson(String str, long j2, int i2) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                if (!str.contains("..") && (str.startsWith("/storage/") || str.startsWith("/sdcard/"))) {
                    String strAudioMime = audioMime(str);
                    if (strAudioMime.length() == 0) {
                        jSONObject.put("ok", false);
                        jSONObject.put("msg", "unsupported file type");
                        return jSONObject.toString();
                    }
                    boolean z2 = true;
                    int iMax = Math.max(1, Math.min(i2, MAX_CHUNK));
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    File file = new File(str);
                    if (file.exists() && file.isFile() && file.length() <= MAX_AUDIO_FILE) {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                        try {
                            if (j2 > file.length()) {
                                j2 = file.length();
                            }
                            randomAccessFile.seek(j2);
                            byte[] bArrCopyOf = new byte[iMax];
                            int i3 = 0;
                            while (i3 < iMax) {
                                int i4 = randomAccessFile.read(bArrCopyOf, i3, iMax - i3);
                                if (i4 <= 0) {
                                    break;
                                }
                                i3 += i4;
                            }
                            jSONObject.put("ok", true);
                            jSONObject.put("mime", strAudioMime);
                            jSONObject.put("offset", j2);
                            jSONObject.put("read", i3);
                            jSONObject.put("size", file.length());
                            if (j2 + ((long) i3) < file.length()) {
                                z2 = false;
                            }
                            jSONObject.put("eof", z2);
                            if (i3 != iMax) {
                                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                            }
                            jSONObject.put("data", Base64.encodeToString(bArrCopyOf, 2));
                            jSONObject = jSONObject.toString();
                            return jSONObject;
                        } finally {
                            try {
                                randomAccessFile.close();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                    jSONObject.put("ok", false);
                    jSONObject.put("msg", "file unavailable");
                    return jSONObject.toString();
                }
            } catch (Throwable th) {
                try {
                    jSONObject.put("ok", false);
                    jSONObject.put("msg", "read failed: " + th);
                } catch (Throwable unused2) {
                }
                return jSONObject.toString();
            }
        }
        jSONObject.put("ok", false);
        jSONObject.put("msg", "invalid path");
        return jSONObject.toString();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == REQ_AUDIO) {
            boolean z2 = false;
            if (iArr != null) {
                boolean z3 = false;
                for (int i3 : iArr) {
                    if (i3 == 0) {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("granted", z2);
            } catch (Throwable unused) {
            }
            jsEvent("audioPerm", jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String versionName() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            return "0.3.0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String iconDataUri(PackageManager packageManager, ApplicationInfo applicationInfo) {
        try {
            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
            if (applicationIcon == null) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(MAX_IMPORT_FILES, MAX_IMPORT_FILES, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            applicationIcon.setBounds(0, 0, MAX_IMPORT_FILES, MAX_IMPORT_FILES);
            applicationIcon.draw(canvas);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 92, byteArrayOutputStream);
            bitmapCreateBitmap.recycle();
            return "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String kernelJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fullVersion", Natives.getFullVersion());
            jSONObject2.put("hookType", Natives.getHookType());
            jSONObject2.put("kernelApi", Natives.getKernelUAPIVersion());
            jSONObject2.put("managerApi", Natives.getManagerUAPIVersion());
            jSONObject2.put("lkm", Natives.isLkmMode());
            jSONObject2.put("safeMode", Natives.isSafeMode());
            jSONObject2.put("isManager", Natives.isManager());
            jSONObject2.put("suCount", Natives.getSuperuserCount());
            jSONObject.put("ok", true);
            jSONObject.put("info", jSONObject2);
            JSONArray jSONArray = new JSONArray();
            addedSwitch(jSONArray, "su", "SU compatibility (su in shell)", "Ships the su binary shim into shell processes.", Natives.isSuEnabled());
            addedSwitch(jSONArray, "kernel_umount", "Kernel un-mount", "Let the kernel un-mount module mounts for non-root processes.", Natives.isKernelUmountEnabled());
            addedSwitch(jSONArray, "default_umount", "Unmount modules by default", "Unmount modules for apps that are not allowed root.", Natives.isDefaultUmountModules());
            addedSwitch(jSONArray, "selinux_hide", "SELinux hide", "Hide SukiSU's SELinux context changes from detection.", Natives.isSelinuxHideEnabled());
            addedSwitch(jSONArray, "mount_hide", "Mount hide", "Hide module mounts from /proc/mounts.", Natives.isMountHideEnabled());
            addedSwitch(jSONArray, "avc_spoof", "AVC spoof", "Spoof AVC denials generated by the manager.", Natives.isAvcSpoofEnabled());
            jSONObject.put("switches", jSONArray);
            return jSONObject.toString();
        } catch (Throwable th) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ok", false);
                jSONObject3.put("msg", "SukiSU kernel not reachable (" + th.getMessage() + ") — root the headset first.");
                return jSONObject3.toString();
            } catch (Throwable unused) {
                return "{\"ok\":false}";
            }
        }
    }

    private void addedSwitch(JSONArray jSONArray, String str, String str2, String str3, boolean z2) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        jSONObject.put("label", str2);
        jSONObject.put("desc", str3);
        jSONObject.put("value", z2);
        jSONObject.put("enabled", true);
        jSONArray.put(jSONObject);
    }

    private void handleAudioImport(int i2, Intent intent) {
        if (i2 != -1 || intent == null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ok", false);
                jSONObject.put("cancelled", true);
                jsEvent("audioImported", jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        final ArrayList arrayList = new ArrayList();
        try {
            ClipData clipData = intent.getClipData();
            if (clipData != null) {
                for (int i3 = 0; i3 < clipData.getItemCount() && arrayList.size() < MAX_IMPORT_FILES; i3++) {
                    Uri uri = clipData.getItemAt(i3).getUri();
                    if (uri != null) {
                        arrayList.add(uri);
                    }
                }
            } else if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
        } catch (Throwable unused2) {
        }
        if (arrayList.isEmpty()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ok", false);
                jSONObject2.put("msg", "No files selected");
                jsEvent("audioImported", jSONObject2);
                return;
            } catch (Throwable unused3) {
                return;
            }
        }
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.8
            /* JADX WARN: Code duplicated, block: B:112:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:118:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:142:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:29:0x009f  */
            @Override // java.lang.Runnable
            public void run() {
                String string;
                Cursor cursorQuery;
                String string2;
                int i4;
                File file;
                InputStream inputStreamOpenInputStream;
                byte b2;
                File fileImportedMusicDir = GoingparaActivity.this.importedMusicDir();
                boolean z2 = false;
                int i5 = 0;
                int i6 = 0;
                for (Uri uri2 : arrayList) {
                    FileOutputStream fileOutputStream = null;
                    try {
                        cursorQuery = GoingparaActivity.this.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    string2 = cursorQuery.getString(z2 ? 1 : 0);
                                } else {
                                    string2 = null;
                                }
                            } catch (Throwable unused4) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                string2 = null;
                            }
                        } else {
                            string2 = null;
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable unused6) {
                            }
                        }
                    } catch (Throwable unused7) {
                        cursorQuery = null;
                    }
                    String str = "track";
                    if (string2 != null) {
                        try {
                            if (string2.length() == 0) {
                                string2 = "track";
                            }
                        } catch (Throwable unused8) {
                            i4 = i5;
                            inputStreamOpenInputStream = null;
                            file = null;
                            i6++;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable unused9) {
                                }
                            }
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (file != null) {
                                try {
                                    file.delete();
                                } catch (Throwable unused11) {
                                }
                            }
                            i5 = i4;
                        }
                    } else {
                        string2 = "track";
                    }
                    String strTrim = string2.replaceAll("[\\\\/:*?\"<>|\\x00-\\x1f]", "_").trim();
                    if (strTrim.length() != 0) {
                        str = strTrim;
                    }
                    String lowerCase = str.toLowerCase(Locale.US);
                    if (GoingparaActivity.audioMime(lowerCase).length() != 0) {
                        String strSubstring = lowerCase.substring(z2 ? 1 : 0, lowerCase.lastIndexOf(46));
                        String strSubstring2 = str.substring(str.lastIndexOf(46));
                        File file2 = new File(fileImportedMusicDir, str);
                        int i7 = 1;
                        while (file2.exists()) {
                            i4 = i5;
                            try {
                                file2 = new File(fileImportedMusicDir, String.valueOf(strSubstring) + " (" + i7 + ")" + strSubstring2);
                                i7++;
                                i5 = i4;
                            } catch (Throwable unused12) {
                                inputStreamOpenInputStream = null;
                                file = null;
                                i6++;
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                if (file != null) {
                                    file.delete();
                                }
                                i5 = i4;
                            }
                        }
                        inputStreamOpenInputStream = GoingparaActivity.this.getContentResolver().openInputStream(uri2);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                file = new File(fileImportedMusicDir, ".import-" + System.nanoTime() + ".tmp");
                                try {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                    try {
                                        byte[] bArr = new byte[32768];
                                        long j2 = 0;
                                        while (true) {
                                            int i8 = inputStreamOpenInputStream.read(bArr);
                                            if (i8 <= 0) {
                                                b2 = z2 ? 1 : 0;
                                                i4 = i5;
                                                break;
                                            }
                                            i4 = i5;
                                            j2 += (long) i8;
                                            if (j2 > GoingparaActivity.MAX_IMPORT_FILE) {
                                                b2 = 1;
                                                break;
                                            }
                                            z2 = false;
                                            z2 = false;
                                            try {
                                                fileOutputStream2.write(bArr, 0, i8);
                                                i5 = i4;
                                            } catch (Throwable unused13) {
                                                fileOutputStream = fileOutputStream2;
                                                i6++;
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                if (inputStreamOpenInputStream != null) {
                                                    inputStreamOpenInputStream.close();
                                                }
                                                if (file != null) {
                                                    file.delete();
                                                }
                                                i5 = i4;
                                            }
                                        }
                                        try {
                                            fileOutputStream2.close();
                                        } catch (Throwable unused14) {
                                        }
                                        try {
                                            inputStreamOpenInputStream.close();
                                        } catch (Throwable unused15) {
                                        }
                                        if (b2 != 0 || j2 <= 0) {
                                            file.delete();
                                            i6++;
                                            i5 = i4;
                                        } else {
                                            try {
                                                if (file.renameTo(file2)) {
                                                    i5 = i4 + 1;
                                                } else {
                                                    try {
                                                        file.delete();
                                                    } catch (Throwable unused16) {
                                                    }
                                                    i6++;
                                                    i5 = i4;
                                                }
                                            } catch (Throwable unused17) {
                                                inputStreamOpenInputStream = null;
                                                z2 = false;
                                                i6++;
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                if (inputStreamOpenInputStream != null) {
                                                    inputStreamOpenInputStream.close();
                                                }
                                                if (file != null) {
                                                    file.delete();
                                                }
                                                i5 = i4;
                                            }
                                        }
                                        z2 = false;
                                    } catch (Throwable unused18) {
                                        i4 = i5;
                                    }
                                } catch (Throwable unused19) {
                                    i4 = i5;
                                }
                            } catch (Throwable unused20) {
                                i4 = i5;
                                file = null;
                            }
                        }
                    }
                    i6++;
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    if (i5 > 0) {
                        z2 = true;
                    }
                    jSONObject3.put("ok", z2);
                    jSONObject3.put("added", i5);
                    jSONObject3.put("failed", i6);
                    if (i5 > 0) {
                        StringBuilder sb = new StringBuilder("Added ");
                        sb.append(i5);
                        sb.append(" track");
                        sb.append(i5 == 1 ? "" : "s");
                        sb.append(i6 > 0 ? " · " + i6 + " skipped" : "");
                        string = sb.toString();
                    } else {
                        string = "No audio files were added";
                    }
                    jSONObject3.put("msg", string);
                    GoingparaActivity.this.jsEvent("audioImported", jSONObject3);
                } catch (Throwable unused21) {
                }
            }
        }, "custard-audio-import").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pickZip() {
        try {
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            intent.addFlags(1);
            startActivityForResult(Intent.createChooser(intent, "Select module ZIP"), REQ_ZIP);
        } catch (Throwable th) {
            jsToast("No file picker available: " + th, "bad");
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == REQ_AUDIO_IMPORT) {
            handleAudioImport(i3, intent);
            return;
        }
        if (i2 != REQ_ZIP) {
            return;
        }
        if (i3 != -1 || intent == null || intent.getData() == null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cancelled", true);
                jsEvent("moduleInstall", jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        final Uri data = intent.getData();
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.9
            @Override // java.lang.Runnable
            public void run() {
                String str;
                String str2;
                byte[] byteArray = null;
                try {
                    InputStream inputStreamOpenInputStream = GoingparaActivity.this.getContentResolver().openInputStream(data);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalStateException("cannot open file");
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i4 = inputStreamOpenInputStream.read(bArr);
                        if (i4 > 0) {
                            if (byteArrayOutputStream.size() + i4 > GoingparaActivity.MAX_ZIP_BYTES) {
                                inputStreamOpenInputStream.close();
                                throw new IllegalStateException("ZIP larger than 32 MB");
                            }
                            byteArrayOutputStream.write(bArr, 0, i4);
                        } else {
                            inputStreamOpenInputStream.close();
                            str = null;
                            byteArray = byteArrayOutputStream.toByteArray();
                            break;
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        if (byteArray == null) {
                            jSONObject2.put("ok", false);
                            if (str == null) {
                                str = "ZIP read failed";
                            }
                            jSONObject2.put("msg", str);
                        } else {
                            RootShell.Result resultRunWithInput = RootShell.runWithInput("cat > /data/local/tmp/custard_module.zip && /data/adb/ksud module install /data/local/tmp/custard_module.zip 2>&1; rc=$?; rm -f /data/local/tmp/custard_module.zip; exit $rc", byteArray, 60000L);
                            boolean z2 = resultRunWithInput.code == 0 && !resultRunWithInput.timedOut;
                            String strTrim = resultRunWithInput.out == null ? "" : resultRunWithInput.out.trim();
                            if (resultRunWithInput.timedOut) {
                                str2 = "Install timed out";
                            } else if (z2) {
                                str2 = "Module installed";
                            } else {
                                str2 = "Install failed (code " + resultRunWithInput.code + ")";
                            }
                            if (strTrim.length() > 0) {
                                String strReplace = strTrim.replace('\n', ' ');
                                if (strReplace.length() > 140) {
                                    strReplace = String.valueOf(strReplace.substring(0, 140)) + "...";
                                }
                                str2 = String.valueOf(str2) + ": " + strReplace;
                            }
                            jSONObject2.put("ok", z2);
                            jSONObject2.put("msg", str2);
                            jSONObject2.put("pending", false);
                            jSONObject2.put("silent", false);
                        }
                    } catch (Throwable th) {
                        try {
                            jSONObject2.put("ok", false);
                            jSONObject2.put("msg", "Install failed: " + th);
                        } catch (Throwable unused2) {
                        }
                    }
                    GoingparaActivity.this.jsEvent("moduleInstall", jSONObject2);
                } catch (Throwable th2) {
                    str = "ZIP read failed: " + th2.getMessage();
                }
            }
        }, "gp-module-install").start();
    }

    private Object adbObj() throws Exception {
        return Class.forName("W1.b").getField("a").get(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object runnerObj() throws Exception {
        return Class.forName("W1.r").getField("o").get(null);
    }

    private static String resultOut(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            return String.valueOf(obj.getClass().getField("b").get(obj));
        } catch (Throwable unused) {
            return String.valueOf(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String adbRun(int i2, String... strArr) {
        try {
            Object objAdbObj = adbObj();
            return resultOut(objAdbObj.getClass().getMethod("k", Context.class, Integer.TYPE, String[].class).invoke(objAdbObj, getApplicationContext(), Integer.valueOf(i2), strArr));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String adbSerialNow() {
        try {
            Object objAdbObj = adbObj();
            Object objInvoke = objAdbObj.getClass().getMethod("f", Context.class).invoke(objAdbObj, getApplicationContext());
            if (objInvoke == null) {
                return null;
            }
            return String.valueOf(objInvoke);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String adbConnect(String str, int i2) {
        try {
            Object objAdbObj = adbObj();
            return resultOut(objAdbObj.getClass().getMethod("b", Context.class, String.class, Integer.TYPE).invoke(objAdbObj, getApplicationContext(), str, Integer.valueOf(i2)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String adbPair(String str, String str2) {
        try {
            Object objAdbObj = adbObj();
            return resultOut(objAdbObj.getClass().getMethod("h", Context.class, String.class, String.class).invoke(objAdbObj, getApplicationContext(), str, str2));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kickAdbCheck() {
        this.adbChecking = true;
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    final String strAdbSerialNow = GoingparaActivity.this.adbSerialNow();
                    if ((strAdbSerialNow == null || strAdbSerialNow.length() == 0) && SystemClock.uptimeMillis() - GoingparaActivity.this.lastAutoConnectAt > 12000) {
                        GoingparaActivity.this.lastAutoConnectAt = SystemClock.uptimeMillis();
                        strAdbSerialNow = GoingparaActivity.this.autoConnectAdb();
                    }
                    boolean z2 = GoingparaActivity.this.adbConnected;
                    GoingparaActivity.this.adbConnected = strAdbSerialNow != null && strAdbSerialNow.length() > 0;
                    GoingparaActivity goingparaActivity = GoingparaActivity.this;
                    goingparaActivity.adbSerial = goingparaActivity.adbConnected ? strAdbSerialNow : "";
                    if (z2 != GoingparaActivity.this.adbConnected) {
                        GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.10.1
                            @Override // java.lang.Runnable
                            public void run() {
                                GoingparaActivity.this.onAdbConnected(GoingparaActivity.this.adbConnected ? strAdbSerialNow : null);
                            }
                        });
                    }
                } finally {
                    GoingparaActivity.this.adbChecking = false;
                }
            }
        }, "gp-adb-check").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String autoConnectAdb() {
        ArrayList<String> arrayList = new ArrayList();
        addCandidate(arrayList, this.connectEndpoint);
        addCandidate(arrayList, this.prefs.getString("connect_host", ""));
        addCandidate(arrayList, this.prefs.getString("last_serial", ""));
        addCandidate(arrayList, hostPortWith5555(this.prefs.getString("pair_host", "")));
        addCandidate(arrayList, "127.0.0.1:5555");
        addCandidate(arrayList, "localhost:5555");
        int i2 = 0;
        for (String str : arrayList) {
            if (i2 >= 3) {
                return null;
            }
            i2++;
            adbConnect(str, 4);
            String strAdbSerialNow = adbSerialNow();
            if (strAdbSerialNow != null && strAdbSerialNow.length() > 0) {
                this.prefs.edit().putString("connect_host", str).putString("last_serial", strAdbSerialNow).apply();
                return strAdbSerialNow;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdbConnected(String str) {
        if (str == null) {
            refreshWifiDbg();
            return;
        }
        if (!this.pairing) {
            this.pairStatus = "Headset connected · " + str;
        }
        this.pairFailed = false;
        if (this.prefs.getBoolean("keep_adb", true)) {
            keepWirelessDebugging(false);
        }
        refreshWifiDbg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openDevSettings() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$DevelopmentSettingsDashboardActivity"));
        intent.addFlags(268435456);
        try {
            try {
                startActivity(intent);
            } catch (Throwable unused) {
                Intent intent2 = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
                intent2.addFlags(268435456);
                startActivity(intent2);
            }
        } catch (Throwable unused2) {
            toast("Opening Android Developer Settings...");
            new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.11
                @Override // java.lang.Runnable
                public void run() {
                    RootShell.run("am start -n com.android.settings/.Settings$DevelopmentSettingsDashboardActivity -f 0x10000000 2>&1", 8000L);
                }
            }, "gp-devsettings").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean launchManagerApp() {
        try {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.sukisu.nova");
            if (launchIntentForPackage == null) {
                jsToast("SukiSU Nova is not installed yet — root the headset first.", "bad");
                return false;
            }
            launchIntentForPackage.addFlags(268435456);
            startActivity(launchIntentForPackage);
            return true;
        } catch (Throwable th) {
            Log.w(TAG, "open manager failed: " + th);
            jsToast("Could not open SukiSU Nova.", "bad");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openExternal(final String str) {
        this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(268435456);
                    GoingparaActivity.this.startActivity(intent);
                } catch (Throwable th) {
                    GoingparaActivity.this.toast("Could not open link: " + th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doPair(final String str, final String str2) {
        if (this.pairing) {
            return;
        }
        if (str.length() == 0 || !str.contains(":")) {
            this.pairFailed = true;
            this.pairStatus = "Enter the pairing IP:port shown on the headset dialog.";
            jsToast(this.pairStatus, "bad");
        } else {
            if (str2.length() < 4) {
                this.pairFailed = true;
                this.pairStatus = "Enter the pairing code shown on the headset.";
                jsToast(this.pairStatus, "bad");
                return;
            }
            this.pairing = true;
            this.pairFailed = false;
            this.pairStatus = "Pairing with " + str + "…";
            this.prefs.edit().putString("pair_host", str).apply();
            new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.13
                @Override // java.lang.Runnable
                public void run() {
                    String str3;
                    String strTrim;
                    String strAdbPair = GoingparaActivity.this.adbPair(str, str2);
                    boolean zContains = strAdbPair.toLowerCase(Locale.US).contains("successfully paired");
                    if (zContains) {
                        GoingparaActivity.this.adbRun(10, "kill-server");
                        GoingparaActivity.this.adbRun(12, "start-server");
                        ArrayList<String> arrayList = new ArrayList();
                        GoingparaActivity.addCandidate(arrayList, GoingparaActivity.this.connectEndpoint);
                        GoingparaActivity.addCandidate(arrayList, GoingparaActivity.this.prefs.getString("connect_host", ""));
                        GoingparaActivity.addCandidate(arrayList, GoingparaActivity.hostPortWith5555(str));
                        GoingparaActivity.addCandidate(arrayList, "127.0.0.1:5555");
                        GoingparaActivity.addCandidate(arrayList, "localhost:5555");
                        str3 = null;
                        for (String str4 : arrayList) {
                            GoingparaActivity.this.adbConnect(str4, 8);
                            String strAdbSerialNow = GoingparaActivity.this.adbSerialNow();
                            if (strAdbSerialNow != null && strAdbSerialNow.length() > 0) {
                                GoingparaActivity.this.prefs.edit().putString("connect_host", str4).apply();
                                str3 = strAdbSerialNow;
                                break;
                            }
                            str3 = strAdbSerialNow;
                        }
                    } else {
                        str3 = null;
                    }
                    boolean z2 = str3 != null && str3.length() > 0;
                    GoingparaActivity.this.adbConnected = z2;
                    GoingparaActivity.this.adbSerial = z2 ? str3 : "";
                    if (zContains && z2) {
                        GoingparaActivity.this.prefs.edit().putString("last_serial", str3).apply();
                        GoingparaActivity.this.pairFailed = false;
                        GoingparaActivity.this.pairStatus = "Headset connected · " + str3;
                    } else if (zContains) {
                        GoingparaActivity.this.pairFailed = false;
                        GoingparaActivity.this.pairStatus = "Paired — waiting for ADB connection. Keep Wireless debugging ON, then reconnect.";
                    } else {
                        GoingparaActivity.this.pairFailed = true;
                        if (strAdbPair == null) {
                            strTrim = "";
                        } else {
                            strTrim = strAdbPair.trim();
                        }
                        if (strTrim.length() > 110) {
                            strTrim = String.valueOf(strTrim.substring(0, 110)) + "…";
                        }
                        GoingparaActivity goingparaActivity = GoingparaActivity.this;
                        StringBuilder sb = new StringBuilder("Pairing failed — check IP:port and code");
                        sb.append(strTrim.length() > 0 ? " (" + strTrim + ")" : "");
                        sb.append(".");
                        goingparaActivity.pairStatus = sb.toString();
                    }
                    GoingparaActivity.this.pairing = false;
                    Log.i(GoingparaActivity.TAG, "pair " + str + " ok=" + zContains + " serial=" + str3);
                    final String str5 = z2 ? str3 : null;
                    if (z2) {
                        GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.13.1
                            @Override // java.lang.Runnable
                            public void run() {
                                GoingparaActivity.this.onAdbConnected(str5);
                            }
                        });
                    }
                }
            }, "gp-pair").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doReconnect(final boolean z2) {
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.14
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                GoingparaActivity.addCandidate(arrayList, GoingparaActivity.this.connectEndpoint);
                GoingparaActivity.addCandidate(arrayList, GoingparaActivity.this.prefs.getString("connect_host", ""));
                GoingparaActivity.addCandidate(arrayList, GoingparaActivity.hostPortWith5555(GoingparaActivity.this.prefs.getString("pair_host", "")));
                GoingparaActivity.addCandidate(arrayList, "127.0.0.1:5555");
                GoingparaActivity.addCandidate(arrayList, "localhost:5555");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    GoingparaActivity.this.adbConnect((String) it.next(), 6);
                }
                String strAdbSerialNow = GoingparaActivity.this.adbSerialNow();
                boolean z3 = strAdbSerialNow != null && strAdbSerialNow.length() > 0;
                GoingparaActivity.this.adbConnected = z3;
                GoingparaActivity.this.adbSerial = z3 ? strAdbSerialNow : "";
                if (z3) {
                    GoingparaActivity.this.prefs.edit().putString("last_serial", strAdbSerialNow).apply();
                    GoingparaActivity.this.pairFailed = false;
                    GoingparaActivity.this.pairStatus = "Headset connected · " + strAdbSerialNow;
                    GoingparaActivity.this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GoingparaActivity.this.onAdbConnected(GoingparaActivity.this.adbSerial);
                        }
                    });
                    return;
                }
                if (z2) {
                    GoingparaActivity.this.pairFailed = true;
                    GoingparaActivity.this.pairStatus = "Headset not connected. Pair it first, or check Wireless debugging.";
                }
            }
        }, "gp-reconnect").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addCandidate(List<String> list, String str) {
        if (str == null || !str.contains(":") || list.contains(str)) {
            return;
        }
        list.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String hostPortWith5555(String str) {
        int iLastIndexOf;
        if (str == null || str.length() == 0 || (iLastIndexOf = str.lastIndexOf(58)) <= 0) {
            return "";
        }
        return String.valueOf(str.substring(0, iLastIndexOf)) + ":5555";
    }

    private void setupDiscovery() {
        try {
            this.nsd = (NsdManager) getSystemService("servicediscovery");
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService("wifi");
            if (wifiManager != null) {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("goingpara-mdns");
                this.multicast = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
                this.multicast.acquire();
            }
        } catch (Throwable unused) {
        }
        this.pairingDisc = newDiscoveryListener(true);
        this.connectDisc = newDiscoveryListener(false);
    }

    private NsdManager.DiscoveryListener newDiscoveryListener(final boolean z2) {
        return new NsdManager.DiscoveryListener() { // from class: com.goingpara.app.GoingparaActivity.15
            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStarted(String str) {
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStopped(String str) {
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStartDiscoveryFailed(String str, int i2) {
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStopDiscoveryFailed(String str, int i2) {
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
                try {
                    NsdManager nsdManager = GoingparaActivity.this.nsd;
                    final boolean z3 = z2;
                    nsdManager.resolveService(nsdServiceInfo, new NsdManager.ResolveListener() { // from class: com.goingpara.app.GoingparaActivity.15.1
                        @Override // android.net.nsd.NsdManager.ResolveListener
                        public void onResolveFailed(NsdServiceInfo nsdServiceInfo2, int i2) {
                        }

                        @Override // android.net.nsd.NsdManager.ResolveListener
                        public void onServiceResolved(NsdServiceInfo nsdServiceInfo2) {
                            String hostAddress;
                            try {
                                InetAddress host = nsdServiceInfo2.getHost();
                                hostAddress = host != null ? host.getHostAddress() : null;
                            } catch (Throwable unused) {
                            }
                            if (hostAddress == null || hostAddress.length() == 0 || hostAddress.contains("%")) {
                                return;
                            }
                            if (hostAddress.contains(":")) {
                                hostAddress = "[" + hostAddress + "]";
                            }
                            String str = String.valueOf(hostAddress) + ":" + nsdServiceInfo2.getPort();
                            if (z3) {
                                GoingparaActivity.this.pairEndpoint = str;
                            } else {
                                GoingparaActivity.this.connectEndpoint = str;
                            }
                        }
                    });
                } catch (Throwable unused) {
                }
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
                if (!z2 || GoingparaActivity.this.pairEndpoint.length() <= 0) {
                    return;
                }
                GoingparaActivity.this.pairEndpoint = "";
            }
        };
    }

    private void startDiscovery() {
        if (this.nsd == null || this.discoveryRunning) {
            return;
        }
        this.discoveryRunning = true;
        try {
            this.nsd.discoverServices("_adb-tls-pairing._tcp.", 1, this.pairingDisc);
        } catch (Throwable unused) {
        }
        try {
            this.nsd.discoverServices("_adb-tls-connect._tcp.", 1, this.connectDisc);
        } catch (Throwable unused2) {
        }
    }

    private void stopDiscovery() {
        if (this.nsd == null || !this.discoveryRunning) {
            return;
        }
        this.discoveryRunning = false;
        try {
            this.nsd.stopServiceDiscovery(this.pairingDisc);
        } catch (Throwable unused) {
        }
        try {
            this.nsd.stopServiceDiscovery(this.connectDisc);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRootLive() {
        if (this.rootCheckBusy) {
            return;
        }
        this.rootCheckBusy = true;
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.16
            @Override // java.lang.Runnable
            public void run() {
                File file;
                try {
                    file = new File("/system/bin/su");
                } catch (Throwable unused) {
                }
                GoingparaActivity.this.rootLive = file.exists() && file.canExecute();
                GoingparaActivity.this.rootCheckBusy = false;
            }
        }, "gp-root-check").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String stateName() {
        try {
            Object objRunnerObj = runnerObj();
            Object objInvoke = objRunnerObj.getClass().getMethod("r", null).invoke(objRunnerObj, null);
            if (objInvoke == null) {
                return "IDLE";
            }
            return objInvoke.toString();
        } catch (Throwable unused) {
            return "IDLE";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String stateMessage() {
        try {
            Object objRunnerObj = runnerObj();
            Object objInvoke = objRunnerObj.getClass().getMethod("q", null).invoke(objRunnerObj, null);
            if (objInvoke == null) {
                return "";
            }
            return String.valueOf(objInvoke);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String stateLog() {
        int iIntValue;
        String strValueOf;
        try {
            Object objRunnerObj = runnerObj();
            Object obj = objRunnerObj.getClass().getField("g").get(objRunnerObj);
            if (obj == null) {
                return "";
            }
            Method method = null;
            if (obj instanceof List) {
                iIntValue = ((List) obj).size();
            } else {
                iIntValue = ((Integer) obj.getClass().getMethod("size", null).invoke(obj, null)).intValue();
                method = obj.getClass().getMethod("get", Integer.TYPE);
            }
            int iMin = Math.min(iIntValue, 12);
            StringBuilder sb = new StringBuilder();
            for (int i2 = iMin - 1; i2 >= 0; i2--) {
                Object objInvoke = obj instanceof List ? ((List) obj).get(i2) : method.invoke(obj, Integer.valueOf(i2));
                if (objInvoke != null) {
                    try {
                        strValueOf = String.valueOf(String.valueOf(objInvoke.getClass().getField("a").get(objInvoke))) + "  " + String.valueOf(objInvoke.getClass().getField("b").get(objInvoke)) + "  " + String.valueOf(objInvoke.getClass().getField("c").get(objInvoke));
                    } catch (Throwable unused) {
                        strValueOf = String.valueOf(objInvoke);
                    }
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(strValueOf);
                }
            }
            return sb.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRootTap() {
        String strStateName = stateName();
        if (strStateName.equals("RUNNING")) {
            return;
        }
        if (!this.adbConnected) {
            jsToast("Connect your headset first.", "bad");
            return;
        }
        if (this.rootLive || strStateName.equals("DONE")) {
            this.ui.post(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.17
                @Override // java.lang.Runnable
                public void run() {
                    GoingparaActivity.this.launchManagerApp();
                }
            });
            return;
        }
        this.rootStartError = "";
        this.rootRebootTriggered = false;
        this.startedAt = SystemClock.uptimeMillis();
        this.rootRequested = true;
        this.rootRequestedAt = this.startedAt;
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.18
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Object objRunnerObj = GoingparaActivity.this.runnerObj();
                    objRunnerObj.getClass().getMethod("I", Context.class, Boolean.TYPE).invoke(objRunnerObj, GoingparaActivity.this.getApplicationContext(), Boolean.TRUE);
                } catch (Throwable th) {
                    GoingparaActivity.this.rootRequested = false;
                    GoingparaActivity.this.rootStartError = String.valueOf(th);
                    Log.e(GoingparaActivity.TAG, "root start failed", th);
                    GoingparaActivity.this.jsToast("Root failed to start: " + th, "bad");
                }
            }
        }, "gp-root-start").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRootDone() {
        String strStateName = stateName();
        if (strStateName.equals("DONE")) {
            this.rootRebootTriggered = false;
            if (this.postDoneHandled) {
                return;
            }
            this.postDoneHandled = true;
            grantSecureSettings();
            if (this.prefs.getBoolean("keep_adb", true)) {
                keepWirelessDebugging(false);
            }
            jsToast("Root complete — opening SukiSU Nova.", "ok");
            refreshWifiDbg();
            this.ui.postDelayed(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.19
                @Override // java.lang.Runnable
                public void run() {
                    GoingparaActivity.this.launchManagerApp();
                }
            }, 900L);
            return;
        }
        if (strStateName.equals("FAILED")) {
            this.postDoneHandled = false;
            String strStateMessage = stateMessage();
            if (this.rootRebootTriggered) {
                return;
            }
            this.rootRebootTriggered = true;
            skipBootAutoRootForRepair();
            jsToast("Root needs a fresh boot — rebooting headset now. Tap ROOT again after it boots.", "ok");
            Log.i(TAG, "root failed, requesting reboot: " + strStateMessage);
            triggerRootReboot();
            return;
        }
        this.postDoneHandled = false;
        if (strStateName.equals("IDLE")) {
            this.rootRebootTriggered = false;
        }
    }

    private void skipBootAutoRootForRepair() {
        try {
            this.prefs.edit().putBoolean("skip_boot_autoroot", true).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean adbReboot(String str) {
        String[] strArr;
        int iIntValue;
        String strValueOf;
        String lowerCase = "";
        try {
            Object objAdbObj = adbObj();
            if (str != null && str.length() > 0) {
                strArr = new String[]{"-s", str, "reboot"};
            } else {
                strArr = new String[]{"reboot"};
            }
            Object objInvoke = objAdbObj.getClass().getMethod("k", Context.class, Integer.TYPE, String[].class).invoke(objAdbObj, getApplicationContext(), 12, strArr);
            try {
                iIntValue = ((Integer) objInvoke.getClass().getField("a").get(objInvoke)).intValue();
            } catch (Throwable unused) {
                iIntValue = -1;
            }
            try {
                strValueOf = String.valueOf(objInvoke.getClass().getField("b").get(objInvoke));
            } catch (Throwable unused2) {
                strValueOf = "";
            }
            Log.i(TAG, "adb reboot code=" + iIntValue + " out=" + strValueOf);
            if (iIntValue == 0) {
                return true;
            }
            if (strValueOf != null) {
                lowerCase = strValueOf.toLowerCase(Locale.US);
            }
            return lowerCase.contains("closed") || lowerCase.contains("connection reset") || lowerCase.contains("protocol fault");
        } catch (Throwable th) {
            Log.w(TAG, "adb reboot exception: " + th);
            return false;
        }
    }

    private void triggerRootReboot() {
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.20
            @Override // java.lang.Runnable
            public void run() {
                String strAdbSerialNow = GoingparaActivity.this.adbSerialNow();
                if (strAdbSerialNow == null || strAdbSerialNow.length() == 0) {
                    strAdbSerialNow = GoingparaActivity.this.adbSerial;
                }
                boolean zAdbReboot = GoingparaActivity.this.adbReboot(strAdbSerialNow);
                if (!zAdbReboot && strAdbSerialNow != null && strAdbSerialNow.length() > 0) {
                    zAdbReboot = GoingparaActivity.this.adbReboot("");
                }
                if (!zAdbReboot) {
                    try {
                        RootShell.Result resultRun = RootShell.run("/system/bin/su -c reboot", 8000L);
                        zAdbReboot = resultRun.code == 0;
                        Log.i(GoingparaActivity.TAG, "su reboot code=" + resultRun.code + " out=" + resultRun.out);
                    } catch (Throwable unused) {
                    }
                }
                if (!zAdbReboot) {
                    try {
                        GoingparaActivity.this.prefs.edit().putBoolean("skip_boot_autoroot", false).commit();
                    } catch (Throwable unused2) {
                    }
                    GoingparaActivity.this.jsToast("Root failed and automatic reboot did not go through — reboot the headset manually, then tap ROOT.", "bad");
                    Log.e(GoingparaActivity.TAG, "root repair reboot failed");
                    return;
                }
                Log.i(GoingparaActivity.TAG, "root repair reboot issued");
            }
        }, "gp-root-reboot").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRootOnBootPref(boolean z2) {
        getSharedPreferences("tiramisu_settings", 0).edit().putBoolean("root_on_boot", z2).apply();
        if (z2) {
            grantSecureSettings();
            keepWirelessDebugging(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readRootOnBoot() {
        try {
            return getSharedPreferences("tiramisu_settings", 0).getBoolean("root_on_boot", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    private boolean canWriteSecure() {
        return checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int readAdbWifi() {
        try {
            return Settings.Global.getInt(getContentResolver(), "adb_wifi_enabled", 0);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private void grantSecureSettings() {
        execQuiet(new String[]{"/system/bin/sh", "-c", "su -c 'pm grant " + getPackageName() + " android.permission.WRITE_SECURE_SETTINGS 2>/dev/null; settings put global adb_wifi_enabled 1' >/dev/null 2>&1"});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshWifiDbg() {
        String strConcat;
        int adbWifi = readAdbWifi();
        boolean zCanWriteSecure = canWriteSecure();
        if (adbWifi == 1) {
            strConcat = "Wireless debugging is ON (adb_wifi_enabled = 1)".concat(zCanWriteSecure ? " · settings write granted" : " · settings write not granted yet");
        } else if (adbWifi == 0) {
            strConcat = "Wireless debugging is OFF (adb_wifi_enabled = 0)".concat(zCanWriteSecure ? " — toggle Keep alive to switch it on" : " — root first or grant WRITE_SECURE_SETTINGS");
        } else {
            strConcat = "adb_wifi_enabled unreadable on this build";
        }
        this.wifiDbgText = strConcat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void keepWirelessDebugging(final boolean z2) {
        final boolean z3;
        try {
            if (canWriteSecure()) {
                z3 = true;
                Settings.Global.putInt(getContentResolver(), "adb_wifi_enabled", 1);
                Settings.Global.putInt(getContentResolver(), "adb_enabled", 1);
            } else {
                z3 = false;
            }
        } catch (Throwable unused) {
        }
        new Thread(new Runnable() { // from class: com.goingpara.app.GoingparaActivity.21
            @Override // java.lang.Runnable
            public void run() {
                if (!z3) {
                    GoingparaActivity.this.execQuiet(new String[]{"/system/bin/sh", "-c", "su -c 'settings put global adb_wifi_enabled 1; setprop persist.adb.tcp.port 5555; setprop service.adb.tcp.port 5555' >/dev/null 2>&1"});
                    try {
                        Thread.sleep(800L);
                    } catch (InterruptedException unused2) {
                    }
                }
                GoingparaActivity.this.refreshWifiDbg();
                if (z2) {
                    GoingparaActivity goingparaActivity = GoingparaActivity.this;
                    goingparaActivity.jsToast(goingparaActivity.readAdbWifi() == 1 ? "Wireless debugging is ON." : "Could not enable wireless debugging (root required first).", GoingparaActivity.this.readAdbWifi() == 1 ? "ok" : "bad");
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execQuiet(String[] strArr) {
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            try {
                processExec.waitFor();
            } catch (Throwable unused) {
            }
            try {
                processExec.getInputStream().close();
            } catch (Throwable unused2) {
            }
            processExec.getErrorStream().close();
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toast(String str) {
        Toast.makeText(this, str, 0).show();
    }
}
