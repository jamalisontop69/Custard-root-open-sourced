package p055u0;

import E1.c;
import F1.j;
import F1.k;
import M1.InterfaceC0190y;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import p000a0.b;
import p000a0.h;
import p003b0.d;
import p006c0.I;
import p031l0.a;
import p050s1.m;

/* JADX INFO: renamed from: u0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0609p extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0618u f7303j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0609p(C0618u c0618u, int i2) {
        super(1);
        this.f7302i = i2;
        this.f7303j = c0618u;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        b bVar;
        switch (this.f7302i) {
            case 0:
                KeyEvent keyEvent = ((p031l0.b) obj).a;
                C0618u c0618u = this.f7303j;
                c0618u.getClass();
                long jZ = p031l0.c.z(keyEvent);
                if (a.a(jZ, a.f5357h)) {
                    bVar = new b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (a.a(jZ, a.f5355f)) {
                    bVar = new b(4);
                } else if (a.a(jZ, a.f5354e)) {
                    bVar = new b(3);
                } else {
                    if (a.a(jZ, a.f5352c) ? true : a.a(jZ, a.f5360k)) {
                        bVar = new b(5);
                    } else {
                        if (a.a(jZ, a.f5353d) ? true : a.a(jZ, a.f5361l)) {
                            bVar = new b(6);
                        } else {
                            if (a.a(jZ, a.f5356g) ? true : a.a(jZ, a.f5358i) ? true : a.a(jZ, a.f5362m)) {
                                bVar = new b(7);
                            } else {
                                bVar = a.a(jZ, a.f5351b) ? true : a.a(jZ, a.f5359j) ? new b(8) : null;
                            }
                        }
                    }
                }
                if (bVar == null || !S1.a.w(p031l0.c.G(keyEvent), 2)) {
                    return Boolean.FALSE;
                }
                d dVarX = c0618u.x();
                h focusOwner = c0618u.getFocusOwner();
                C0607o c0607o = new C0607o(bVar, 1);
                int i2 = bVar.a;
                Boolean boolC = ((androidx.compose.ui.focus.b) focusOwner).c(i2, dVarX, c0607o);
                if (boolC != null ? boolC.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!(b.a(i2, 1) ? true : b.a(i2, 2))) {
                    return Boolean.FALSE;
                }
                Integer numJ = p000a0.d.J(i2);
                if (numJ == null) {
                    throw new IllegalStateException("Invalid focus direction".toString());
                }
                int iIntValue = numJ.intValue();
                Rect rectZ = dVarX != null ? I.z(dVarX) : null;
                if (rectZ == null) {
                    throw new IllegalStateException("Invalid rect".toString());
                }
                View viewFindNextFocus = c0618u;
                while (true) {
                    if (viewFindNextFocus != null) {
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = c0618u.getRootView();
                        j.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                        viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, iIntValue);
                        if (viewFindNextFocus != null) {
                            if (!viewFindNextFocus.equals(c0618u)) {
                                ViewParent parent = viewFindNextFocus.getParent();
                                while (true) {
                                    if (parent != null) {
                                        if (parent != c0618u) {
                                            parent = parent.getParent();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        viewFindNextFocus = null;
                    }
                }
                if (!(!j.a(viewFindNextFocus, c0618u))) {
                    viewFindNextFocus = null;
                }
                if ((viewFindNextFocus == null || !p000a0.d.E(viewFindNextFocus, Integer.valueOf(iIntValue), rectZ)) && ((androidx.compose.ui.focus.b) c0618u.getFocusOwner()).a(i2, false, false)) {
                    Boolean boolC2 = ((androidx.compose.ui.focus.b) c0618u.getFocusOwner()).c(i2, null, new C0607o(bVar, 0));
                    return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
                }
                return Boolean.TRUE;
            case 1:
                E1.a aVar = (E1.a) obj;
                C0618u c0618u2 = this.f7303j;
                Handler handler = c0618u2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.b();
                } else {
                    Handler handler2 = c0618u2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new R0.a(aVar, 7));
                    }
                }
                return m.a;
            default:
                C0618u c0618u3 = this.f7303j;
                return new T(c0618u3, c0618u3.getTextInputService(), (InterfaceC0190y) obj);
        }
    }
}
