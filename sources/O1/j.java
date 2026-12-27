package O1;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final i a = new i();

    public static c a(int i2, int i3, a aVar) {
        c nVar;
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        int i4 = i3 & 2;
        a aVar2 = a.f2393h;
        if (i4 != 0) {
            aVar = aVar2;
        }
        if (i2 != -2) {
            if (i2 == -1) {
                if (aVar == aVar2) {
                    return new n(1, a.f2394i, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i2 == 0) {
                nVar = aVar == aVar2 ? new c(0, null) : new n(1, aVar, null);
            } else {
                if (i2 != Integer.MAX_VALUE) {
                    return aVar == aVar2 ? new c(i2, null) : new n(i2, aVar, null);
                }
                nVar = new c(Integer.MAX_VALUE, null);
            }
        } else if (aVar == aVar2) {
            g.f2428d.getClass();
            nVar = new c(f.f2427b, null);
        } else {
            nVar = new n(1, aVar, null);
        }
        return nVar;
    }
}
