package R1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final List a;

    static {
        try {
            Iterator it = Arrays.asList(new N1.b()).iterator();
            F1.j.e(it, "<this>");
            a = K1.i.a0(new K1.a(new K1.k(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
