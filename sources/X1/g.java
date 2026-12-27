package X1;

import J.C0114d;
import J.C0135n0;
import J.Z;
import S0.h;
import T.q;
import T.u;
import V1.C0216h;
import V1.M;
import W1.m;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p050s1.j;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f3306b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f3307c = new q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0135n0 f3308d = C0114d.M(Boolean.FALSE, Z.f1892m);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f3309e = S1.b.K(new C0216h(8));

    public static d a(String str) {
        Object next;
        F1.j.e(str, "id");
        ListIterator listIterator = f3307c.listIterator();
        do {
            u uVar = (u) listIterator;
            if (!uVar.hasNext()) {
                next = null;
                break;
            }
            next = uVar.next();
        } while (!F1.j.a(((d) next).a, str));
        return (d) next;
    }

    public static void b(Context context) {
        File file = new File(context.getFilesDir(), "scripts.json");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (file.isFile()) {
            try {
                JSONObject jSONObject = new JSONObject(K1.j.P(file));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("categories");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    String strOptString = jSONObject2.optString("id");
                    F1.j.d(strOptString, "optString(...)");
                    String strOptString2 = jSONObject2.optString("name");
                    F1.j.d(strOptString2, "optString(...)");
                    arrayList.add(new a(strOptString, strOptString2, jSONObject2.optBoolean("enabled", true)));
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("scripts");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i3);
                    String strOptString3 = jSONObject3.optString("id");
                    F1.j.d(strOptString3, "optString(...)");
                    String strOptString4 = jSONObject3.optString("name");
                    F1.j.d(strOptString4, "optString(...)");
                    String strOptString5 = jSONObject3.isNull("category") ? null : jSONObject3.optString("category");
                    String strOptString6 = jSONObject3.optString("target", "ALL");
                    F1.j.d(strOptString6, "optString(...)");
                    boolean zOptBoolean = jSONObject3.optBoolean("enabled", true);
                    String strOptString7 = jSONObject3.optString("fileName");
                    F1.j.d(strOptString7, "optString(...)");
                    d dVar = new d(strOptString3, strOptString4, strOptString5, strOptString6, zOptBoolean, strOptString7);
                    if (strOptString3.length() > 0) {
                        arrayList2.add(dVar);
                    }
                }
            } catch (Throwable th) {
                h.t(th);
            }
        }
        c(new m(arrayList, 2, arrayList2));
    }

    public static void c(E1.a aVar) {
        if (F1.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.b();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((Handler) f3309e.getValue()).post(new M(aVar, 3, countDownLatch));
        countDownLatch.await(5L, TimeUnit.SECONDS);
    }
}
