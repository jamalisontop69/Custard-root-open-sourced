package Z1;

import F1.j;
import J.C0135n0;
import android.content.Context;
import android.widget.Toast;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f3919j;

    public /* synthetic */ a(Context context, b bVar, int i2) {
        this.f3917h = i2;
        this.f3918i = context;
        this.f3919j = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f3919j;
        Context context = this.f3918i;
        switch (this.f3917h) {
            case 0:
                Toast.makeText(context, "Tiramisu " + bVar.f3920b + " is out - see Settings > Updates", 1).show();
                return;
            default:
                C0135n0 c0135n0 = d.a;
                try {
                    File file = new File(context.getCacheDir(), "tiramisu-update.apk");
                    URLConnection uRLConnectionOpenConnection = new URL(bVar.f3921c).openConnection();
                    j.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    long contentLengthLong = httpURLConnection.getContentLengthLong();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[65536];
                            long j2 = 0;
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 < 0) {
                                    H1.a.n(fileOutputStream, null);
                                    H1.a.n(inputStream, null);
                                    d.a.setValue(c.f3928m);
                                    d.f("Installing " + bVar.f3920b);
                                    d.d(context, file);
                                    return;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                                j2 += (long) i2;
                                if (contentLengthLong > 0) {
                                    d.f3931b.h(K1.j.s(j2 / contentLengthLong, 0.0f, 1.0f));
                                }
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    H1.a.n(inputStream, th);
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                H1.a.n(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                } catch (Exception e2) {
                    d.a.setValue(c.f3929n);
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "Download failed";
                    }
                    d.f(message);
                    return;
                }
        }
    }
}
