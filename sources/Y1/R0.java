package Y1;

import J.C0111b0;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.List;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R0 implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3465i;

    public /* synthetic */ R0(int i2, boolean z2) {
        this.f3464h = i2;
        this.f3465i = z2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        final boolean z2 = this.f3465i;
        switch (this.f3464h) {
            case 0:
                Context context = (Context) obj;
                F1.j.e(context, "app");
                SimpleDateFormat simpleDateFormat = V1.D.a;
                return V1.D.i(context, z2, true, true, false);
            default:
                Z.c cVar = (Z.c) obj;
                F1.j.e(cVar, "$this$drawWithCache");
                List listA0 = p053t1.m.a0(new C0316s(C0316s.b(0.09f, e1.d())), new C0316s(C0316s.f4448f));
                long jV = S1.b.v(p003b0.f.d(cVar.f3904h.c()), 0.0f);
                long jC = cVar.f3904h.c();
                if (jC == 9205357640488583168L) {
                    S1.a.V();
                    throw null;
                }
                final p006c0.H h2 = new p006c0.H(listA0, jV, K1.j.p(Math.max(Float.intBitsToFloat((int) ((jC >> 32) & 2147483647L)), Float.intBitsToFloat((int) (jC & 2147483647L))), 1.0f) * 0.72f, 0);
                return cVar.a(new C0111b0(3, new E1.c() { // from class: Y1.d1
                    @Override // E1.c
                    public final Object k(Object obj2) {
                        p010e0.d dVar = (p010e0.d) obj2;
                        F1.j.e(dVar, "$this$onDrawBehind");
                        if (!z2) {
                            p010e0.d.s0(dVar, h2, 0L, 0L, 0.0f, null, 126);
                        }
                        return p050s1.m.a;
                    }
                }));
        }
    }
}
