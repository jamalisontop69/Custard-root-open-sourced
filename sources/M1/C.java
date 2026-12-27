package M1;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static final D a;

    static {
        String property;
        N1.d dVar;
        int i2 = R1.u.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            T1.e eVar = G.a;
            N1.d dVar2 = R1.m.a;
            N1.d dVar3 = dVar2.f2345m;
            dVar = !(dVar2 instanceof D) ? B.f2207q : dVar2;
        } else {
            dVar = B.f2207q;
        }
        a = dVar;
    }
}
