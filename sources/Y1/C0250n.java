package Y1;

import J.InterfaceC0119f0;
import android.content.Context;
import android.view.View;
import p007c1.AbstractC0329l;

/* JADX INFO: renamed from: Y1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0250n implements J.K {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3733c;

    public /* synthetic */ C0250n(Object obj, int i2, Object obj2) {
        this.a = i2;
        this.f3732b = obj;
        this.f3733c = obj2;
    }

    @Override // J.K
    public final void a() {
        p030l.h0 h0Var;
        Object obj = this.f3733c;
        Object obj2 = this.f3732b;
        switch (this.a) {
            case 0:
                W1.g gVar = (W1.g) obj2;
                gVar.getClass();
                E1.c cVar = (E1.c) obj;
                F1.j.e(cVar, "l");
                gVar.f3213c.remove(cVar);
                gVar.getClass();
                break;
            case 1:
                ((p030l.K) obj2).a.m((p030l.H) obj);
                break;
            case 2:
                ((p030l.k0) obj2).f5267j.remove((p030l.k0) obj);
                break;
            case 3:
                p030l.k0 k0Var = (p030l.k0) obj2;
                k0Var.getClass();
                p030l.d0 d0Var = (p030l.d0) ((p030l.e0) obj).f5229b.getValue();
                if (d0Var != null && (h0Var = d0Var.f5218h) != null) {
                    k0Var.f5266i.remove(h0Var);
                    break;
                }
                break;
            case 4:
                ((p030l.k0) obj2).f5266i.remove((p030l.h0) obj);
                break;
            case 5:
                p045r.W w2 = (p045r.W) obj2;
                int i2 = w2.f6186s - 1;
                w2.f6186s = i2;
                if (i2 == 0) {
                    int i3 = p007c1.r.a;
                    View view = (View) obj;
                    AbstractC0329l.u(view, null);
                    p007c1.r.b(view, null);
                    view.removeOnAttachStateChangeListener(w2.f6187t);
                }
                break;
            case 6:
                ((p054u.T) obj2).f6969c.add(obj);
                break;
            case 7:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((p055u0.O) obj);
                break;
            case 8:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((p055u0.P) obj);
                break;
            default:
                InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) obj2;
                p044q.l lVar = (p044q.l) interfaceC0119f0.getValue();
                if (lVar != null) {
                    p044q.k kVar = new p044q.k(lVar);
                    p044q.j jVar = (p044q.j) obj;
                    if (jVar != null) {
                        jVar.b(kVar);
                    }
                    interfaceC0119f0.setValue(null);
                }
                break;
        }
    }
}
