package I0;

import C0.J;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p053t1.C0554a;

/* JADX INFO: loaded from: classes.dex */
public final class C implements u {
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f1650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f1651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E1.c f1653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E1.c f1654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f1655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f1656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f1657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p050s1.d f1658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f1659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0104e f1660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L.d f1661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public F.t f1662n;

    public C(View view, p037n0.x xVar) {
        n nVar = new n();
        nVar.a = view;
        nVar.f1704b = S1.b.J(new A.y(nVar, 7));
        nVar.f1705c = new A.F(view);
        final Choreographer choreographer = Choreographer.getInstance();
        Executor executor = new Executor() { // from class: I0.D
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new E(runnable, 0));
            }
        };
        this.a = view;
        this.f1650b = nVar;
        this.f1651c = executor;
        this.f1653e = C0103d.f1671l;
        this.f1654f = C0103d.f1672m;
        this.f1655g = new z("", J.f523b, 4);
        this.f1656h = m.f1698g;
        this.f1657i = new ArrayList();
        this.f1658j = S1.b.J(new A.y(this, 8));
        this.f1660l = new C0104e(xVar, nVar);
        this.f1661m = new L.d(new B[16]);
    }

    @Override // I0.u
    public final void a(z zVar, m mVar, R0.f fVar, E1.c cVar) {
        this.f1652d = true;
        this.f1655g = zVar;
        this.f1656h = mVar;
        this.f1653e = fVar;
        this.f1654f = cVar;
        i(B.f1645h);
    }

    @Override // I0.u
    public final void b() {
        this.f1652d = false;
        this.f1653e = C0103d.f1673n;
        this.f1654f = C0103d.f1674o;
        this.f1659k = null;
        i(B.f1646i);
    }

    @Override // I0.u
    public final void c(z zVar, z zVar2) {
        boolean z2 = (J.a(this.f1655g.f1717b, zVar2.f1717b) && F1.j.a(this.f1655g.f1718c, zVar2.f1718c)) ? false : true;
        this.f1655g = zVar2;
        int size = this.f1657i.size();
        for (int i2 = 0; i2 < size; i2++) {
            v vVar = (v) ((WeakReference) this.f1657i.get(i2)).get();
            if (vVar != null) {
                vVar.f1709d = zVar2;
            }
        }
        C0104e c0104e = this.f1660l;
        synchronized (c0104e.f1677c) {
            c0104e.f1684j = null;
            c0104e.f1686l = null;
            c0104e.f1685k = null;
            c0104e.f1687m = C0103d.f1669j;
            c0104e.f1688n = null;
            c0104e.f1689o = null;
        }
        if (F1.j.a(zVar, zVar2)) {
            if (z2) {
                n nVar = this.f1650b;
                int iE = J.e(zVar2.f1717b);
                int iD = J.d(zVar2.f1717b);
                J j2 = this.f1655g.f1718c;
                int iE2 = j2 != null ? J.e(j2.a) : -1;
                J j3 = this.f1655g.f1718c;
                ((InputMethodManager) ((p050s1.d) nVar.f1704b).getValue()).updateSelection((View) nVar.a, iE, iD, iE2, j3 != null ? J.d(j3.a) : -1);
                return;
            }
            return;
        }
        if (zVar != null && (!F1.j.a(zVar.a.a, zVar2.a.a) || (J.a(zVar.f1717b, zVar2.f1717b) && !F1.j.a(zVar.f1718c, zVar2.f1718c)))) {
            n nVar2 = this.f1650b;
            ((InputMethodManager) ((p050s1.d) nVar2.f1704b).getValue()).restartInput((View) nVar2.a);
            return;
        }
        int size2 = this.f1657i.size();
        for (int i3 = 0; i3 < size2; i3++) {
            v vVar2 = (v) ((WeakReference) this.f1657i.get(i3)).get();
            if (vVar2 != null) {
                z zVar3 = this.f1655g;
                n nVar3 = this.f1650b;
                if (vVar2.f1713h) {
                    vVar2.f1709d = zVar3;
                    if (vVar2.f1711f) {
                        ((InputMethodManager) ((p050s1.d) nVar3.f1704b).getValue()).updateExtractedText((View) nVar3.a, vVar2.f1710e, p031l0.c.S(zVar3));
                    }
                    J j4 = zVar3.f1718c;
                    int iE3 = j4 != null ? J.e(j4.a) : -1;
                    J j5 = zVar3.f1718c;
                    int iD2 = j5 != null ? J.d(j5.a) : -1;
                    long j6 = zVar3.f1717b;
                    ((InputMethodManager) ((p050s1.d) nVar3.f1704b).getValue()).updateSelection((View) nVar3.a, J.e(j6), J.d(j6), iE3, iD2);
                }
            }
        }
    }

    @Override // I0.u
    public final void d(p003b0.d dVar) {
        Rect rect;
        this.f1659k = new Rect(H1.a.O(dVar.a), H1.a.O(dVar.f4366b), H1.a.O(dVar.f4367c), H1.a.O(dVar.f4368d));
        if (!this.f1657i.isEmpty() || (rect = this.f1659k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // I0.u
    public final void e() {
        i(B.f1647j);
    }

    @Override // I0.u
    public final void f(z zVar, t tVar, C0.H h2, C0554a c0554a, p003b0.d dVar, p003b0.d dVar2) {
        C0104e c0104e = this.f1660l;
        synchronized (c0104e.f1677c) {
            try {
                c0104e.f1684j = zVar;
                c0104e.f1686l = tVar;
                c0104e.f1685k = h2;
                c0104e.f1687m = c0554a;
                c0104e.f1688n = dVar;
                c0104e.f1689o = dVar2;
                if (c0104e.f1679e || c0104e.f1678d) {
                    c0104e.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // I0.u
    public final void g() {
        i(B.f1645h);
    }

    @Override // I0.u
    public final void h() {
        i(B.f1648k);
    }

    public final void i(B b2) {
        this.f1661m.b(b2);
        if (this.f1662n == null) {
            F.t tVar = new F.t(this, 1);
            this.f1651c.execute(tVar);
            this.f1662n = tVar;
        }
    }
}
