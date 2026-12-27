package p066y;

import S1.b;
import android.view.KeyEvent;
import p031l0.a;

/* JADX INFO: loaded from: classes.dex */
public final class N implements K {
    @Override // p066y.K
    public final int n(KeyEvent keyEvent) {
        int i2 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jP = b.p(keyEvent.getKeyCode());
            if (a.a(jP, Z.f7596i)) {
                i2 = 41;
            } else if (a.a(jP, Z.f7597j)) {
                i2 = 42;
            } else if (a.a(jP, Z.f7598k)) {
                i2 = 33;
            } else if (a.a(jP, Z.f7599l)) {
                i2 = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long jP2 = b.p(keyEvent.getKeyCode());
            if (a.a(jP2, Z.f7596i)) {
                i2 = 9;
            } else if (a.a(jP2, Z.f7597j)) {
                i2 = 10;
            } else if (a.a(jP2, Z.f7598k)) {
                i2 = 15;
            } else if (a.a(jP2, Z.f7599l)) {
                i2 = 16;
            }
        }
        return i2 == 0 ? M.a.n(keyEvent) : i2;
    }
}
