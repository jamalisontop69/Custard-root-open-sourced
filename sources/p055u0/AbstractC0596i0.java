package p055u0;

import C.C0012a;
import E1.e;
import J.B;
import J.C0114d;
import J.C0148u0;
import J.C0152w0;
import J.X0;
import J.Z;
import J.r;
import p052t0.f0;

/* JADX INFO: renamed from: u0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0596i0 {
    public static final X0 a = new X0(N.f7142q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X0 f7260b = new X0(N.f7143r);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final X0 f7261c = new X0(N.f7144s);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X0 f7262d = new X0(N.f7145t);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final X0 f7263e = new X0(N.f7150y);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final X0 f7264f = new X0(N.f7146u);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final X0 f7265g = new X0(N.f7147v);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final X0 f7266h = new X0(N.f7149x);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final X0 f7267i = new X0(N.f7148w);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final X0 f7268j = new X0(N.f7151z);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final X0 f7269k = new X0(N.f7127A);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final X0 f7270l = new X0(N.f7128B);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final X0 f7271m = new X0(N.f7130F);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final X0 f7272n = new X0(N.E);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final X0 f7273o = new X0(N.f7131G);
    public static final X0 p = new X0(N.f7132H);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final X0 f7274q = new X0(N.f7133I);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final X0 f7275r = new X0(N.f7134J);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final X0 f7276s = new X0(N.f7129C);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final B f7277t = new B(N.D, Z.f1892m);

    public static final void a(f0 f0Var, Z z2, e eVar, r rVar, int i2) {
        int i3;
        rVar.W(874662829);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? rVar.g(f0Var) : rVar.i(f0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? rVar.g(z2) : rVar.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.i(eVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.A()) {
            rVar.P();
        } else {
            C0618u c0618u = (C0618u) f0Var;
            C0148u0 c0148u0A = a.a(c0618u.getAccessibilityManager());
            C0148u0 c0148u0A2 = f7260b.a(c0618u.getAutofill());
            C0148u0 c0148u0A3 = f7261c.a(c0618u.getAutofillTree());
            C0148u0 c0148u0A4 = f7262d.a(c0618u.getClipboardManager());
            C0148u0 c0148u0A5 = f7264f.a(c0618u.getDensity());
            C0148u0 c0148u0A6 = f7265g.a(c0618u.getFocusOwner());
            C0148u0 c0148u0A7 = f7266h.a(c0618u.getFontLoader());
            c0148u0A7.f1995f = false;
            C0148u0 c0148u0A8 = f7267i.a(c0618u.getFontFamilyResolver());
            c0148u0A8.f1995f = false;
            C0114d.b(new C0148u0[]{c0148u0A, c0148u0A2, c0148u0A3, c0148u0A4, c0148u0A5, c0148u0A6, c0148u0A7, c0148u0A8, f7268j.a(c0618u.getHapticFeedBack()), f7269k.a(c0618u.getInputModeManager()), f7270l.a(c0618u.getLayoutDirection()), f7271m.a(c0618u.getTextInputService()), f7272n.a(c0618u.getSoftwareKeyboardController()), f7273o.a(c0618u.getTextToolbar()), p.a(z2), f7274q.a(c0618u.getViewConfiguration()), f7275r.a(c0618u.getWindowInfo()), f7276s.a(c0618u.getPointerIconService()), f7263e.a(c0618u.getGraphicsContext())}, eVar, rVar, ((i3 >> 3) & 112) | 8);
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0012a(f0Var, z2, eVar, i2, 8);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
