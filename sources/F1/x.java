package F1;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static Collection a(Object obj) {
        if ((obj instanceof G1.a) && !(obj instanceof G1.b)) {
            f(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            j.g(e2, x.class.getName());
            throw e2;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof G1.a) && !(obj instanceof G1.c)) {
            f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            j.g(e2, x.class.getName());
            throw e2;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof G1.a) && !(obj instanceof G1.d)) {
            f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            j.g(e2, x.class.getName());
            throw e2;
        }
    }

    public static void d(int i2, Object obj) {
        if (obj == null || e(i2, obj)) {
            return;
        }
        f(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static boolean e(int i2, Object obj) {
        int iJ;
        if (!(obj instanceof p050s1.c)) {
            return false;
        }
        if (obj instanceof g) {
            iJ = ((g) obj).j();
        } else if (obj instanceof E1.a) {
            iJ = 0;
        } else if (obj instanceof E1.c) {
            iJ = 1;
        } else if (obj instanceof E1.e) {
            iJ = 2;
        } else if (obj instanceof E1.f) {
            iJ = 3;
        } else if (obj instanceof E1.g) {
            iJ = 4;
        } else {
            boolean z2 = obj instanceof R.a;
            if (z2) {
                iJ = 5;
            } else if (z2) {
                iJ = 6;
            } else if (z2) {
                iJ = 7;
            } else if (z2) {
                iJ = 8;
            } else if (z2) {
                iJ = 9;
            } else if (z2) {
                iJ = 10;
            } else if (z2) {
                iJ = 11;
            } else if (z2) {
                iJ = 13;
            } else if (z2) {
                iJ = 14;
            } else if (z2) {
                iJ = 15;
            } else if (z2) {
                iJ = 16;
            } else if (z2) {
                iJ = 17;
            } else if (z2) {
                iJ = 18;
            } else if (z2) {
                iJ = 19;
            } else if (z2) {
                iJ = 20;
            } else {
                iJ = z2 ? 21 : -1;
            }
        }
        return iJ == i2;
    }

    public static void f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        j.g(classCastException, x.class.getName());
        throw classCastException;
    }
}
