package p007c1;

import D0.h;
import X0.c;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p045r.D;
import p045r.W;

/* JADX INFO: loaded from: classes.dex */
public final class z extends WindowInsetsAnimation$Callback {
    public final D a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4498c;

    public z(D d2) {
        super(d2.f6133i);
        this.f4498c = new HashMap();
        this.a = d2;
    }

    public final C a(WindowInsetsAnimation windowInsetsAnimation) {
        C c2 = (C) this.f4498c.get(windowInsetsAnimation);
        if (c2 == null) {
            c2 = new C(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                c2.a = new A(windowInsetsAnimation);
            }
            this.f4498c.put(windowInsetsAnimation, c2);
        }
        return c2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.f4498c.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        D d2 = this.a;
        a(windowInsetsAnimation);
        d2.f6135k = true;
        d2.f6136l = true;
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f4497b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f4497b = arrayList2;
            Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationI = h.i(list.get(size));
            C cA = a(windowInsetsAnimationI);
            cA.a.c(windowInsetsAnimationI.getFraction());
            this.f4497b.add(cA);
        }
        D d2 = this.a;
        P pB = P.b(null, windowInsets);
        W w2 = d2.f6134j;
        W.a(w2, pB);
        if (w2.f6185r) {
            pB = P.f4476b;
        }
        return pB.a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        D d2 = this.a;
        a(windowInsetsAnimation);
        c cVarC = c.c(bounds.getLowerBound());
        c cVarC2 = c.c(bounds.getUpperBound());
        d2.f6135k = false;
        h.k();
        return h.g(cVarC.d(), cVarC2.d());
    }
}
