package I0;

import A.AbstractC0010k;
import android.view.inputmethod.CursorAnchorInfo;
import p006c0.I;

/* JADX INFO: renamed from: I0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0101b {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, p003b0.d dVar) {
        return builder.setEditorBoundsInfo(AbstractC0010k.h().setEditorBounds(I.A(dVar)).setHandwritingBounds(I.A(dVar)).build());
    }
}
