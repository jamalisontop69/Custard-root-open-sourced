package K0;

import C0.C0046j;
import C0.K;
import C0.o;
import C0.r;
import C0.w;
import C0.y;
import android.text.TextPaint;
import java.util.ArrayList;
import p006c0.AbstractC0313o;
import p006c0.InterfaceC0315q;
import p006c0.M;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final l a = new l(false);

    public static final boolean a(K k2) {
        w wVar;
        y yVar = k2.f527c;
        C0046j c0046j = (yVar == null || (wVar = yVar.f594b) == null) ? null : new C0046j(wVar.f593b);
        boolean z2 = false;
        if (c0046j != null && c0046j.a == 1) {
            z2 = true;
        }
        return !z2;
    }

    public static final void b(o oVar, InterfaceC0315q interfaceC0315q, AbstractC0313o abstractC0313o, float f2, M m2, N0.j jVar, p010e0.e eVar, int i2) {
        ArrayList arrayList = oVar.f568h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            r rVar = (r) arrayList.get(i3);
            rVar.a.g(interfaceC0315q, abstractC0313o, f2, m2, jVar, eVar, i2);
            interfaceC0315q.q(0.0f, rVar.a.b());
        }
    }

    public static final void c(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255));
    }
}
