package K;

import C.C0026o;
import J.C0149v;
import J.InterfaceC0116e;
import J.L0;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2055b;

    public G(int i2, int i3) {
        this.a = i2;
        this.f2055b = i3;
    }

    public abstract void a(C0026o c0026o, InterfaceC0116e interfaceC0116e, L0 l2, C0149v c0149v);

    public String b(int i2) {
        return "IntParameter(" + i2 + ')';
    }

    public String c(int i2) {
        return "ObjectParameter(" + i2 + ')';
    }

    public final String toString() {
        String strB = F1.v.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ G(int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3);
    }
}
