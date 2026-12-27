package X;

import A0.h;
import A0.m;
import A0.p;
import C0.C0043g;
import D0.j;
import V1.M;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p055u0.H0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    public static void a(c cVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        H0 h2;
        m mVar;
        E1.c cVar2;
        int i2 = 0;
        while (i2 < longSparseArray.size()) {
            int i3 = i2 + 1;
            long jKeyAt = longSparseArray.keyAt(i2);
            ViewTranslationResponse viewTranslationResponseJ = j.j(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseJ != null && (value = viewTranslationResponseJ.getValue("android:text")) != null && (text = value.getText()) != null && (h2 = (H0) cVar.e().f((int) jKeyAt)) != null && (mVar = h2.a) != null) {
                A0.a aVar = (A0.a) H1.a.y(mVar.f133d, h.f109j);
                if (aVar != null && (cVar2 = (E1.c) aVar.f90b) != null) {
                }
            }
            i2 = i3;
        }
    }

    public final void b(c cVar, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        m mVar;
        String strU;
        for (long j2 : jArr) {
            H0 h2 = (H0) cVar.e().f((int) j2);
            if (h2 != null && (mVar = h2.a) != null) {
                j.l();
                ViewTranslationRequest.Builder builderH = j.h(cVar.f3261h.getAutofillId(), mVar.f136g);
                List list = (List) H1.a.y(mVar.f133d, p.f173u);
                if (list != null && (strU = p031l0.c.u(list, "\n")) != null) {
                    builderH.setValue("android:text", TranslationRequestValue.forText(new C0043g(strU, null, 6)));
                    consumer.accept(builderH.build());
                }
            }
        }
    }

    public final void c(c cVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (F1.j.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a(cVar, longSparseArray);
        } else {
            cVar.f3261h.post(new M(cVar, 2, longSparseArray));
        }
    }
}
