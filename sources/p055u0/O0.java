package p055u0;

import A.F;
import E1.a;
import E1.e;
import F1.j;
import S0.w;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p003b0.b;
import p003b0.c;
import p006c0.B;
import p006c0.C0300b;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p006c0.S;
import p052t0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends View implements e0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static boolean f7155A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final w f7156w = new w(2);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Method f7157x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Field f7158y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f7159z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0618u f7160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0608o0 f7161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f7162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f7163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0627y0 f7164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7165m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f7166n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7167o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f7168q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0621v0 f7169r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7170s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7171t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f7172u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7173v;

    public O0(C0618u c0618u, C0608o0 c0608o0, e eVar, a aVar) {
        super(c0618u.getContext());
        this.f7160h = c0618u;
        this.f7161i = c0608o0;
        this.f7162j = eVar;
        this.f7163k = aVar;
        this.f7164l = new C0627y0();
        this.f7168q = new F(12);
        this.f7169r = new C0621v0(C0590f0.f7250l);
        int i2 = S.f4430c;
        this.f7170s = S.f4429b;
        this.f7171t = true;
        setWillNotDraw(false);
        c0608o0.addView(this);
        this.f7172u = View.generateViewId();
    }

    private final G getManualClipPath() {
        if (getClipToOutline()) {
            C0627y0 c0627y0 = this.f7164l;
            if (!(!c0627y0.f7427g)) {
                c0627y0.d();
                return c0627y0.f7425e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z2) {
        if (z2 != this.f7167o) {
            this.f7167o = z2;
            this.f7160h.v(this, z2);
        }
    }

    @Override // p052t0.e0
    public final void a(K k2) {
        a aVar;
        int i2 = k2.f4392h | this.f7173v;
        if ((i2 & 4096) != 0) {
            long j2 = k2.f4404u;
            this.f7170s = j2;
            setPivotX(S.b(j2) * getWidth());
            setPivotY(S.c(this.f7170s) * getHeight());
        }
        if ((i2 & 1) != 0) {
            setScaleX(k2.f4393i);
        }
        if ((i2 & 2) != 0) {
            setScaleY(k2.f4394j);
        }
        if ((i2 & 4) != 0) {
            setAlpha(k2.f4395k);
        }
        if ((i2 & 8) != 0) {
            setTranslationX(k2.f4396l);
        }
        if ((i2 & 16) != 0) {
            setTranslationY(k2.f4397m);
        }
        if ((i2 & 32) != 0) {
            setElevation(k2.f4398n);
        }
        if ((i2 & 1024) != 0) {
            setRotation(k2.f4402s);
        }
        if ((i2 & 256) != 0) {
            setRotationX(k2.f4400q);
        }
        if ((i2 & 512) != 0) {
            setRotationY(k2.f4401r);
        }
        if ((i2 & 2048) != 0) {
            setCameraDistancePx(k2.f4403t);
        }
        boolean z2 = true;
        boolean z3 = getManualClipPath() != null;
        boolean z4 = k2.f4406w;
        H0.a aVar2 = I.a;
        boolean z5 = z4 && k2.f4405v != aVar2;
        if ((i2 & 24576) != 0) {
            this.f7165m = z4 && k2.f4405v == aVar2;
            m();
            setClipToOutline(z5);
        }
        boolean zC = this.f7164l.c(k2.f4391B, k2.f4395k, z5, k2.f4398n, k2.f4408y);
        C0627y0 c0627y0 = this.f7164l;
        if (c0627y0.f7426f) {
            setOutlineProvider(c0627y0.b() != null ? f7156w : null);
        }
        boolean z6 = getManualClipPath() != null;
        if (z3 != z6 || (z6 && zC)) {
            invalidate();
        }
        if (!this.p && getElevation() > 0.0f && (aVar = this.f7163k) != null) {
            aVar.b();
        }
        if ((i2 & 7963) != 0) {
            this.f7169r.c();
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = i2 & 64;
        Q0 q0 = Q0.a;
        if (i4 != 0) {
            q0.a(this, I.B(k2.f4399o));
        }
        if ((i2 & 128) != 0) {
            q0.b(this, I.B(k2.p));
        }
        if (i3 >= 31 && (131072 & i2) != 0) {
            R0.a.a(this, null);
        }
        if ((i2 & 32768) != 0) {
            int i5 = k2.f4407x;
            if (I.o(i5, 1)) {
                setLayerType(2, null);
            } else if (I.o(i5, 2)) {
                setLayerType(0, null);
                z2 = false;
            } else {
                setLayerType(0, null);
            }
            this.f7171t = z2;
        }
        this.f7173v = k2.f4392h;
    }

    @Override // p052t0.e0
    public final void b(b bVar, boolean z2) {
        C0621v0 c0621v0 = this.f7169r;
        if (!z2) {
            B.c(c0621v0.b(this), bVar);
            return;
        }
        float[] fArrA = c0621v0.a(this);
        if (fArrA != null) {
            B.c(fArrA, bVar);
            return;
        }
        bVar.a = 0.0f;
        bVar.f4362b = 0.0f;
        bVar.f4363c = 0.0f;
        bVar.f4364d = 0.0f;
    }

    @Override // p052t0.e0
    public final void c(float[] fArr) {
        float[] fArrA = this.f7169r.a(this);
        if (fArrA != null) {
            B.g(fArr, fArrA);
        }
    }

    @Override // p052t0.e0
    public final void d(float[] fArr) {
        B.g(fArr, this.f7169r.b(this));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z2;
        F f2 = this.f7168q;
        C0300b c0300b = (C0300b) f2.f23i;
        Canvas canvas2 = c0300b.a;
        c0300b.a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z2 = false;
        } else {
            c0300b.k();
            this.f7164l.a(c0300b);
            z2 = true;
        }
        e eVar = this.f7162j;
        if (eVar != null) {
            eVar.i(c0300b, null);
        }
        if (z2) {
            c0300b.c();
        }
        ((C0300b) f2.f23i).a = canvas2;
        setInvalidated(false);
    }

    @Override // p052t0.e0
    public final void e(e eVar, a aVar) {
        this.f7161i.addView(this);
        this.f7165m = false;
        this.p = false;
        int i2 = S.f4430c;
        this.f7170s = S.f4429b;
        this.f7162j = eVar;
        this.f7163k = aVar;
    }

    @Override // p052t0.e0
    public final boolean f(long j2) {
        p006c0.F f2;
        float fD = c.d(j2);
        float fE = c.e(j2);
        if (this.f7165m) {
            return 0.0f <= fD && fD < ((float) getWidth()) && 0.0f <= fE && fE < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C0627y0 c0627y0 = this.f7164l;
        if (c0627y0.f7433m && (f2 = c0627y0.f7423c) != null) {
            return M.s(f2, c.d(j2), c.e(j2), null, null);
        }
        return true;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // p052t0.e0
    public final void g() {
        setInvalidated(false);
        C0618u c0618u = this.f7160h;
        c0618u.f7352G = true;
        this.f7162j = null;
        this.f7163k = null;
        c0618u.D(this);
        this.f7161i.removeViewInLayout(this);
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C0608o0 getContainer() {
        return this.f7161i;
    }

    public long getLayerId() {
        return this.f7172u;
    }

    public final C0618u getOwnerView() {
        return this.f7160h;
    }

    public long getOwnerViewId() {
        return N0.a(this.f7160h);
    }

    @Override // p052t0.e0
    public final long h(long j2, boolean z2) {
        C0621v0 c0621v0 = this.f7169r;
        if (!z2) {
            return B.b(j2, c0621v0.b(this));
        }
        float[] fArrA = c0621v0.a(this);
        if (fArrA != null) {
            return B.b(j2, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f7171t;
    }

    @Override // p052t0.e0
    public final void i(long j2) {
        int i2 = (int) (j2 >> 32);
        int left = getLeft();
        C0621v0 c0621v0 = this.f7169r;
        if (i2 != left) {
            offsetLeftAndRight(i2 - getLeft());
            c0621v0.c();
        }
        int i3 = (int) (j2 & 4294967295L);
        if (i3 != getTop()) {
            offsetTopAndBottom(i3 - getTop());
            c0621v0.c();
        }
    }

    @Override // android.view.View, p052t0.e0
    public final void invalidate() {
        if (this.f7167o) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f7160h.invalidate();
    }

    @Override // p052t0.e0
    public final void j() {
        if (!this.f7167o || f7155A) {
            return;
        }
        M.z(this);
        setInvalidated(false);
    }

    @Override // p052t0.e0
    public final void k(InterfaceC0315q interfaceC0315q, p013f0.b bVar) {
        boolean z2 = getElevation() > 0.0f;
        this.p = z2;
        if (z2) {
            interfaceC0315q.i();
        }
        this.f7161i.a(interfaceC0315q, this, getDrawingTime());
        if (this.p) {
            interfaceC0315q.o();
        }
    }

    @Override // p052t0.e0
    public final void l(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (i2 == getWidth() && i3 == getHeight()) {
            return;
        }
        setPivotX(S.b(this.f7170s) * i2);
        setPivotY(S.c(this.f7170s) * i3);
        setOutlineProvider(this.f7164l.b() != null ? f7156w : null);
        layout(getLeft(), getTop(), getLeft() + i2, getTop() + i3);
        m();
        this.f7169r.c();
    }

    public final void m() {
        Rect rect;
        if (this.f7165m) {
            Rect rect2 = this.f7166n;
            if (rect2 == null) {
                this.f7166n = new Rect(0, 0, getWidth(), getHeight());
            } else {
                j.b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f7166n;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    public final void setCameraDistancePx(float f2) {
        setCameraDistance(f2 * getResources().getDisplayMetrics().densityDpi);
    }
}
