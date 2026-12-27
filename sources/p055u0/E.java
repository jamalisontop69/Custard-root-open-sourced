package p055u0;

import C.d0;
import E1.c;
import F1.k;
import android.view.accessibility.AccessibilityEvent;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class E extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f7067j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(G g2, int i2) {
        super(1);
        this.f7066i = i2;
        this.f7067j = g2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7066i) {
            case 0:
                G g2 = this.f7067j;
                return Boolean.valueOf(g2.f7099d.getParent().requestSendAccessibilityEvent(g2.f7099d, (AccessibilityEvent) obj));
            default:
                F0 f2 = (F0) obj;
                G g3 = this.f7067j;
                g3.getClass();
                if (f2.f7082i.contains(f2)) {
                    g3.f7099d.getSnapshotObserver().a(f2, g3.f7098M, new d0(f2, 12, g3));
                }
                return m.a;
        }
    }
}
