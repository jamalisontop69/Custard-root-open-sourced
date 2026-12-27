package R1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final N1.d a;

    static {
        String property;
        int i2 = u.a;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new N1.a()).iterator();
            F1.j.e(it, "<this>");
            List listA0 = K1.i.a0(new K1.a(new K1.k(it)));
            Iterator it2 = listA0.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iB = ((N1.a) next).b();
                    do {
                        Object next2 = it2.next();
                        int iB2 = ((N1.a) next2).b();
                        if (iB < iB2) {
                            next = next2;
                            iB = iB2;
                        }
                    } while (it2.hasNext());
                }
            }
            N1.a aVar = (N1.a) next;
            if (aVar != null) {
                try {
                    N1.d dVarA = aVar.a(listA0);
                    if (dVarA != null) {
                        a = dVarA;
                        return;
                    }
                } catch (Throwable th) {
                    aVar.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
