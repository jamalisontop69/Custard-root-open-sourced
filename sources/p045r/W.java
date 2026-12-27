package p045r;

import T.C0208b;
import T.n;
import X0.c;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;
import konata.app.R;
import p007c1.AbstractC0321d;
import p007c1.C0322e;
import p007c1.P;
import p021i.B;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final WeakHashMap f6169u = new WeakHashMap();
    public final C0478a a = C0479b.b("captionBar", 4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0478a f6170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0478a f6171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0478a f6172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0478a f6173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0478a f6174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0478a f6175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0478a f6176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0478a f6177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U f6178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U f6179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U f6180l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final U f6181m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final U f6182n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final U f6183o;
    public final U p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final U f6184q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f6185r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f6186s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final D f6187t;

    public W(View view) {
        C0478a c0478aB = C0479b.b("displayCutout", 128);
        this.f6170b = c0478aB;
        C0478a c0478aB2 = C0479b.b("ime", 8);
        this.f6171c = c0478aB2;
        C0478a c0478aB3 = C0479b.b("mandatorySystemGestures", 32);
        this.f6172d = c0478aB3;
        this.f6173e = C0479b.b("navigationBars", 2);
        this.f6174f = C0479b.b("statusBars", 1);
        C0478a c0478aB4 = C0479b.b("systemBars", 7);
        this.f6175g = c0478aB4;
        C0478a c0478aB5 = C0479b.b("systemGestures", 16);
        this.f6176h = c0478aB5;
        C0478a c0478aB6 = C0479b.b("tappableElement", 64);
        this.f6177i = c0478aB6;
        U u2 = new U(new F(0, 0, 0, 0), "waterfall");
        this.f6178j = u2;
        new S(new S(c0478aB4, c0478aB2), c0478aB);
        new S(new S(new S(c0478aB6, c0478aB3), c0478aB5), u2);
        this.f6179k = C0479b.d("captionBarIgnoringVisibility", 4);
        this.f6180l = C0479b.d("navigationBarsIgnoringVisibility", 2);
        this.f6181m = C0479b.d("statusBarsIgnoringVisibility", 1);
        this.f6182n = C0479b.d("systemBarsIgnoringVisibility", 7);
        this.f6183o = C0479b.d("tappableElementIgnoringVisibility", 64);
        this.p = C0479b.d("imeAnimationTarget", 8);
        this.f6184q = C0479b.d("imeAnimationSource", 8);
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f6185r = bool != null ? bool.booleanValue() : true;
        this.f6187t = new D(this);
    }

    public static void a(W w2, P p) {
        boolean z2 = false;
        w2.a.f(p, 0);
        w2.f6171c.f(p, 0);
        w2.f6170b.f(p, 0);
        w2.f6173e.f(p, 0);
        w2.f6174f.f(p, 0);
        w2.f6175g.f(p, 0);
        w2.f6176h.f(p, 0);
        w2.f6177i.f(p, 0);
        w2.f6172d.f(p, 0);
        w2.f6179k.f(AbstractC0480c.f(p.a.g(4)));
        w2.f6180l.f(AbstractC0480c.f(p.a.g(2)));
        w2.f6181m.f(AbstractC0480c.f(p.a.g(1)));
        w2.f6182n.f(AbstractC0480c.f(p.a.g(7)));
        w2.f6183o.f(AbstractC0480c.f(p.a.g(64)));
        C0322e c0322eE = p.a.e();
        if (c0322eE != null) {
            w2.f6178j.f(AbstractC0480c.f(Build.VERSION.SDK_INT >= 30 ? c.c(AbstractC0321d.b(c0322eE.a)) : c.f3277e));
        }
        synchronized (n.f2890b) {
            B b2 = ((C0208b) n.f2897i.get()).f2857h;
            if (b2 != null && b2.h()) {
                z2 = true;
            }
        }
        if (z2) {
            n.a();
        }
    }
}
