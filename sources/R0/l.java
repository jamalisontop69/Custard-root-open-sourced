package R0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import p000a0.t;
import p052t0.AbstractC0534f;
import p052t0.C0547t;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final H0.a a = new H0.a(5, false);

    public static final boolean a(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    public static final Rect b(p000a0.h hVar, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        t tVarG = p000a0.d.g(((androidx.compose.ui.focus.b) hVar).f4172f);
        p003b0.d dVarJ = tVarG != null ? p000a0.d.j(tVarG) : null;
        if (dVarJ == null) {
            return null;
        }
        int i2 = (int) dVarJ.a;
        int i3 = iArr[0];
        int i4 = iArr2[0];
        int i5 = (int) dVarJ.f4366b;
        int i6 = iArr[1];
        int i7 = iArr2[1];
        return new Rect((i2 + i3) - i4, (i5 + i6) - i7, (((int) dVarJ.f4367c) + i3) - i4, (((int) dVarJ.f4368d) + i6) - i7);
    }

    public static final View c(V.n nVar) {
        k kVar = AbstractC0534f.t(nVar.f3044h).f6659q;
        View interopView = kVar != null ? kVar.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        throw new IllegalStateException("Could not fetch interop view".toString());
    }

    public static final void d(View view, D d2) {
        long jM = ((C0547t) d2.D.f1997c).m(0L);
        int iRound = Math.round(p003b0.c.d(jM));
        int iRound2 = Math.round(p003b0.c.e(jM));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }
}
