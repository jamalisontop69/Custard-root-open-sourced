package p039o;

import A.I;
import E1.e;
import F1.t;
import O0.o;
import S0.h;
import S1.b;
import androidx.compose.foundation.gestures.a;
import p003b0.c;
import p033m.a0;
import p033m.h0;
import p034m0.d;
import p034m0.g;
import p050s1.m;
import p052t0.AbstractC0534f;

/* JADX INFO: renamed from: o.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0469u0 {
    public InterfaceC0456n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f6063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0453m f6064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N f6065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f6067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6068g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public U f6069h = a.a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0463r0 f6070i = new C0463r0(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I f6071j = new I(this, 25);

    public C0469u0(InterfaceC0456n0 interfaceC0456n0, h0 h0Var, C0453m c0453m, N n2, boolean z2, d dVar) {
        this.a = interfaceC0456n0;
        this.f6063b = h0Var;
        this.f6064c = c0453m;
        this.f6065d = n2;
        this.f6066e = z2;
        this.f6067f = dVar;
    }

    public static final long a(C0469u0 c0469u0, U u2, long j2, int i2) {
        g gVar = c0469u0.f6067f.a;
        g gVar2 = null;
        g gVar3 = (gVar == null || !gVar.f3055t) ? null : (g) AbstractC0534f.k(gVar);
        long jM0 = 0;
        long jC = gVar3 != null ? gVar3.C(j2, i2) : 0L;
        long jG = c.g(j2, jC);
        long jD = c0469u0.d(c0469u0.g(u2.a(c0469u0.f(c0469u0.d(c.a(jG, 0.0f, c0469u0.f6065d == N.f5873i ? 1 : 2))))));
        long jG2 = c.g(jG, jD);
        g gVar4 = c0469u0.f6067f.a;
        if (gVar4 != null && gVar4.f3055t) {
            gVar2 = (g) AbstractC0534f.k(gVar4);
        }
        g gVar5 = gVar2;
        if (gVar5 != null) {
            jM0 = gVar5.m0(jD, jG2, i2);
        }
        return c.h(c.h(jC, jD), jM0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j2, p062w1.d dVar) {
        C0458o0 c0458o0;
        t tVar;
        if (dVar instanceof C0458o0) {
            c0458o0 = (C0458o0) dVar;
            int i2 = c0458o0.f6041n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0458o0.f6041n = i2 - Integer.MIN_VALUE;
            } else {
                c0458o0 = new C0458o0(this, dVar);
            }
        } else {
            c0458o0 = new C0458o0(this, dVar);
        }
        Object obj = c0458o0.f6039l;
        Object obj2 = p065x1.a.f7495h;
        int i3 = c0458o0.f6041n;
        if (i3 == 0) {
            h.R(obj);
            t tVar2 = new t();
            tVar2.f804h = j2;
            a0 a0Var = a0.f5448h;
            e c0462q0 = new C0462q0(this, tVar2, j2, null);
            c0458o0.f6038k = tVar2;
            c0458o0.f6041n = 1;
            if (e(a0Var, c0462q0, c0458o0) == obj2) {
                return obj2;
            }
            tVar = tVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = c0458o0.f6038k;
            h.R(obj);
        }
        return new o(tVar.f804h);
    }

    public final float c(float f2) {
        return this.f6066e ? f2 * (-1) : f2;
    }

    public final long d(long j2) {
        return this.f6066e ? c.i(-1.0f, j2) : j2;
    }

    public final Object e(a0 a0Var, e eVar, p062w1.d dVar) {
        Object objC = this.a.c(a0Var, new C0467t0(this, eVar, null), dVar);
        return objC == p065x1.a.f7495h ? objC : m.a;
    }

    public final float f(long j2) {
        return this.f6065d == N.f5873i ? c.d(j2) : c.e(j2);
    }

    public final long g(float f2) {
        if (f2 == 0.0f) {
            return 0L;
        }
        return this.f6065d == N.f5873i ? b.v(f2, 0.0f) : b.v(0.0f, f2);
    }
}
