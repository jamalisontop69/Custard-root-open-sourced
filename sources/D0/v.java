package D0;

import A.AbstractC0010k;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i2, int i3) {
        builder.setLineBreakConfig(AbstractC0010k.a().setLineBreakStyle(i2).setLineBreakWordStyle(i3).build());
    }
}
