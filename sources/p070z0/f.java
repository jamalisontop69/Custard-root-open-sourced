package p070z0;

import A.u;
import A0.m;
import D0.j;
import J.C0114d;
import M1.A;
import M1.l0;
import M1.p0;
import O0.i;
import R1.d;
import S0.h;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import p006c0.AbstractC0301c;
import p006c0.C0300b;
import p006c0.I;
import p052t0.Z;
import p053t1.C0554a;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ScrollCaptureCallback {
    public final m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f7893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f7894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f7895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D0.m f7896e;

    public f(m mVar, i iVar, d dVar, j jVar) {
        this.a = mVar;
        this.f7893b = iVar;
        this.f7894c = jVar;
        this.f7895d = new d(dVar.f2690h.j(g.f7897h));
        this.f7896e = new D0.m(iVar.f2387d - iVar.f2385b, new e(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(f fVar, ScrollCaptureSession scrollCaptureSession, i iVar, p062w1.d dVar) {
        c cVar;
        int i2;
        int i3;
        f fVar2;
        ScrollCaptureSession scrollCaptureSessionC;
        int i4;
        int i5;
        int iT;
        int iT2;
        int i6;
        Z zC;
        Canvas canvasLockHardwareCanvas;
        fVar.getClass();
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i7 = cVar.f7884r;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                cVar.f7884r = i7 - Integer.MIN_VALUE;
            } else {
                cVar = new c(fVar, dVar);
            }
        } else {
            cVar = new c(fVar, dVar);
        }
        Object obj = cVar.p;
        a aVar = a.f7495h;
        int i8 = cVar.f7884r;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = cVar.f7882o;
                int i10 = cVar.f7881n;
                iVar = cVar.f7880m;
                ScrollCaptureSession scrollCaptureSessionC2 = j.c(cVar.f7879l);
                f fVar3 = cVar.f7878k;
                h.R(obj);
                i3 = i9;
                i2 = i10;
                scrollCaptureSession = scrollCaptureSessionC2;
                fVar = fVar3;
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = cVar.f7882o;
                i4 = cVar.f7881n;
                iVar = cVar.f7880m;
                scrollCaptureSessionC = j.c(cVar.f7879l);
                fVar2 = cVar.f7878k;
                h.R(obj);
            }
            D0.m mVar = fVar2.f7896e;
            iT = K1.j.t(i4 - H1.a.O(mVar.f635b), 0, mVar.a);
            D0.m mVar2 = fVar2.f7896e;
            iT2 = K1.j.t(i5 - H1.a.O(mVar2.f635b), 0, mVar2.a);
            i6 = iVar.a;
            if (iT == iT2) {
                return i.f2384e;
            }
            zC = fVar2.a.c();
            if (zC != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
            }
            canvasLockHardwareCanvas = scrollCaptureSessionC.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = AbstractC0301c.a;
                C0300b c0300b = new C0300b();
                c0300b.a = canvasLockHardwareCanvas;
                c0300b.q(-i6, -iT);
                zC.I0(c0300b, null);
                int iO = H1.a.O(fVar2.f7896e.f635b);
                return new i(i6, iT + iO, iVar.f2386c, iT2 + iO);
            } finally {
                scrollCaptureSessionC.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        h.R(obj);
        i2 = iVar.f2385b;
        D0.m mVar3 = fVar.f7896e;
        cVar.f7878k = fVar;
        cVar.f7879l = scrollCaptureSession;
        cVar.f7880m = iVar;
        cVar.f7881n = i2;
        i3 = iVar.f2387d;
        cVar.f7882o = i3;
        cVar.f7884r = 1;
        if (i2 > i3) {
            mVar3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i2 + " ≤ max=" + i3).toString());
        }
        int i11 = i3 - i2;
        int i12 = mVar3.a;
        if (i11 > i12) {
            throw new IllegalArgumentException(B.j.g("Expected range (", i11, ") to be ≤ viewportSize=", i12).toString());
        }
        float f2 = i2;
        float f3 = mVar3.f635b;
        Object obj2 = p050s1.m.a;
        if (f2 < f3 || i3 > i12 + f3) {
            Object objB = mVar3.b((f2 < f3 ? i2 : i3 - i12) - f3, cVar);
            if (objB != aVar) {
                objB = obj2;
            }
            if (objB == aVar) {
                obj2 = objB;
            }
        }
        if (obj2 == aVar) {
            return aVar;
        }
        d dVar2 = d.f7885j;
        cVar.f7878k = fVar;
        cVar.f7879l = scrollCaptureSession;
        cVar.f7880m = iVar;
        cVar.f7881n = i2;
        cVar.f7882o = i3;
        cVar.f7884r = 2;
        p062w1.i iVar2 = cVar.f7855i;
        F1.j.b(iVar2);
        if (C0114d.G(iVar2).A(dVar2, cVar) == aVar) {
            return aVar;
        }
        fVar2 = fVar;
        scrollCaptureSessionC = scrollCaptureSession;
        i4 = i2;
        i5 = i3;
        D0.m mVar4 = fVar2.f7896e;
        iT = K1.j.t(i4 - H1.a.O(mVar4.f635b), 0, mVar4.a);
        D0.m mVar5 = fVar2.f7896e;
        iT2 = K1.j.t(i5 - H1.a.O(mVar5.f635b), 0, mVar5.a);
        i6 = iVar.a;
        if (iT == iT2) {
            return i.f2384e;
        }
        zC = fVar2.a.c();
        if (zC != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
        }
        canvasLockHardwareCanvas = scrollCaptureSessionC.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = AbstractC0301c.a;
        C0300b c0300b2 = new C0300b();
        c0300b2.a = canvasLockHardwareCanvas;
        c0300b2.q(-i6, -iT);
        zC.I0(c0300b2, null);
        int iO2 = H1.a.O(fVar2.f7896e.f635b);
        return new i(i6, iT + iO2, iVar.f2386c, iT2 + iO2);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        A.p(this.f7895d, l0.f2263i, null, new a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        p0 p0VarP = A.p(this.f7895d, null, null, new b(this, scrollCaptureSession, rect, consumer, null), 3);
        p0VarP.s(new C0554a(cancellationSignal, 12));
        cancellationSignal.setOnCancelListener(new u(p0VarP, 1));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(I.y(this.f7893b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f7896e.f635b = 0.0f;
        j jVar = this.f7894c;
        jVar.a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
