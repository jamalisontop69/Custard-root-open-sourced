package p030l;

import F1.j;
import J.AbstractC0110b;
import J.C0114d;
import J.C0127j0;
import J.C0131l0;
import J.C0135n0;
import J.O0;
import J.W0;
import J.Z;
import T.n;
import T.q;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements W0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f5242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0135n0 f5243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0135n0 f5244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f5245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0135n0 f5246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0127j0 f5247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0135n0 f5249o;
    public AbstractC0390s p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0131l0 f5250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final U f5252s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ k0 f5253t;

    public h0(k0 k0Var, Object obj, AbstractC0390s abstractC0390s, o0 o0Var) {
        this.f5253t = k0Var;
        this.f5242h = o0Var;
        Z z2 = Z.f1892m;
        C0135n0 c0135n0M = C0114d.M(obj, z2);
        this.f5243i = c0135n0M;
        Object objK = null;
        this.f5244j = C0114d.M(AbstractC0377e.l(0.0f, null, 7), z2);
        this.f5245k = C0114d.M(new c0(b(), o0Var, obj, c0135n0M.getValue(), abstractC0390s), z2);
        this.f5246l = C0114d.M(Boolean.TRUE, z2);
        this.f5247m = C0114d.K(-1.0f);
        this.f5249o = C0114d.M(obj, z2);
        this.p = abstractC0390s;
        long jF = a().f();
        int i2 = AbstractC0110b.f1898b;
        this.f5250q = new C0131l0(jF);
        Float f2 = (Float) x0.a.get(o0Var);
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            AbstractC0390s abstractC0390s2 = (AbstractC0390s) o0Var.a.k(obj);
            int iB = abstractC0390s2.b();
            for (int i3 = 0; i3 < iB; i3++) {
                abstractC0390s2.e(fFloatValue, i3);
            }
            objK = this.f5242h.f5286b.k(abstractC0390s2);
        }
        this.f5252s = AbstractC0377e.l(0.0f, objK, 3);
    }

    public final c0 a() {
        return (c0) this.f5245k.getValue();
    }

    public final C b() {
        return (C) this.f5244j.getValue();
    }

    public final void d() {
        if (this.f5247m.g() == -1.0f) {
            this.f5251r = true;
            boolean zA = j.a(a().f5202c, a().f5203d);
            C0135n0 c0135n0 = this.f5249o;
            if (zA) {
                c0135n0.setValue(a().f5202c);
            } else {
                c0135n0.setValue(a().d(0L));
                this.p = a().e(0L);
            }
        }
    }

    public final void e(Object obj, boolean z2) {
        C0135n0 c0135n0 = this.f5243i;
        boolean zA = j.a(null, c0135n0.getValue());
        C0131l0 c0131l0 = this.f5250q;
        C0135n0 c0135n1 = this.f5245k;
        if (zA) {
            c0135n1.setValue(new c0(this.f5252s, this.f5242h, obj, obj, this.p.c()));
            this.f5248n = true;
            c0131l0.g(a().f());
            return;
        }
        C cB = (!z2 || this.f5251r || (b() instanceof U)) ? b() : this.f5252s;
        k0 k0Var = this.f5253t;
        long jMax = 0;
        c0135n1.setValue(new c0(k0Var.e() <= 0 ? cB : new V(cB, k0Var.e()), this.f5242h, obj, c0135n0.getValue(), this.p));
        c0131l0.g(a().f());
        this.f5248n = false;
        Boolean bool = Boolean.TRUE;
        C0135n0 c0135n2 = k0Var.f5265h;
        c0135n2.setValue(bool);
        if (k0Var.g()) {
            q qVar = k0Var.f5266i;
            int size = qVar.size();
            for (int i2 = 0; i2 < size; i2++) {
                h0 h0Var = (h0) qVar.get(i2);
                C0131l0 c0131l1 = h0Var.f5250q;
                jMax = Math.max(jMax, ((O0) n.t(c0131l1.f1923i, c0131l1)).f1856c);
                h0Var.d();
            }
            c0135n2.setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2, C c2) {
        this.f5243i.setValue(obj2);
        this.f5244j.setValue(c2);
        if (j.a(a().f5203d, obj) && j.a(a().f5202c, obj2)) {
            return;
        }
        e(obj, false);
    }

    public final void g(Object obj, C c2) {
        if (this.f5248n && j.a(obj, null)) {
            return;
        }
        C0135n0 c0135n0 = this.f5243i;
        boolean zA = j.a(c0135n0.getValue(), obj);
        C0127j0 c0127j0 = this.f5247m;
        if (zA && c0127j0.g() == -1.0f) {
            return;
        }
        c0135n0.setValue(obj);
        this.f5244j.setValue(c2);
        float fG = c0127j0.g();
        C0135n0 c0135n1 = this.f5249o;
        Object value = fG == -3.0f ? obj : c0135n1.getValue();
        C0135n0 c0135n2 = this.f5246l;
        e(value, !((Boolean) c0135n2.getValue()).booleanValue());
        c0135n2.setValue(Boolean.valueOf(c0127j0.g() == -3.0f));
        if (c0127j0.g() >= 0.0f) {
            c0135n1.setValue(a().d((long) (c0127j0.g() * a().f())));
        } else if (c0127j0.g() == -3.0f) {
            c0135n1.setValue(obj);
        }
        this.f5248n = false;
        c0127j0.h(-1.0f);
    }

    @Override // J.W0
    public final Object getValue() {
        return this.f5249o.getValue();
    }

    public final String toString() {
        return "current value: " + this.f5249o.getValue() + ", target: " + this.f5243i.getValue() + ", spec: " + b();
    }
}
