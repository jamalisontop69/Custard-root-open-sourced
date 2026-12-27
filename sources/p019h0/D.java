package p019h0;

import A.F;
import E1.c;
import F1.k;
import I0.n;
import p010e0.d;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class D extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E f4661j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(E e2, int i2) {
        super(1);
        this.f4660i = i2;
        this.f4661j = e2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f4660i) {
            case 0:
                E e2 = this.f4661j;
                e2.f4664d = true;
                e2.f4666f.b();
                return m.a;
            default:
                d dVar = (d) obj;
                E e3 = this.f4661j;
                C0338c c0338c = e3.f4662b;
                float f2 = e3.f4671k;
                float f3 = e3.f4672l;
                n nVarB = dVar.B();
                long jH = nVarB.h();
                nVarB.d().k();
                try {
                    ((F) nVarB.a).B(f2, f3, 0L);
                    c0338c.a(dVar);
                    return m.a;
                } finally {
                    nVarB.d().c();
                    nVarB.p(jH);
                }
        }
    }
}
