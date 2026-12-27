package p052t0;

import E1.a;
import E1.c;
import F1.k;
import M1.A;
import p006c0.K;
import p036n.l;
import p036n.o;
import p039o.N;
import p050s1.m;
import p053t1.u;
import p054u.T;
import p055u0.U;
import p066y.p0;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f6786j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Object obj, int i2) {
        super(0);
        this.f6785i = i2;
        this.f6786j = obj;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f6785i) {
            case 0:
                K k2 = Z.f6787N;
                ((c) this.f6786j).k(k2);
                k2.f4391B = k2.f4405v.c(k2.f4408y, k2.f4390A, k2.f4409z);
                return m.a;
            case 1:
                return new T((S.k) this.f6786j, u.f6912h);
            case 2:
                A.b(((p055u0.T) this.f6786j).f7183j, null);
                return m.a;
            case 3:
                ((U) this.f6786j).f7186b = null;
                return m.a;
            case 4:
                p060w.c cVar = (p060w.c) this.f6786j;
                cVar.f7472P.k(Boolean.valueOf(!cVar.f7471O));
                return m.a;
            case 5:
                ((o) this.f6786j).a.setValue(l.a);
                return m.a;
            case 6:
                return ((p066y.T) this.f6786j).d();
            default:
                return new p0((N) this.f6786j, 0.0f);
        }
    }
}
