package androidx.profileinstaller;

import H0.a;
import V1.M;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import p038n1.g;
import p043p1.b;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // p043p1.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // p043p1.b
    public final Object b(Context context) {
        g.a(new M(this, 6, context.getApplicationContext()));
        return new a(25, false);
    }
}
