package p055u0;

import E1.e;
import F1.j;
import F1.u;
import J.A0;
import J.C0;
import J.C0114d;
import J.D0;
import M1.A;
import M1.InterfaceC0190y;
import M1.Y;
import M1.p0;
import P1.I;
import S0.h;
import android.view.View;
import androidx.lifecycle.InterfaceC0293t;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f7218m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f7219n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D0 f7220o;
    public final /* synthetic */ InterfaceC0293t p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ b1 f7221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ View f7222r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(u uVar, D0 d2, InterfaceC0293t interfaceC0293t, b1 b1Var, View view, d dVar) {
        super(2, dVar);
        this.f7219n = uVar;
        this.f7220o = d2;
        this.p = interfaceC0293t;
        this.f7221q = b1Var;
        this.f7222r = view;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((a1) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        a1 a1Var = new a1(this.f7219n, this.f7220o, this.p, this.f7221q, this.f7222r, dVar);
        a1Var.f7218m = obj;
        return a1Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        Y y2;
        p0 p0VarP;
        a aVar = a.f7495h;
        int i2 = this.f7217l;
        m mVar = m.a;
        b1 b1Var = this.f7221q;
        InterfaceC0293t interfaceC0293t = this.p;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y2 = (Y) this.f7218m;
            try {
                h.R(obj);
                if (y2 != null) {
                    y2.a(null);
                }
                interfaceC0293t.c().f(b1Var);
                return mVar;
            } catch (Throwable th) {
                th = th;
                if (y2 != null) {
                    y2.a(null);
                }
                interfaceC0293t.c().f(b1Var);
                throw th;
            }
        }
        h.R(obj);
        InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f7218m;
        try {
            C0623w0 c0623w0 = (C0623w0) this.f7219n.f805h;
            if (c0623w0 != null) {
                I iA = e1.a(this.f7222r.getContext().getApplicationContext());
                try {
                    c0623w0.f7419h.h(((Number) iA.getValue()).floatValue());
                    p0VarP = A.p(interfaceC0190y, null, null, new Z0(iA, c0623w0, null), 3);
                } catch (Throwable th2) {
                    th = th2;
                    y2 = null;
                    if (y2 != null) {
                        y2.a(null);
                    }
                    interfaceC0293t.c().f(b1Var);
                    throw th;
                }
            } else {
                p0VarP = null;
            }
            try {
                D0 d2 = this.f7220o;
                this.f7218m = p0VarP;
                this.f7217l = 1;
                d2.getClass();
                C0 c2 = new C0(d2, null);
                p062w1.i iVar = this.f7855i;
                j.b(iVar);
                Object objW = A.w(d2.a, new A0(d2, c2, C0114d.G(iVar), null), this);
                if (objW != aVar) {
                    objW = mVar;
                }
                if (objW != aVar) {
                    objW = mVar;
                }
                if (objW == aVar) {
                    return aVar;
                }
                y2 = p0VarP;
                if (y2 != null) {
                    y2.a(null);
                }
                interfaceC0293t.c().f(b1Var);
                return mVar;
            } catch (Throwable th3) {
                p0 p0Var = p0VarP;
                th = th3;
                y2 = p0Var;
                if (y2 != null) {
                    y2.a(null);
                }
                interfaceC0293t.c().f(b1Var);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
