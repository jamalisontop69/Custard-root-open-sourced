package p034m0;

import A.y;
import M1.InterfaceC0190y;
import O0.o;
import S0.h;
import V.n;
import p003b0.c;
import p052t0.AbstractC0534f;
import p052t0.p0;
import p062w1.d;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements p0, a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f5607u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f5608v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f5609w;

    public g(a aVar, d dVar) {
        this.f5607u = aVar;
        this.f5608v = dVar == null ? new d() : dVar;
        this.f5609w = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // V.n
    public final void A0() {
        d dVar = this.f5608v;
        dVar.a = this;
        dVar.f5595b = new y(this, 23);
        dVar.f5596c = w0();
    }

    @Override // V.n
    public final void B0() {
        d dVar = this.f5608v;
        if (dVar.a == this) {
            dVar.a = null;
        }
    }

    @Override // p034m0.a
    public final long C(long j2, int i2) {
        boolean z2 = this.f3055t;
        g gVar = null;
        if (z2 && z2) {
            gVar = (g) AbstractC0534f.k(this);
        }
        long jC = gVar != null ? gVar.C(j2, i2) : 0L;
        return c.h(jC, this.f5607u.C(c.g(j2, jC), i2));
    }

    public final InterfaceC0190y I0() {
        g gVar = this.f3055t ? (g) AbstractC0534f.k(this) : null;
        if (gVar != null) {
            return gVar.I0();
        }
        InterfaceC0190y interfaceC0190y = this.f5608v.f5596c;
        if (interfaceC0190y != null) {
            return interfaceC0190y;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Override // p052t0.p0
    public final Object O() {
        return this.f5609w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // p034m0.a
    public final Object g0(long j2, long j3, d dVar) {
        e eVar;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        g gVar = this;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i2 = eVar.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.p = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, dVar);
            }
        } else {
            eVar = new e(this, dVar);
        }
        Object objG0 = eVar.f5600n;
        a aVar = a.f7495h;
        int i3 = eVar.p;
        if (i3 != 0) {
            if (i3 == 1) {
                long j9 = eVar.f5599m;
                long j10 = eVar.f5598l;
                gVar = eVar.f5597k;
                h.R(objG0);
                j5 = j9;
                j4 = j10;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j8 = eVar.f5598l;
                h.R(objG0);
            }
            j7 = ((o) objG0).a;
            j6 = j8;
            return new o(o.e(j6, j7));
        }
        h.R(objG0);
        a aVar2 = gVar.f5607u;
        eVar.f5597k = gVar;
        j4 = j2;
        eVar.f5598l = j4;
        j5 = j3;
        eVar.f5599m = j5;
        eVar.p = 1;
        objG0 = aVar2.g0(j2, j3, eVar);
        if (objG0 == aVar) {
            return aVar;
        }
        j6 = ((o) objG0).a;
        boolean z2 = gVar.f3055t;
        g gVar2 = (z2 && z2) ? (g) AbstractC0534f.k(gVar) : null;
        if (gVar2 != null) {
            long jE = o.e(j4, j6);
            long jD = o.d(j5, j6);
            eVar.f5597k = null;
            eVar.f5598l = j6;
            eVar.p = 2;
            objG0 = gVar2.g0(jE, jD, eVar);
            if (objG0 == aVar) {
                return aVar;
            }
            j8 = j6;
            j7 = ((o) objG0).a;
            j6 = j8;
        } else {
            j7 = 0;
        }
        return new o(o.e(j6, j7));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p034m0.a
    public final Object m(long j2, d dVar) {
        f fVar;
        long j3;
        long j4;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i2 = fVar.f5606o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.f5606o = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, dVar);
            }
        } else {
            fVar = new f(this, dVar);
        }
        Object objM = fVar.f5604m;
        a aVar = a.f7495h;
        int i3 = fVar.f5606o;
        if (i3 != 0) {
            if (i3 == 1) {
                j2 = fVar.f5603l;
                this = fVar.f5602k;
                h.R(objM);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = fVar.f5603l;
                h.R(objM);
            }
            return new o(o.e(j4, ((o) objM).a));
        }
        h.R(objM);
        boolean z2 = this.f3055t;
        g gVar = (z2 && z2) ? (g) AbstractC0534f.k(this) : null;
        if (gVar != null) {
            fVar.f5602k = this;
            fVar.f5603l = j2;
            fVar.f5606o = 1;
            objM = gVar.m(j2, fVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            j3 = 0;
        }
        long j5 = j2;
        g gVar2 = this;
        j4 = j3;
        a aVar2 = gVar2.f5607u;
        long jD = o.d(j5, j4);
        fVar.f5602k = null;
        fVar.f5603l = j4;
        fVar.f5606o = 2;
        objM = aVar2.m(jD, fVar);
        if (objM == aVar) {
            return aVar;
        }
        return new o(o.e(j4, ((o) objM).a));
        j3 = ((o) objM).a;
        long j6 = j2;
        g gVar3 = this;
        j4 = j3;
        a aVar3 = gVar3.f5607u;
        long jD2 = o.d(j6, j4);
        fVar.f5602k = null;
        fVar.f5603l = j4;
        fVar.f5606o = 2;
        objM = aVar3.m(jD2, fVar);
        if (objM == aVar) {
            return aVar;
        }
        return new o(o.e(j4, ((o) objM).a));
    }

    @Override // p034m0.a
    public final long m0(long j2, long j3, int i2) {
        long jM0 = this.f5607u.m0(j2, j3, i2);
        boolean z2 = this.f3055t;
        g gVar = null;
        if (z2 && z2) {
            gVar = (g) AbstractC0534f.k(this);
        }
        g gVar2 = gVar;
        return c.h(jM0, gVar2 != null ? gVar2.m0(c.h(j2, jM0), c.g(j3, jM0), i2) : 0L);
    }
}
