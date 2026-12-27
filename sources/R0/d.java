package R0;

import C.d0;
import android.view.MotionEvent;
import p052t0.f0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class d extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f2617j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(s sVar, int i2) {
        super(1);
        this.f2616i = i2;
        this.f2617j = sVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.f2616i) {
            case 0:
                f0 f0Var = (f0) obj;
                C0618u c0618u = f0Var instanceof C0618u ? (C0618u) f0Var : null;
                k kVar = this.f2617j;
                if (c0618u != null) {
                    d0 d0Var = new d0(c0618u, 11, (s) kVar);
                    L.d dVar = c0618u.f7407x0;
                    if (!dVar.h(d0Var)) {
                        dVar.b(d0Var);
                    }
                }
                kVar.removeAllViewsInLayout();
                return p050s1.m.a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                k kVar2 = this.f2617j;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = kVar2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = kVar2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
