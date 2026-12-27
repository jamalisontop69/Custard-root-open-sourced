package p037n0;

import E1.e;
import M1.A;
import M1.C0173g;
import M1.InterfaceC0172f;
import M1.p0;
import O0.b;
import S0.h;
import p003b0.f;
import p039o.C0475x0;
import p052t0.AbstractC0534f;
import p055u0.M0;
import p056u1.c;
import p062w1.d;
import p062w1.i;
import p062w1.j;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class D implements b, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f5669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F f5670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC0172f f5671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f5672k = j.f5707i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ F f5673l;

    public D(F f2, C0173g c0173g) {
        this.f5673l = f2;
        this.f5669h = c0173g;
        this.f5670i = f2;
    }

    @Override // O0.b
    public final float E() {
        return this.f5670i.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f5670i.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f5670i.W(i2);
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f5670i.Z(j2);
    }

    public final Object a(j jVar, d dVar) {
        C0173g c0173g = new C0173g(1, c.e(dVar));
        c0173g.s();
        this.f5672k = jVar;
        this.f5671j = c0173g;
        return c0173g.q();
    }

    public final long b() {
        F f2 = this.f5673l;
        f2.getClass();
        long jF0 = f2.f0(AbstractC0534f.t(f2).f6637A.d());
        long j2 = f2.D;
        return S1.b.y(Math.max(0.0f, f.d(jF0) - ((int) (j2 >> 32))) / 2.0f, Math.max(0.0f, f.b(jF0) - ((int) (j2 & 4294967295L))) / 2.0f);
    }

    @Override // O0.b
    public final float b0(float f2) {
        return f2 / this.f5670i.g();
    }

    @Override // p062w1.d
    public final void d(Object obj) {
        F f2 = this.f5673l;
        synchronized (f2.f5676A) {
            f2.f5676A.m(this);
        }
        this.f5669h.d(obj);
    }

    public final M0 e() {
        F f2 = this.f5673l;
        f2.getClass();
        return AbstractC0534f.t(f2).f6637A;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(long j2, e eVar, d dVar) throws Throwable {
        A a;
        Throwable th;
        p0 p0Var;
        InterfaceC0172f interfaceC0172f;
        if (dVar instanceof A) {
            a = (A) dVar;
            int i2 = a.f5662n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a.f5662n = i2 - Integer.MIN_VALUE;
            } else {
                a = new A(this, dVar);
            }
        } else {
            a = new A(this, dVar);
        }
        Object objI = a.f5660l;
        Object obj = a.f7495h;
        int i3 = a.f5662n;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p0Var = a.f5659k;
            try {
                h.R(objI);
                p0Var.a(C0424b.f5686h);
                return objI;
            } catch (Throwable th2) {
                th = th2;
                p0Var.a(C0424b.f5686h);
                throw th;
            }
        }
        h.R(objI);
        if (j2 <= 0 && (interfaceC0172f = this.f5671j) != null) {
            interfaceC0172f.d(h.t(new k(j2)));
        }
        p0 p0VarP = A.p(this.f5673l.w0(), null, null, new B(j2, this, null), 3);
        try {
            a.f5659k = p0VarP;
            a.f5662n = 1;
            objI = eVar.i(this, a);
            if (objI == obj) {
                return obj;
            }
            p0Var = p0VarP;
            p0Var.a(C0424b.f5686h);
            return objI;
        } catch (Throwable th3) {
            th = th3;
            p0Var = p0VarP;
            p0Var.a(C0424b.f5686h);
            throw th;
        }
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f5670i.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f5670i.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j2, C0475x0 c0475x0, d dVar) throws Throwable {
        C c2;
        if (dVar instanceof C) {
            c2 = (C) dVar;
            int i2 = c2.f5668m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2.f5668m = i2 - Integer.MIN_VALUE;
            } else {
                c2 = new C(this, dVar);
            }
        } else {
            c2 = new C(this, dVar);
        }
        Object objF = c2.f5666k;
        Object obj = a.f7495h;
        int i3 = c2.f5668m;
        try {
            if (i3 == 0) {
                h.R(objF);
                c2.f5668m = 1;
                objF = f(j2, c0475x0, c2);
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(objF);
            }
            return objF;
        } catch (k unused) {
            return null;
        }
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f5670i.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f5670i.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f5670i.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f5670i.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f5670i.g() * f2;
    }

    @Override // p062w1.d
    public final i v() {
        return j.f7487h;
    }
}
