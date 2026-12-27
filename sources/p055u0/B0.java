package p055u0;

import A.B;
import A.C0006g;
import B.j;
import J.C0114d;
import J.X0;
import M1.C0183q;
import S0.h;
import p052t0.AbstractC0534f;
import p052t0.f0;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class B0 {
    public static final X0 a = new X0(N.f7135K);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(B b2, C0006g c0006g, d dVar) {
        C0629z0 c0629z0;
        if (dVar instanceof C0629z0) {
            c0629z0 = (C0629z0) dVar;
            int i2 = c0629z0.f7435l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0629z0.f7435l = i2 - Integer.MIN_VALUE;
            } else {
                c0629z0 = new C0629z0(dVar);
            }
        } else {
            c0629z0 = new C0629z0(dVar);
        }
        Object obj = c0629z0.f7434k;
        int i3 = c0629z0.f7435l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
            throw new C0183q();
        }
        h.R(obj);
        if (!b2.f3044h.f3055t) {
            throw new IllegalArgumentException("establishTextInputSession called from an unattached node".toString());
        }
        f0 f0VarU = AbstractC0534f.u(b2);
        R.d dVar2 = (R.d) AbstractC0534f.t(b2).f6638B;
        dVar2.getClass();
        j.o(C0114d.N(dVar2, a));
        c0629z0.f7435l = 1;
        b(f0VarU, c0006g, c0629z0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(f0 f0Var, C0006g c0006g, d dVar) {
        A0 a2;
        if (dVar instanceof A0) {
            a2 = (A0) dVar;
            int i2 = a2.f7052l;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a2.f7052l = i2 - Integer.MIN_VALUE;
            } else {
                a2 = new A0(dVar);
            }
        } else {
            a2 = new A0(dVar);
        }
        Object obj = a2.f7051k;
        int i3 = a2.f7052l;
        if (i3 == 0) {
            h.R(obj);
            a2.f7052l = 1;
            ((C0618u) f0Var).I(c0006g, a2);
        } else {
            if (i3 == 1) {
                h.R(obj);
                throw new C0183q();
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
            throw new C0183q();
        }
    }
}
