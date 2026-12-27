package A;

import M1.EnumC0191z;
import M1.p0;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import p052t0.AbstractC0534f;
import p053t1.C0554a;
import p055u0.AbstractC0596i0;
import p055u0.C0600k0;
import p055u0.I0;

/* JADX INFO: renamed from: A.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0007h implements I0.u {
    public B a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f72b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f73c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P1.w f74d;

    @Override // I0.u
    public final void a(I0.z zVar, I0.m mVar, R0.f fVar, E1.c cVar) {
        j(new C0000a(zVar, this, mVar, fVar, cVar, 0));
    }

    @Override // I0.u
    public final void b() {
        p0 p0Var = this.f72b;
        if (p0Var != null) {
            p0Var.a(null);
        }
        this.f72b = null;
        P1.r rVarI = i();
        if (rVarI != null) {
            ((P1.w) rVarI).c();
        }
    }

    @Override // I0.u
    public final void c(I0.z zVar, I0.z zVar2) {
        G g2 = this.f73c;
        if (g2 != null) {
            boolean z2 = (C0.J.a(g2.f30h.f1717b, zVar2.f1717b) && F1.j.a(g2.f30h.f1718c, zVar2.f1718c)) ? false : true;
            g2.f30h = zVar2;
            int size = g2.f32j.size();
            for (int i2 = 0; i2 < size; i2++) {
                J j2 = (J) ((WeakReference) g2.f32j.get(i2)).get();
                if (j2 != null) {
                    j2.f43g = zVar2;
                }
            }
            C c2 = g2.f35m;
            synchronized (c2.f8c) {
                c2.f15j = null;
                c2.f17l = null;
                c2.f16k = null;
                c2.f18m = null;
                c2.f19n = null;
            }
            if (F1.j.a(zVar, zVar2)) {
                if (z2) {
                    z zVar3 = g2.f24b;
                    int iE = C0.J.e(zVar2.f1717b);
                    int iD = C0.J.d(zVar2.f1717b);
                    C0.J j3 = g2.f30h.f1718c;
                    int iE2 = j3 != null ? C0.J.e(j3.a) : -1;
                    C0.J j4 = g2.f30h.f1718c;
                    zVar3.r().updateSelection((View) zVar3.f88i, iE, iD, iE2, j4 != null ? C0.J.d(j4.a) : -1);
                    return;
                }
                return;
            }
            if (zVar != null && (!F1.j.a(zVar.a.a, zVar2.a.a) || (C0.J.a(zVar.f1717b, zVar2.f1717b) && !F1.j.a(zVar.f1718c, zVar2.f1718c)))) {
                z zVar4 = g2.f24b;
                zVar4.r().restartInput((View) zVar4.f88i);
                return;
            }
            int size2 = g2.f32j.size();
            for (int i3 = 0; i3 < size2; i3++) {
                J j5 = (J) ((WeakReference) g2.f32j.get(i3)).get();
                if (j5 != null) {
                    I0.z zVar5 = g2.f30h;
                    z zVar6 = g2.f24b;
                    if (j5.f47k) {
                        j5.f43g = zVar5;
                        if (j5.f45i) {
                            zVar6.r().updateExtractedText((View) zVar6.f88i, j5.f44h, p031l0.c.i(zVar5));
                        }
                        C0.J j6 = zVar5.f1718c;
                        int iE3 = j6 != null ? C0.J.e(j6.a) : -1;
                        C0.J j7 = zVar5.f1718c;
                        int iD2 = j7 != null ? C0.J.d(j7.a) : -1;
                        long j8 = zVar5.f1717b;
                        zVar6.r().updateSelection((View) zVar6.f88i, C0.J.e(j8), C0.J.d(j8), iE3, iD2);
                    }
                }
            }
        }
    }

    @Override // I0.u
    public final void d(p003b0.d dVar) {
        Rect rect;
        G g2 = this.f73c;
        if (g2 != null) {
            g2.f34l = new Rect(H1.a.O(dVar.a), H1.a.O(dVar.f4366b), H1.a.O(dVar.f4367c), H1.a.O(dVar.f4368d));
            if (!g2.f32j.isEmpty() || (rect = g2.f34l) == null) {
                return;
            }
            g2.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // I0.u
    public final void e() {
        I0 i2;
        B b2 = this.a;
        if (b2 == null || (i2 = (I0) AbstractC0534f.i(b2, AbstractC0596i0.f7272n)) == null) {
            return;
        }
        ((C0600k0) i2).b();
    }

    @Override // I0.u
    public final void f(I0.z zVar, I0.t tVar, C0.H h2, C0554a c0554a, p003b0.d dVar, p003b0.d dVar2) {
        G g2 = this.f73c;
        if (g2 != null) {
            C c2 = g2.f35m;
            synchronized (c2.f8c) {
                try {
                    c2.f15j = zVar;
                    c2.f17l = tVar;
                    c2.f16k = h2;
                    c2.f18m = dVar;
                    c2.f19n = dVar2;
                    if (c2.f10e || c2.f9d) {
                        c2.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // I0.u
    public final void g() {
        j(null);
    }

    @Override // I0.u
    public final void h() {
        I0 i2;
        B b2 = this.a;
        if (b2 == null || (i2 = (I0) AbstractC0534f.i(b2, AbstractC0596i0.f7272n)) == null) {
            return;
        }
        ((C0600k0) i2).a();
    }

    public final P1.r i() {
        P1.w wVar = this.f74d;
        if (wVar != null) {
            return wVar;
        }
        if (!p069z.d.a) {
            return null;
        }
        P1.w wVarA = P1.x.a(1, 0, O1.a.f2395j, 2);
        this.f74d = wVarA;
        return wVarA;
    }

    public final void j(C0000a c0000a) {
        B b2 = this.a;
        if (b2 == null) {
            return;
        }
        this.f72b = b2.f3055t ? M1.A.p(b2.w0(), null, EnumC0191z.f2288k, new A(b2, new C0006g(c0000a, this, b2, null), null), 1) : null;
    }

    public final void k(B b2) {
        if (this.a == b2) {
            this.a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + b2 + " but was " + this.a).toString());
    }
}
