package p055u0;

import A.F;
import E1.a;
import E1.e;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p003b0.b;
import p003b0.c;
import p006c0.AbstractC0301c;
import p006c0.B;
import p006c0.C0300b;
import p006c0.C0305g;
import p006c0.G;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p006c0.K;
import p006c0.S;
import p052t0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class E0 implements e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0618u f7068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f7069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f7070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7071k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0305g f7075o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0 f7078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7079t;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0627y0 f7072l = new C0627y0();
    public final C0621v0 p = new C0621v0(C0590f0.f7249k);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F f7076q = new F(12);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7077r = S.f4429b;

    public E0(C0618u c0618u, e eVar, a aVar) {
        this.f7068h = c0618u;
        this.f7069i = eVar;
        this.f7070j = aVar;
        C0 c2 = new C0();
        c2.b();
        c2.a.setClipToBounds(false);
        this.f7078s = c2;
    }

    @Override // p052t0.e0
    public final void a(K k2) {
        a aVar;
        int i2 = k2.f4392h | this.f7079t;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            this.f7077r = k2.f4404u;
        }
        C0 c2 = this.f7078s;
        boolean clipToOutline = c2.a.getClipToOutline();
        C0627y0 c0627y0 = this.f7072l;
        boolean z2 = false;
        boolean z3 = clipToOutline && !(c0627y0.f7427g ^ true);
        if ((i2 & 1) != 0) {
            c2.a.setScaleX(k2.f4393i);
        }
        if ((i2 & 2) != 0) {
            c2.a.setScaleY(k2.f4394j);
        }
        if ((i2 & 4) != 0) {
            c2.a.setAlpha(k2.f4395k);
        }
        if ((i2 & 8) != 0) {
            c2.a.setTranslationX(k2.f4396l);
        }
        if ((i2 & 16) != 0) {
            c2.a.setTranslationY(k2.f4397m);
        }
        if ((i2 & 32) != 0) {
            c2.a.setElevation(k2.f4398n);
        }
        if ((i2 & 64) != 0) {
            c2.a.setAmbientShadowColor(I.B(k2.f4399o));
        }
        if ((i2 & 128) != 0) {
            c2.a.setSpotShadowColor(I.B(k2.p));
        }
        if ((i2 & 1024) != 0) {
            c2.a.setRotationZ(k2.f4402s);
        }
        if ((i2 & 256) != 0) {
            c2.a.setRotationX(k2.f4400q);
        }
        if ((i2 & 512) != 0) {
            c2.a.setRotationY(k2.f4401r);
        }
        if ((i2 & 2048) != 0) {
            c2.a.setCameraDistance(k2.f4403t);
        }
        if (i3 != 0) {
            c2.a.setPivotX(S.b(this.f7077r) * c2.a.getWidth());
            c2.a.setPivotY(S.c(this.f7077r) * c2.a.getHeight());
        }
        boolean z4 = k2.f4406w;
        H0.a aVar2 = I.a;
        boolean z5 = z4 && k2.f4405v != aVar2;
        if ((i2 & 24576) != 0) {
            c2.a.setClipToOutline(z5);
            c2.a.setClipToBounds(k2.f4406w && k2.f4405v == aVar2);
        }
        if ((131072 & i2) != 0) {
            if (Build.VERSION.SDK_INT >= 31) {
                D0.a.a(c2.a, null);
            } else {
                c2.getClass();
            }
        }
        if ((32768 & i2) != 0) {
            int i4 = k2.f4407x;
            boolean zO = I.o(i4, 1);
            RenderNode renderNode = c2.a;
            if (zO) {
                renderNode.setUseCompositingLayer(true, null);
                renderNode.setHasOverlappingRendering(true);
            } else if (I.o(i4, 2)) {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(false);
            } else {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(true);
            }
        }
        boolean zC = this.f7072l.c(k2.f4391B, k2.f4395k, z5, k2.f4398n, k2.f4408y);
        if (c0627y0.f7426f) {
            c2.a.setOutline(c0627y0.b());
        }
        if (z5 && !(!c0627y0.f7427g)) {
            z2 = true;
        }
        C0618u c0618u = this.f7068h;
        if (z3 == z2 && (!z2 || !zC)) {
            j1.a.a(c0618u);
        } else if (!this.f7071k && !this.f7073m) {
            c0618u.invalidate();
            m(true);
        }
        if (!this.f7074n && c2.a.getElevation() > 0.0f && (aVar = this.f7070j) != null) {
            aVar.b();
        }
        if ((i2 & 7963) != 0) {
            this.p.c();
        }
        this.f7079t = k2.f4392h;
    }

    @Override // p052t0.e0
    public final void b(b bVar, boolean z2) {
        C0 c2 = this.f7078s;
        C0621v0 c0621v0 = this.p;
        if (!z2) {
            B.c(c0621v0.b(c2), bVar);
            return;
        }
        float[] fArrA = c0621v0.a(c2);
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
        float[] fArrA = this.p.a(this.f7078s);
        if (fArrA != null) {
            B.g(fArr, fArrA);
        }
    }

    @Override // p052t0.e0
    public final void d(float[] fArr) {
        B.g(fArr, this.p.b(this.f7078s));
    }

    @Override // p052t0.e0
    public final void e(e eVar, a aVar) {
        m(false);
        this.f7073m = false;
        this.f7074n = false;
        int i2 = S.f4430c;
        this.f7077r = S.f4429b;
        this.f7069i = eVar;
        this.f7070j = aVar;
    }

    @Override // p052t0.e0
    public final boolean f(long j2) {
        p006c0.F f2;
        float fD = c.d(j2);
        float fE = c.e(j2);
        C0 c2 = this.f7078s;
        if (c2.a.getClipToBounds()) {
            return 0.0f <= fD && fD < ((float) c2.a.getWidth()) && 0.0f <= fE && fE < ((float) c2.a.getHeight());
        }
        if (!c2.a.getClipToOutline()) {
            return true;
        }
        C0627y0 c0627y0 = this.f7072l;
        if (c0627y0.f7433m && (f2 = c0627y0.f7423c) != null) {
            return M.s(f2, c.d(j2), c.e(j2), null, null);
        }
        return true;
    }

    @Override // p052t0.e0
    public final void g() {
        C0 c2 = this.f7078s;
        if (c2.a.hasDisplayList()) {
            c2.a.discardDisplayList();
        }
        this.f7069i = null;
        this.f7070j = null;
        this.f7073m = true;
        m(false);
        C0618u c0618u = this.f7068h;
        c0618u.f7352G = true;
        c0618u.D(this);
    }

    @Override // p052t0.e0
    public final long h(long j2, boolean z2) {
        C0 c2 = this.f7078s;
        C0621v0 c0621v0 = this.p;
        if (!z2) {
            return B.b(j2, c0621v0.b(c2));
        }
        float[] fArrA = c0621v0.a(c2);
        if (fArrA != null) {
            return B.b(j2, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // p052t0.e0
    public final void i(long j2) {
        C0 c2 = this.f7078s;
        int left = c2.a.getLeft();
        int top = c2.a.getTop();
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        if (left == i2 && top == i3) {
            return;
        }
        if (left != i2) {
            c2.a.offsetLeftAndRight(i2 - left);
        }
        if (top != i3) {
            c2.a.offsetTopAndBottom(i3 - top);
        }
        j1.a.a(this.f7068h);
        this.p.c();
    }

    @Override // p052t0.e0
    public final void invalidate() {
        if (this.f7071k || this.f7073m) {
            return;
        }
        this.f7068h.invalidate();
        m(true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // p052t0.e0
    public final void j() {
        G g2;
        boolean z2 = this.f7071k;
        C0 c2 = this.f7078s;
        if (z2 || !c2.a.hasDisplayList()) {
            if (c2.a.getClipToOutline()) {
                C0627y0 c0627y0 = this.f7072l;
                if (!c0627y0.f7427g) {
                    g2 = null;
                } else {
                    c0627y0.d();
                    g2 = c0627y0.f7425e;
                }
            } else {
                g2 = null;
            }
            e eVar = this.f7069i;
            if (eVar != null) {
                RenderNode renderNode = c2.a;
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                F f2 = this.f7076q;
                C0300b c0300b = (C0300b) f2.f23i;
                Canvas canvas = c0300b.a;
                c0300b.a = recordingCanvasBeginRecording;
                if (g2 != null) {
                    c0300b.k();
                    c0300b.g(g2, 1);
                }
                eVar.i(c0300b, null);
                if (g2 != null) {
                    c0300b.c();
                }
                ((C0300b) f2.f23i).a = canvas;
                renderNode.endRecording();
            }
            m(false);
        }
    }

    @Override // p052t0.e0
    public final void k(InterfaceC0315q interfaceC0315q, p013f0.b bVar) {
        Canvas canvasA = AbstractC0301c.a(interfaceC0315q);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        C0 c2 = this.f7078s;
        if (zIsHardwareAccelerated) {
            j();
            boolean z2 = c2.a.getElevation() > 0.0f;
            this.f7074n = z2;
            if (z2) {
                interfaceC0315q.i();
            }
            canvasA.drawRenderNode(c2.a);
            if (this.f7074n) {
                interfaceC0315q.o();
                return;
            }
            return;
        }
        float left = c2.a.getLeft();
        float top = c2.a.getTop();
        float right = c2.a.getRight();
        float bottom = c2.a.getBottom();
        if (c2.a.getAlpha() < 1.0f) {
            C0305g c0305gG = this.f7075o;
            if (c0305gG == null) {
                c0305gG = I.g();
                this.f7075o = c0305gG;
            }
            c0305gG.c(c2.a.getAlpha());
            canvasA.saveLayer(left, top, right, bottom, c0305gG.a);
        } else {
            interfaceC0315q.k();
        }
        interfaceC0315q.q(left, top);
        interfaceC0315q.h(this.p.b(c2));
        if (c2.a.getClipToOutline() || c2.a.getClipToBounds()) {
            this.f7072l.a(interfaceC0315q);
        }
        e eVar = this.f7069i;
        if (eVar != null) {
            eVar.i(interfaceC0315q, null);
        }
        interfaceC0315q.c();
        m(false);
    }

    @Override // p052t0.e0
    public final void l(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        float fB = S.b(this.f7077r) * i2;
        C0 c2 = this.f7078s;
        c2.a.setPivotX(fB);
        c2.a.setPivotY(S.c(this.f7077r) * i3);
        if (c2.a.setPosition(c2.a.getLeft(), c2.a.getTop(), c2.a.getLeft() + i2, c2.a.getTop() + i3)) {
            c2.a.setOutline(this.f7072l.b());
            if (!this.f7071k && !this.f7073m) {
                this.f7068h.invalidate();
                m(true);
            }
            this.p.c();
        }
    }

    public final void m(boolean z2) {
        if (z2 != this.f7071k) {
            this.f7071k = z2;
            this.f7068h.v(this, z2);
        }
    }
}
