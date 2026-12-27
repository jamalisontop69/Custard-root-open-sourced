package Z;

import android.view.KeyEvent;
import p066y.K;
import p066y.Z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E1.c f3907h;

    @Override // p066y.K
    public int n(KeyEvent keyEvent) {
        p031l0.b bVar = new p031l0.b(keyEvent);
        E1.c cVar = this.f3907h;
        if (!((Boolean) cVar.k(bVar)).booleanValue() || !keyEvent.isShiftPressed()) {
            if (((Boolean) cVar.k(new p031l0.b(keyEvent))).booleanValue()) {
                long jZ = p031l0.c.z(keyEvent);
                if (!(p031l0.a.a(jZ, Z.f7589b) ? true : p031l0.a.a(jZ, Z.f7603q))) {
                    if (!p031l0.a.a(jZ, Z.f7591d)) {
                        if (!p031l0.a.a(jZ, Z.f7593f)) {
                            if (p031l0.a.a(jZ, Z.a)) {
                                return 26;
                            }
                            if (!p031l0.a.a(jZ, Z.f7592e)) {
                                return p031l0.a.a(jZ, Z.f7594g) ? 46 : 0;
                            }
                        }
                        return 19;
                    }
                    return 18;
                }
                return 17;
            }
            if (keyEvent.isCtrlPressed()) {
                return 0;
            }
            if (keyEvent.isShiftPressed()) {
                long jP = S1.b.p(keyEvent.getKeyCode());
                if (p031l0.a.a(jP, Z.f7596i)) {
                    return 27;
                }
                if (p031l0.a.a(jP, Z.f7597j)) {
                    return 28;
                }
                if (p031l0.a.a(jP, Z.f7598k)) {
                    return 29;
                }
                if (p031l0.a.a(jP, Z.f7599l)) {
                    return 30;
                }
                if (p031l0.a.a(jP, Z.f7600m)) {
                    return 31;
                }
                if (p031l0.a.a(jP, Z.f7601n)) {
                    return 32;
                }
                if (p031l0.a.a(jP, Z.f7602o)) {
                    return 39;
                }
                if (p031l0.a.a(jP, Z.p)) {
                    return 40;
                }
                if (!p031l0.a.a(jP, Z.f7603q)) {
                    return 0;
                }
            } else {
                long jP2 = S1.b.p(keyEvent.getKeyCode());
                if (p031l0.a.a(jP2, Z.f7596i)) {
                    return 1;
                }
                if (p031l0.a.a(jP2, Z.f7597j)) {
                    return 2;
                }
                if (p031l0.a.a(jP2, Z.f7598k)) {
                    return 11;
                }
                if (p031l0.a.a(jP2, Z.f7599l)) {
                    return 12;
                }
                if (p031l0.a.a(jP2, Z.f7600m)) {
                    return 13;
                }
                if (p031l0.a.a(jP2, Z.f7601n)) {
                    return 14;
                }
                if (p031l0.a.a(jP2, Z.f7602o)) {
                    return 7;
                }
                if (p031l0.a.a(jP2, Z.p)) {
                    return 8;
                }
                if (p031l0.a.a(jP2, Z.f7604r)) {
                    return 44;
                }
                if (p031l0.a.a(jP2, Z.f7605s)) {
                    return 20;
                }
                if (p031l0.a.a(jP2, Z.f7606t)) {
                    return 21;
                }
                if (!p031l0.a.a(jP2, Z.f7607u)) {
                    if (!p031l0.a.a(jP2, Z.f7608v)) {
                        if (!p031l0.a.a(jP2, Z.f7609w)) {
                            return p031l0.a.a(jP2, Z.f7610x) ? 45 : 0;
                        }
                        return 17;
                    }
                    return 19;
                }
            }
            return 18;
        }
        if (!p031l0.a.a(S1.b.p(keyEvent.getKeyCode()), Z.f7594g)) {
            return 0;
        }
        return 47;
    }
}
