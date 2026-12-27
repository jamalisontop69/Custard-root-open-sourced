package R0;

import C.T;
import M1.C0183q;
import M1.c0;
import android.view.View;
import android.view.ViewTreeObserver;
import p000a0.t;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.f0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final class p extends V.n implements p000a0.n, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f2677u;

    @Override // V.n
    public final void A0() {
        l.c(this).addOnAttachStateChangeListener(this);
    }

    @Override // V.n
    public final void B0() {
        l.c(this).removeOnAttachStateChangeListener(this);
        this.f2677u = null;
    }

    public final t I0() {
        V.n nVar = this.f3044h;
        if (!nVar.f3055t) {
            S1.b.Y("visitLocalDescendants called on an unattached node");
            throw null;
        }
        if ((nVar.f3047k & 1024) != 0) {
            boolean z2 = false;
            for (V.n nVar2 = nVar.f3049m; nVar2 != null; nVar2 = nVar2.f3049m) {
                if ((nVar2.f3046j & 1024) != 0) {
                    V.n nVarF = nVar2;
                    L.d dVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof t) {
                            t tVar = (t) nVarF;
                            if (z2) {
                                return tVar;
                            }
                            z2 = true;
                        } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                            int i2 = 0;
                            for (V.n nVar3 = ((AbstractC0541m) nVarF).f6854v; nVar3 != null; nVar3 = nVar3.f3049m) {
                                if ((nVar3.f3046j & 1024) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        nVarF = nVar3;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new L.d(new V.n[16]);
                                        }
                                        if (nVarF != null) {
                                            dVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        dVar.b(nVar3);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        nVarF = AbstractC0534f.f(dVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper".toString());
    }

    @Override // p000a0.n
    public final void k0(p000a0.k kVar) {
        kVar.b(false);
        kVar.c(new c0(1, this, p.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 1));
        kVar.d(new c0(1, this, p.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 2));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (AbstractC0534f.t(this).p == null) {
            return;
        }
        View viewC = l.c(this);
        p000a0.h focusOwner = ((C0618u) AbstractC0534f.u(this)).getFocusOwner();
        f0 f0VarU = AbstractC0534f.u(this);
        boolean z2 = (view == null || view.equals(f0VarU) || !l.a(viewC, view)) ? false : true;
        boolean z3 = (view2 == null || view2.equals(f0VarU) || !l.a(viewC, view2)) ? false : true;
        if (z2 && z3) {
            this.f2677u = view2;
            return;
        }
        if (!z3) {
            if (!z2) {
                this.f2677u = null;
                return;
            }
            this.f2677u = null;
            if (I0().J0().a()) {
                ((androidx.compose.ui.focus.b) focusOwner).a(8, false, false);
                return;
            }
            return;
        }
        this.f2677u = view2;
        t tVarI0 = I0();
        int iOrdinal = tVarI0.J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return;
        }
        if (iOrdinal != 3) {
            throw new C0183q();
        }
        T t2 = ((androidx.compose.ui.focus.b) focusOwner).f4174h;
        try {
            if (t2.f310b) {
                T.a(t2);
            }
            t2.f310b = true;
            p000a0.d.x(tVarI0);
        } finally {
            T.b(t2);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }
}
