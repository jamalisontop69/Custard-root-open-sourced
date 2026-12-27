package p029k1;

import F1.j;
import J.AbstractC0146t0;
import J.X0;
import S0.h;
import androidx.lifecycle.InterfaceC0293t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p050s1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final AbstractC0146t0 a;

    static {
        Object objT;
        try {
            ClassLoader classLoader = InterfaceC0293t.class.getClassLoader();
            j.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC0146t0) {
                        objT = (AbstractC0146t0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i2] instanceof a)) {
                    i2++;
                }
                objT = null;
                break;
            }
        } catch (Throwable th) {
            objT = h.t(th);
        }
        AbstractC0146t0 x2 = (AbstractC0146t0) (objT instanceof p050s1.h ? null : objT);
        if (x2 == null) {
            x2 = new X0(a.f5100i);
        }
        a = x2;
    }
}
