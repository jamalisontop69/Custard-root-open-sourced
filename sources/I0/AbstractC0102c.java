package I0;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: I0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0102c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, C0.H h2, p003b0.d dVar) {
        if (!dVar.f()) {
            int iC = h2.f515b.c(dVar.f4366b);
            float f2 = dVar.f4368d;
            C0.o oVar = h2.f515b;
            int iC2 = oVar.c(f2);
            if (iC <= iC2) {
                while (true) {
                    builder.addVisibleLineBounds(h2.f(iC), oVar.d(iC), h2.g(iC), oVar.b(iC));
                    if (iC == iC2) {
                        break;
                    }
                    iC++;
                }
            }
        }
        return builder;
    }
}
