package A;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, p003b0.d dVar) {
        return builder.setEditorBoundsInfo(AbstractC0010k.h().setEditorBounds(p006c0.I.A(dVar)).setHandwritingBounds(p006c0.I.A(dVar)).build());
    }
}
