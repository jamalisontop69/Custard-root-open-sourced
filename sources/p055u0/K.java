package p055u0;

import F1.j;
import android.view.PointerIcon;
import android.view.View;
import p037n0.C0423a;
import p037n0.o;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    public static final K a = new K();

    public final void a(View view, o oVar) {
        PointerIcon systemIcon = oVar instanceof C0423a ? PointerIcon.getSystemIcon(view.getContext(), ((C0423a) oVar).f5685b) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (j.a(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
