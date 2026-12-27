package K0;

import C0.AbstractC0049m;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ClickableSpan {
    public final AbstractC0049m a;

    public g(AbstractC0049m abstractC0049m) {
        this.a = abstractC0049m;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a.getClass();
    }
}
