package p033m;

import H1.a;
import I0.n;
import O0.k;
import Z.e;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p003b0.c;
import p003b0.f;
import p006c0.AbstractC0301c;
import p006c0.C0300b;
import p006c0.InterfaceC0315q;
import p010e0.b;
import p052t0.F;
import p055u0.M;

/* JADX INFO: loaded from: classes.dex */
public final class C extends M implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5379f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0410m f5380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f5381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f5382i;

    public C(C0410m c0410m, D d2) {
        this.f5380g = c0410m;
        this.f5381h = d2;
    }

    public static boolean A(float f2, EdgeEffect edgeEffect, RecordingCanvas recordingCanvas) {
        if (f2 == 0.0f) {
            return edgeEffect.draw(recordingCanvas);
        }
        int iSave = recordingCanvas.save();
        recordingCanvas.rotate(f2);
        boolean zDraw = edgeEffect.draw(recordingCanvas);
        recordingCanvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean B(float f2, long j2, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f2);
        canvas.translate(c.d(j2), c.e(j2));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public RenderNode C() {
        RenderNode renderNode = (RenderNode) this.f5382i;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.f5382i = renderNode2;
        return renderNode2;
    }

    @Override // Z.e
    public final void f(F f2) {
        boolean zB;
        boolean zA;
        float f3;
        switch (this.f5379f) {
            case 0:
                long jC = f2.f6678h.c();
                C0410m c0410m = this.f5380g;
                c0410m.l(jC);
                b bVar = f2.f6678h;
                if (f.e(bVar.c())) {
                    f2.a();
                    return;
                }
                f2.a();
                c0410m.f5511j.getValue();
                Canvas canvasA = AbstractC0301c.a(bVar.f4586i.d());
                D d2 = this.f5381h;
                boolean zF = D.f(d2.f5387f);
                f0 f0Var = (f0) this.f5382i;
                if (zF) {
                    zB = B(270.0f, S1.b.v(-f.b(f2.f6678h.c()), f2.t0(f0Var.f5485b.a(f2.getLayoutDirection()))), d2.c(), canvasA);
                } else {
                    zB = false;
                }
                if (D.f(d2.f5385d)) {
                    zB = B(0.0f, S1.b.v(0.0f, f2.t0(f0Var.f5485b.f6153b)), d2.e(), canvasA) || zB;
                }
                if (D.f(d2.f5388g)) {
                    zB = B(90.0f, S1.b.v(0.0f, f2.t0(f0Var.f5485b.b(f2.getLayoutDirection())) + (-((float) a.O(f.d(f2.f6678h.c()))))), d2.d(), canvasA) || zB;
                }
                if (D.f(d2.f5386e)) {
                    EdgeEffect edgeEffectB = d2.b();
                    float fT0 = f2.t0(f0Var.f5485b.f6155d);
                    b bVar2 = f2.f6678h;
                    zB = B(180.0f, S1.b.v(-f.d(bVar2.c()), (-f.b(bVar2.c())) + fT0), edgeEffectB, canvasA) || zB;
                }
                if (zB) {
                    c0410m.g();
                    return;
                }
                return;
            default:
                long jC2 = f2.f6678h.c();
                C0410m c0410m2 = this.f5380g;
                c0410m2.l(jC2);
                b bVar3 = f2.f6678h;
                if (f.e(bVar3.c())) {
                    f2.a();
                    return;
                }
                c0410m2.f5511j.getValue();
                float fT1 = f2.t0(AbstractC0421y.a);
                Canvas canvasA2 = AbstractC0301c.a(bVar3.f4586i.d());
                D d3 = this.f5381h;
                boolean z2 = D.f(d3.f5385d) || D.g(d3.f5389h) || D.f(d3.f5386e) || D.g(d3.f5390i);
                boolean z3 = D.f(d3.f5387f) || D.g(d3.f5391j) || D.f(d3.f5388g) || D.g(d3.f5392k);
                if (z2 && z3) {
                    C().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                } else if (z2) {
                    C().setPosition(0, 0, (a.O(fT1) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                } else {
                    if (!z3) {
                        f2.a();
                        return;
                    }
                    C().setPosition(0, 0, canvasA2.getWidth(), (a.O(fT1) * 2) + canvasA2.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = C().beginRecording();
                if (D.g(d3.f5391j)) {
                    EdgeEffect edgeEffectA = d3.f5391j;
                    if (edgeEffectA == null) {
                        edgeEffectA = d3.a();
                        d3.f5391j = edgeEffectA;
                    }
                    A(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                boolean zF2 = D.f(d3.f5387f);
                C0411n c0411n = C0411n.a;
                if (zF2) {
                    EdgeEffect edgeEffectC = d3.c();
                    zA = A(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (D.g(d3.f5387f)) {
                        float fE = c.e(c0410m2.c());
                        EdgeEffect edgeEffectA2 = d3.f5391j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = d3.a();
                            d3.f5391j = edgeEffectA2;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float fB = i2 >= 31 ? c0411n.b(edgeEffectC) : 0.0f;
                        float f4 = 1 - fE;
                        if (i2 >= 31) {
                            c0411n.c(edgeEffectA2, fB, f4);
                        } else {
                            edgeEffectA2.onPull(fB, f4);
                        }
                    } else {
                        fT1 = fT1;
                    }
                } else {
                    fT1 = fT1;
                    zA = false;
                }
                if (D.g(d3.f5389h)) {
                    EdgeEffect edgeEffectA3 = d3.f5389h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = d3.a();
                        d3.f5389h = edgeEffectA3;
                    }
                    A(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (D.f(d3.f5385d)) {
                    EdgeEffect edgeEffectE = d3.e();
                    boolean z4 = A(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zA;
                    if (D.g(d3.f5385d)) {
                        float fD = c.d(c0410m2.c());
                        EdgeEffect edgeEffectA4 = d3.f5389h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = d3.a();
                            d3.f5389h = edgeEffectA4;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float fB2 = i3 >= 31 ? c0411n.b(edgeEffectE) : 0.0f;
                        if (i3 >= 31) {
                            c0411n.c(edgeEffectA4, fB2, fD);
                        } else {
                            edgeEffectA4.onPull(fB2, fD);
                        }
                    }
                    zA = z4;
                }
                if (D.g(d3.f5392k)) {
                    EdgeEffect edgeEffectA5 = d3.f5392k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = d3.a();
                        d3.f5392k = edgeEffectA5;
                    }
                    A(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (D.f(d3.f5388g)) {
                    EdgeEffect edgeEffectD = d3.d();
                    boolean z5 = A(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zA;
                    if (D.g(d3.f5388g)) {
                        float fE2 = c.e(c0410m2.c());
                        EdgeEffect edgeEffectA6 = d3.f5392k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = d3.a();
                            d3.f5392k = edgeEffectA6;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fB3 = i4 >= 31 ? c0411n.b(edgeEffectD) : 0.0f;
                        if (i4 >= 31) {
                            c0411n.c(edgeEffectA6, fB3, fE2);
                        } else {
                            edgeEffectA6.onPull(fB3, fE2);
                        }
                    }
                    zA = z5;
                }
                if (D.g(d3.f5390i)) {
                    EdgeEffect edgeEffectA7 = d3.f5390i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = d3.a();
                        d3.f5390i = edgeEffectA7;
                    }
                    f3 = 0.0f;
                    A(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                } else {
                    f3 = 0.0f;
                }
                if (D.f(d3.f5386e)) {
                    EdgeEffect edgeEffectB2 = d3.b();
                    boolean z6 = A(180.0f, edgeEffectB2, recordingCanvasBeginRecording) || zA;
                    if (D.g(d3.f5386e)) {
                        float fD2 = c.d(c0410m2.c());
                        EdgeEffect edgeEffectA8 = d3.f5390i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = d3.a();
                            d3.f5390i = edgeEffectA8;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float fB4 = i5 >= 31 ? c0411n.b(edgeEffectB2) : f3;
                        float f5 = 1 - fD2;
                        if (i5 >= 31) {
                            c0411n.c(edgeEffectA8, fB4, f5);
                        } else {
                            edgeEffectA8.onPull(fB4, f5);
                        }
                    }
                    zA = z6;
                }
                if (zA) {
                    c0410m2.g();
                }
                float f6 = z3 ? f3 : fT1;
                if (!z2) {
                    f3 = fT1;
                }
                k layoutDirection = f2.getLayoutDirection();
                C0300b c0300b = new C0300b();
                c0300b.a = recordingCanvasBeginRecording;
                long jC3 = bVar3.c();
                O0.b bVarF = f2.f6678h.f4586i.f();
                b bVar4 = f2.f6678h;
                k kVarG = bVar4.f4586i.g();
                InterfaceC0315q interfaceC0315qD = bVar4.f4586i.d();
                long jH = bVar4.f4586i.h();
                n nVar = bVar4.f4586i;
                p013f0.b bVar5 = (p013f0.b) nVar.f1704b;
                nVar.n(f2);
                nVar.o(layoutDirection);
                nVar.m(c0300b);
                nVar.p(jC3);
                nVar.f1704b = null;
                c0300b.k();
                try {
                    ((A.F) f2.f6678h.f4586i.a).E(f6, f3);
                    try {
                        f2.a();
                        float f7 = -f6;
                        float f8 = -f3;
                        ((A.F) f2.f6678h.f4586i.a).E(f7, f8);
                        c0300b.c();
                        n nVar2 = bVar4.f4586i;
                        nVar2.n(bVarF);
                        nVar2.o(kVarG);
                        nVar2.m(interfaceC0315qD);
                        nVar2.p(jH);
                        nVar2.f1704b = bVar5;
                        C().endRecording();
                        int iSave = canvasA2.save();
                        canvasA2.translate(f7, f8);
                        canvasA2.drawRenderNode(C());
                        canvasA2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((A.F) f2.f6678h.f4586i.a).E(-f6, -f3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c0300b.c();
                    n nVar3 = bVar4.f4586i;
                    nVar3.n(bVarF);
                    nVar3.o(kVarG);
                    nVar3.m(interfaceC0315qD);
                    nVar3.p(jH);
                    nVar3.f1704b = bVar5;
                    throw th2;
                }
        }
    }

    public C(C0410m c0410m, D d2, f0 f0Var) {
        this.f5380g = c0410m;
        this.f5381h = d2;
        this.f5382i = f0Var;
    }
}
