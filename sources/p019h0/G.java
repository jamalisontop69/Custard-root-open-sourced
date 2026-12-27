package p019h0;

import p006c0.C0310l;
import p006c0.C0316s;
import p006c0.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    public static final /* synthetic */ int a = 0;

    static {
        int i2 = C0316s.f4450h;
    }

    public static final boolean a(C0310l c0310l) {
        if (c0310l instanceof C0310l) {
            if (I.n(c0310l.f4441c, 5) || I.n(c0310l.f4441c, 3)) {
                return true;
            }
        } else if (c0310l == null) {
            return true;
        }
        return false;
    }
}
