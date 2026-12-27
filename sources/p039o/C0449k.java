package p039o;

import M1.A;
import M1.C0183q;
import M1.EnumC0191z;
import O0.j;
import S1.b;
import V.n;
import p003b0.c;
import p003b0.d;
import p003b0.f;
import p037n0.h;
import p046r0.r;
import p052t0.AbstractC0534f;
import p052t0.InterfaceC0539k;
import p052t0.InterfaceC0549v;
import p052t0.Z;

/* JADX INFO: renamed from: o.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0449k extends n implements InterfaceC0549v, InterfaceC0539k {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public d f5991A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f5992B;
    public boolean D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public N f5994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0469u0 f5995v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5996w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InterfaceC0435d f5997x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f5999z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final h f5998y = new h(1);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f5993C = 0;

    public C0449k(N n2, C0469u0 c0469u0, boolean z2, InterfaceC0435d interfaceC0435d) {
        this.f5994u = n2;
        this.f5995v = c0469u0;
        this.f5996w = z2;
        this.f5997x = interfaceC0435d;
    }

    public static final float I0(C0449k c0449k, InterfaceC0435d interfaceC0435d) {
        d dVar;
        float fA;
        int iCompare;
        if (j.a(c0449k.f5993C, 0L)) {
            return 0.0f;
        }
        L.d dVar2 = c0449k.f5998y.a;
        int i2 = dVar2.f2163j;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = dVar2.f2161h;
            dVar = null;
            do {
                d dVar3 = (d) ((C0443h) objArr[i3]).a.b();
                if (dVar3 != null) {
                    long jY = b.y(dVar3.d(), dVar3.c());
                    long jS = K1.j.S(c0449k.f5993C);
                    int iOrdinal = c0449k.f5994u.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(f.b(jY), f.b(jS));
                    } else {
                        if (iOrdinal != 1) {
                            throw new C0183q();
                        }
                        iCompare = Float.compare(f.d(jY), f.d(jS));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar3;
                        break;
                    }
                    dVar = dVar3;
                    i3--;
                } else {
                    i3--;
                }
            } while (i3 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            d dVarJ0 = c0449k.f5992B ? c0449k.J0() : null;
            if (dVarJ0 == null) {
                return 0.0f;
            }
            dVar = dVarJ0;
        }
        long jS2 = K1.j.S(c0449k.f5993C);
        int iOrdinal2 = c0449k.f5994u.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = dVar.f4368d;
            float f3 = dVar.f4366b;
            fA = interfaceC0435d.a(f3, f2 - f3, f.b(jS2));
        } else {
            if (iOrdinal2 != 1) {
                throw new C0183q();
            }
            float f4 = dVar.f4367c;
            float f5 = dVar.a;
            fA = interfaceC0435d.a(f5, f4 - f5, f.d(jS2));
        }
        return fA;
    }

    public final d J0() {
        if (!this.f3055t) {
            return null;
        }
        Z zS = AbstractC0534f.s(this);
        r rVar = this.f5999z;
        if (rVar != null) {
            if (!rVar.M()) {
                rVar = null;
            }
            if (rVar != null) {
                return zS.d(rVar, false);
            }
        }
        return null;
    }

    public final boolean K0(d dVar, long j2) {
        long jM0 = M0(dVar, j2);
        return Math.abs(c.d(jM0)) <= 0.5f && Math.abs(c.e(jM0)) <= 0.5f;
    }

    public final void L0() {
        InterfaceC0435d interfaceC0435d = this.f5997x;
        if (interfaceC0435d == null) {
            interfaceC0435d = (InterfaceC0435d) AbstractC0534f.i(this, AbstractC0441g.a);
        }
        if (!(!this.D)) {
            throw new IllegalStateException("launchAnimation called when previous animation was running".toString());
        }
        A.p(w0(), null, EnumC0191z.f2288k, new C0447j(this, new X0(interfaceC0435d.b()), interfaceC0435d, null), 1);
    }

    public final long M0(d dVar, long j2) {
        long jS = K1.j.S(j2);
        int iOrdinal = this.f5994u.ordinal();
        if (iOrdinal == 0) {
            InterfaceC0435d interfaceC0435d = this.f5997x;
            if (interfaceC0435d == null) {
                interfaceC0435d = (InterfaceC0435d) AbstractC0534f.i(this, AbstractC0441g.a);
            }
            float f2 = dVar.f4368d;
            float f3 = dVar.f4366b;
            return b.v(0.0f, interfaceC0435d.a(f3, f2 - f3, f.b(jS)));
        }
        if (iOrdinal != 1) {
            throw new C0183q();
        }
        InterfaceC0435d interfaceC0435d2 = this.f5997x;
        if (interfaceC0435d2 == null) {
            interfaceC0435d2 = (InterfaceC0435d) AbstractC0534f.i(this, AbstractC0441g.a);
        }
        float f4 = dVar.f4367c;
        float f5 = dVar.a;
        return b.v(interfaceC0435d2.a(f5, f4 - f5, f.d(jS)), 0.0f);
    }

    @Override // p052t0.InterfaceC0549v
    public final void X(long j2) {
        int iF;
        d dVarJ0;
        long j3 = this.f5993C;
        this.f5993C = j2;
        int iOrdinal = this.f5994u.ordinal();
        if (iOrdinal == 0) {
            iF = F1.j.f((int) (j2 & 4294967295L), (int) (4294967295L & j3));
        } else {
            if (iOrdinal != 1) {
                throw new C0183q();
            }
            iF = F1.j.f((int) (j2 >> 32), (int) (j3 >> 32));
        }
        if (iF < 0 && (dVarJ0 = J0()) != null) {
            d dVar = this.f5991A;
            if (dVar == null) {
                dVar = dVarJ0;
            }
            if (!this.D && !this.f5992B && K0(dVar, j3) && !K0(dVarJ0, j2)) {
                this.f5992B = true;
                L0();
            }
            this.f5991A = dVarJ0;
        }
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
