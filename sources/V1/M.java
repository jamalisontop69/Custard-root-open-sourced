package V1;

import J.C0135n0;
import android.content.Context;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3101j;

    public /* synthetic */ M(Object obj, int i2, Object obj2) {
        this.f3099h = i2;
        this.f3101j = obj;
        this.f3100i = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:48:0x0149  */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Object objT;
        Z1.b bVar;
        String message;
        int i2 = 0;
        switch (this.f3099h) {
            case 0:
                Process process = (Process) this.f3101j;
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f3100i;
                byte[] bArr = new byte[8192];
                try {
                    InputStream inputStream = process.getInputStream();
                    while (true) {
                        try {
                            int i3 = inputStream.read(bArr);
                            if (i3 <= 0) {
                                H1.a.n(inputStream, null);
                                return;
                            }
                            synchronized (byteArrayOutputStream) {
                                try {
                                    if (byteArrayOutputStream.size() < 1048576) {
                                        byteArrayOutputStream.write(bArr, 0, Math.min(i3, 1048576 - byteArrayOutputStream.size()));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                H1.a.n(inputStream, th2);
                                throw th3;
                            }
                        }
                        return;
                    }
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                F1.u uVar = (F1.u) this.f3101j;
                ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) this.f3100i;
                byte[] bArr2 = new byte[8192];
                try {
                    Object obj = uVar.f805h;
                    F1.j.b(obj);
                    InputStream inputStream2 = ((Process) obj).getInputStream();
                    while (true) {
                        try {
                            int i4 = inputStream2.read(bArr2);
                            if (i4 <= 0) {
                                H1.a.n(inputStream2, null);
                                return;
                            }
                            synchronized (byteArrayOutputStream2) {
                                try {
                                    int size = 1048576 - byteArrayOutputStream2.size();
                                    if (size > 0) {
                                        byteArrayOutputStream2.write(bArr2, 0, Math.min(i4, size));
                                    }
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                                break;
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                H1.a.n(inputStream2, th5);
                                throw th6;
                            }
                        }
                        return;
                    }
                } catch (Throwable unused2) {
                    return;
                }
            case 2:
                X.a.a((X.c) this.f3101j, (LongSparseArray) this.f3100i);
                return;
            case 3:
                E1.a aVar = (E1.a) this.f3101j;
                CountDownLatch countDownLatch = (CountDownLatch) this.f3100i;
                try {
                    aVar.b();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 4:
                try {
                    URLConnection uRLConnectionOpenConnection = new URL("https://api.github.com/repos/justbytee/tiramisu/releases").openConnection();
                    F1.j.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestProperty("Accept", "application/vnd.github+json");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(15000);
                    InputStream inputStream3 = httpURLConnection.getInputStream();
                    F1.j.d(inputStream3, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream3, L1.a.a), 8192);
                    try {
                        objT = p031l0.c.N(bufferedReader);
                        H1.a.n(bufferedReader, null);
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            H1.a.n(bufferedReader, th7);
                            throw th8;
                        }
                    }
                } catch (Throwable th9) {
                    objT = S0.h.t(th9);
                }
                String str = (String) (objT instanceof p050s1.h ? null : objT);
                if (str != null) {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() == 0) {
                        bVar = null;
                    } else {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        String strOptString = jSONObject.optString("name");
                        if (L1.i.g0(strOptString)) {
                            strOptString = jSONObject.optString("tag_name");
                        }
                        F1.j.b(strOptString);
                        Pattern patternCompile = Pattern.compile("[^0-9.]");
                        F1.j.d(patternCompile, "compile(...)");
                        String strOptString2 = "";
                        String strReplaceAll = patternCompile.matcher(strOptString).replaceAll("");
                        F1.j.d(strReplaceAll, "replaceAll(...)");
                        if (L1.i.g0(strReplaceAll)) {
                            strReplaceAll = "0";
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("assets");
                        if (jSONArrayOptJSONArray == null) {
                            jSONArrayOptJSONArray = new JSONArray();
                        }
                        int length = jSONArrayOptJSONArray.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i5);
                            F1.j.d(jSONObject2, "getJSONObject(...)");
                            String strOptString3 = jSONObject2.optString("name");
                            F1.j.b(strOptString3);
                            if (strOptString3.endsWith(".apk")) {
                                strOptString2 = jSONObject2.optString("browser_download_url");
                                if (L1.i.g0(strOptString2)) {
                                    bVar = null;
                                } else {
                                    String strOptString4 = jSONObject.optString("body");
                                    F1.j.d(strOptString4, "optString(...)");
                                    bVar = new Z1.b(strReplaceAll, strOptString, strOptString2, strOptString4);
                                }
                            }
                        }
                        if (L1.i.g0(strOptString2)) {
                            bVar = null;
                        } else {
                            String strOptString5 = jSONObject.optString("body");
                            F1.j.d(strOptString5, "optString(...)");
                            bVar = new Z1.b(strReplaceAll, strOptString, strOptString2, strOptString5);
                        }
                    }
                } else {
                    bVar = null;
                }
                C0135n0 c0135n0 = Z1.d.a;
                E1.c cVar = (E1.c) this.f3101j;
                if (bVar == null) {
                    Z1.d.a.setValue(Z1.c.f3929n);
                    Throwable thA = p050s1.i.a(objT);
                    if (thA == null || (message = thA.getMessage()) == null) {
                        message = "Could not reach GitHub";
                    }
                    Z1.d.f(message);
                    cVar.k(null);
                    return;
                }
                Z1.d.f3933d.setValue(bVar);
                String strB = Z1.d.b((Context) this.f3100i);
                String str2 = bVar.a;
                F1.j.e(str2, "candidate");
                ArrayList arrayListE = Z1.d.e(str2);
                ArrayList arrayListE2 = Z1.d.e(strB);
                int iMax = Math.max(arrayListE.size(), arrayListE2.size());
                while (i2 < iMax) {
                    int iIntValue = ((Number) ((i2 < 0 || i2 >= arrayListE.size()) ? 0 : arrayListE.get(i2))).intValue();
                    int iIntValue2 = ((Number) ((i2 < 0 || i2 >= arrayListE2.size()) ? 0 : arrayListE2.get(i2))).intValue();
                    if (iIntValue != iIntValue2) {
                        if (iIntValue > iIntValue2) {
                            Z1.d.a.setValue(Z1.c.f3926k);
                            Z1.d.f("Update available: " + bVar.f3920b);
                        } else {
                            Z1.d.a.setValue(Z1.c.f3925j);
                            Z1.d.f("You are on the latest release");
                        }
                        cVar.k(bVar);
                        return;
                    }
                    i2++;
                }
                Z1.d.a.setValue(Z1.c.f3925j);
                Z1.d.f("You are on the latest release");
                cVar.k(bVar);
                return;
            case 5:
                p002b.l lVar = (p002b.l) this.f3101j;
                F1.j.e(lVar, "this$0");
                p002b.A a = (p002b.A) this.f3100i;
                F1.j.e(a, "$dispatcher");
                MainActivity mainActivity = (MainActivity) lVar;
                int i6 = p002b.l.f4326y;
                mainActivity.f4327h.a(new p002b.f(a, mainActivity));
                return;
            default:
                ((ProfileInstallerInitializer) this.f3101j).getClass();
                p038n1.h.a(Looper.getMainLooper()).postDelayed(new A((Context) this.f3100i, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
        }
    }
}
