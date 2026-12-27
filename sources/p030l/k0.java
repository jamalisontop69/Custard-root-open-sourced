package p030l;

import C.C0034x;
import E1.c;
import F1.j;
import G.E0;
import J.A;
import J.AbstractC0110b;
import J.C0114d;
import J.C0131l0;
import J.C0132m;
import J.C0135n0;
import J.C0152w0;
import J.O0;
import J.Z;
import M1.InterfaceC0190y;
import R1.d;
import T.n;
import T.q;
import java.io.Serializable;
import p027k.r;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public final N a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f5259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f5261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f5262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0131l0 f5263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0131l0 f5264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0135n0 f5265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f5266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f5267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f5268k;

    public k0(N n2, k0 k0Var, String str) {
        this.a = n2;
        this.f5259b = k0Var;
        this.f5260c = str;
        Object objC = c();
        Z z2 = Z.f1892m;
        this.f5261d = C0114d.M(objC, z2);
        this.f5262e = C0114d.M(new g0(c(), c()), z2);
        int i2 = AbstractC0110b.f1898b;
        this.f5263f = new C0131l0(0L);
        this.f5264g = new C0131l0(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f5265h = C0114d.M(bool, z2);
        this.f5266i = new q();
        this.f5267j = new q();
        this.f5268k = C0114d.M(bool, z2);
        C0114d.D(new r(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    public final void a(Serializable serializable, J.r rVar, int i2) {
        int i3;
        Object objK;
        Z z2;
        InterfaceC0190y interfaceC0190y;
        boolean zI;
        Object objK2;
        rVar.W(-1493585151);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(serializable) : rVar.i(serializable) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.g(this) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.A()) {
            rVar.P();
        } else if (g()) {
            rVar.U(1823992347);
            rVar.r(false);
        } else {
            rVar.U(1822507602);
            l(serializable);
            if (serializable.equals(c())) {
                C0131l0 c0131l0 = this.f5264g;
                if ((((O0) n.t(c0131l0.f1923i, c0131l0)).f1856c != Long.MIN_VALUE) || ((Boolean) this.f5265h.getValue()).booleanValue()) {
                    rVar.U(1822738893);
                    objK = rVar.K();
                    z2 = C0132m.a;
                    if (objK == z2) {
                        A a = new A(C0114d.z(rVar));
                        rVar.e0(a);
                        objK = a;
                    }
                    interfaceC0190y = ((A) objK).f1728h;
                    zI = rVar.i(interfaceC0190y) | ((i3 & 112) == 32);
                    objK2 = rVar.K();
                    if (zI || objK2 == z2) {
                        objK2 = new C0034x((d) interfaceC0190y, 21, this);
                        rVar.e0(objK2);
                    }
                    C0114d.d(interfaceC0190y, this, (c) objK2, rVar);
                    rVar.r(false);
                } else {
                    rVar.U(1823982427);
                    rVar.r(false);
                }
            } else {
                rVar.U(1822738893);
                objK = rVar.K();
                z2 = C0132m.a;
                if (objK == z2) {
                    A a2 = new A(C0114d.z(rVar));
                    rVar.e0(a2);
                    objK = a2;
                }
                interfaceC0190y = ((A) objK).f1728h;
                zI = rVar.i(interfaceC0190y) | ((i3 & 112) == 32);
                objK2 = rVar.K();
                if (zI) {
                    objK2 = new C0034x((d) interfaceC0190y, 21, this);
                    rVar.e0(objK2);
                } else {
                    objK2 = new C0034x((d) interfaceC0190y, 21, this);
                    rVar.e0(objK2);
                }
                C0114d.d(interfaceC0190y, this, (c) objK2, rVar);
                rVar.r(false);
            }
            rVar.r(false);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new E0(i2, 4, this, serializable);
        }
    }

    public final long b() {
        q qVar = this.f5266i;
        int size = qVar.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C0131l0 c0131l0 = ((h0) qVar.get(i2)).f5250q;
            jMax = Math.max(jMax, ((O0) n.t(c0131l0.f1923i, c0131l0)).f1856c);
        }
        q qVar2 = this.f5267j;
        int size2 = qVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            jMax = Math.max(jMax, ((k0) qVar2.get(i3)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.a.f5127b.getValue();
    }

    public final boolean d() {
        q qVar = this.f5266i;
        int size = qVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((h0) qVar.get(i2)).getClass();
        }
        q qVar2 = this.f5267j;
        int size2 = qVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (((k0) qVar2.get(i3)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        k0 k0Var = this.f5259b;
        if (k0Var != null) {
            return k0Var.e();
        }
        C0131l0 c0131l0 = this.f5263f;
        return ((O0) n.t(c0131l0.f1923i, c0131l0)).f1856c;
    }

    public final f0 f() {
        return (f0) this.f5262e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f5268k.getValue()).booleanValue();
    }

    public final void h(long j2, boolean z2) {
        C0131l0 c0131l0 = this.f5264g;
        long j3 = ((O0) n.t(c0131l0.f1923i, c0131l0)).f1856c;
        N n2 = this.a;
        if (j3 == Long.MIN_VALUE) {
            c0131l0.g(j2);
            n2.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) n2.a.getValue()).booleanValue()) {
            n2.a.setValue(Boolean.TRUE);
        }
        this.f5265h.setValue(Boolean.FALSE);
        q qVar = this.f5266i;
        int size = qVar.size();
        boolean z3 = true;
        for (int i2 = 0; i2 < size; i2++) {
            h0 h0Var = (h0) qVar.get(i2);
            boolean zBooleanValue = ((Boolean) h0Var.f5246l.getValue()).booleanValue();
            C0135n0 c0135n0 = h0Var.f5246l;
            if (!zBooleanValue) {
                long jF = z2 ? h0Var.a().f() : j2;
                h0Var.f5249o.setValue(h0Var.a().d(jF));
                h0Var.p = h0Var.a().e(jF);
                if (h0Var.a().c(jF)) {
                    c0135n0.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c0135n0.getValue()).booleanValue()) {
                z3 = false;
            }
        }
        q qVar2 = this.f5267j;
        int size2 = qVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            k0 k0Var = (k0) qVar2.get(i3);
            if (!j.a(k0Var.f5261d.getValue(), k0Var.c())) {
                k0Var.h(j2, z2);
            }
            if (!j.a(k0Var.f5261d.getValue(), k0Var.c())) {
                z3 = false;
            }
        }
        if (z3) {
            i();
        }
    }

    public final void i() {
        this.f5264g.g(Long.MIN_VALUE);
        N n2 = this.a;
        if (n2 instanceof N) {
            n2.f5127b.setValue(this.f5261d.getValue());
        }
        if (this.f5259b == null) {
            this.f5263f.g(0L);
        }
        n2.a.setValue(Boolean.FALSE);
        q qVar = this.f5267j;
        int size = qVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((k0) qVar.get(i2)).i();
        }
    }

    public final void j() {
        q qVar = this.f5266i;
        int size = qVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((h0) qVar.get(i2)).f5247m.h(-2.0f);
        }
        q qVar2 = this.f5267j;
        int size2 = qVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((k0) qVar2.get(i3)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.f5264g.g(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        N n2 = this.a;
        n2.a.setValue(bool);
        boolean zG = g();
        C0135n0 c0135n0 = this.f5261d;
        if (!zG || !j.a(c(), obj) || !j.a(c0135n0.getValue(), obj2)) {
            if (!j.a(c(), obj) && (n2 instanceof N)) {
                n2.f5127b.setValue(obj);
            }
            c0135n0.setValue(obj2);
            this.f5268k.setValue(Boolean.TRUE);
            this.f5262e.setValue(new g0(obj, obj2));
        }
        q qVar = this.f5267j;
        int size = qVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            k0 k0Var = (k0) qVar.get(i2);
            j.c(k0Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (k0Var.g()) {
                k0Var.k(k0Var.c(), k0Var.f5261d.getValue());
            }
        }
        q qVar2 = this.f5266i;
        int size2 = qVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((h0) qVar2.get(i3)).d();
        }
    }

    public final void l(Serializable serializable) {
        C0135n0 c0135n0 = this.f5261d;
        if (j.a(c0135n0.getValue(), serializable)) {
            return;
        }
        this.f5262e.setValue(new g0(c0135n0.getValue(), serializable));
        if (!j.a(c(), c0135n0.getValue())) {
            this.a.f5127b.setValue(c0135n0.getValue());
        }
        c0135n0.setValue(serializable);
        C0131l0 c0131l0 = this.f5264g;
        if (((O0) n.t(c0131l0.f1923i, c0131l0)).f1856c == Long.MIN_VALUE) {
            this.f5265h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        q qVar = this.f5266i;
        int size = qVar.size();
        String str = "Transition animation values: ";
        for (int i2 = 0; i2 < size; i2++) {
            str = str + ((h0) qVar.get(i2)) + ", ";
        }
        return str;
    }
}
