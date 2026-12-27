package p070z0;

import E1.e;
import M1.InterfaceC0190y;
import S0.h;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import p006c0.I;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f7875m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f7876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Rect f7877o;
    public final /* synthetic */ Consumer p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, d dVar) {
        super(2, dVar);
        this.f7875m = fVar;
        this.f7876n = scrollCaptureSession;
        this.f7877o = rect;
        this.p = consumer;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((b) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new b(this.f7875m, this.f7876n, this.f7877o, this.p, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7874l;
        if (i2 == 0) {
            h.R(obj);
            ScrollCaptureSession scrollCaptureSession = this.f7876n;
            Rect rect = this.f7877o;
            O0.i iVar = new O0.i(rect.left, rect.top, rect.right, rect.bottom);
            this.f7874l = 1;
            obj = f.a(this.f7875m, scrollCaptureSession, iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
        }
        this.p.accept(I.y((O0.i) obj));
        return m.a;
    }
}
