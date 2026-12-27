package p013f0;

import A.F;
import K1.j;
import android.graphics.Matrix;
import android.graphics.RenderNode;
import android.os.Build;
import p006c0.C0316s;
import p010e0.b;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final F a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RenderNode f4612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Matrix f4614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4620k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4621l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4622m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4623n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4624o;
    public float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4627s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4628t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4631w;

    public c() {
        F f2 = new F(12);
        b bVar = new b();
        this.a = f2;
        this.f4611b = bVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f4612c = renderNode;
        this.f4613d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.f4616g = 1.0f;
        this.f4617h = 3;
        this.f4618i = 1.0f;
        this.f4619j = 1.0f;
        long j2 = C0316s.f4444b;
        this.f4623n = j2;
        this.f4624o = j2;
        this.f4627s = 8.0f;
        this.f4631w = 0;
    }

    public static void b(RenderNode renderNode, int i2) {
        if (S1.b.E(i2, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (S1.b.E(i2, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void a() {
        boolean z2 = this.f4628t;
        boolean z3 = false;
        boolean z4 = z2 && !this.f4615f;
        if (z2 && this.f4615f) {
            z3 = true;
        }
        boolean z5 = this.f4629u;
        RenderNode renderNode = this.f4612c;
        if (z4 != z5) {
            this.f4629u = z4;
            renderNode.setClipToBounds(z4);
        }
        if (z3 != this.f4630v) {
            this.f4630v = z3;
            renderNode.setClipToOutline(z3);
        }
    }

    public final void c() {
        this.f4612c.discardDisplayList();
    }

    public final boolean d() {
        return this.f4628t;
    }

    public final void e(float f2) {
        this.f4616g = f2;
        this.f4612c.setAlpha(f2);
    }

    public final void f(float f2) {
        this.f4627s = f2;
        this.f4612c.setCameraDistance(f2);
    }

    public final void g(boolean z2) {
        this.f4628t = z2;
        a();
    }

    public final void h(long j2) {
        boolean zI = S1.b.I(j2);
        RenderNode renderNode = this.f4612c;
        if (zI) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(p003b0.c.d(j2));
            renderNode.setPivotY(p003b0.c.e(j2));
        }
    }

    public final void i(int i2, int i3, long j2) {
        this.f4612c.setPosition(i2, i3, ((int) (j2 >> 32)) + i2, ((int) (4294967295L & j2)) + i3);
        this.f4613d = j.S(j2);
    }

    public final void j() {
        if (Build.VERSION.SDK_INT >= 31) {
            e.a.a(this.f4612c, null);
        }
    }

    public final void k(float f2) {
        this.p = f2;
        this.f4612c.setRotationX(f2);
    }

    public final void l(float f2) {
        this.f4625q = f2;
        this.f4612c.setRotationY(f2);
    }

    public final void m(float f2) {
        this.f4626r = f2;
        this.f4612c.setRotationZ(f2);
    }

    public final void n(float f2) {
        this.f4618i = f2;
        this.f4612c.setScaleX(f2);
    }

    public final void o(float f2) {
        this.f4619j = f2;
        this.f4612c.setScaleY(f2);
    }

    public final void p(float f2) {
        this.f4620k = f2;
        this.f4612c.setTranslationX(f2);
    }

    public final void q(float f2) {
        this.f4621l = f2;
        this.f4612c.setTranslationY(f2);
    }
}
