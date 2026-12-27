package p031l0;

import E1.c;
import V.n;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n implements d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f5372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c f5373v;

    @Override // p031l0.d
    public final boolean F(KeyEvent keyEvent) {
        c cVar = this.f5372u;
        if (cVar != null) {
            return ((Boolean) cVar.k(new b(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p031l0.d
    public final boolean v(KeyEvent keyEvent) {
        c cVar = this.f5373v;
        if (cVar != null) {
            return ((Boolean) cVar.k(new b(keyEvent))).booleanValue();
        }
        return false;
    }
}
