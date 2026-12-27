package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276b {
    public final HashMap a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f4272b;

    public C0276b(HashMap map) {
        this.f4272b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0288n enumC0288n = (EnumC0288n) entry.getValue();
            List arrayList = (List) this.a.get(enumC0288n);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(enumC0288n, arrayList);
            }
            arrayList.add((C0277c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0277c c0277c = (C0277c) list.get(size);
                c0277c.getClass();
                try {
                    int i2 = c0277c.a;
                    Method method = c0277c.f4273b;
                    if (i2 == 0) {
                        method.invoke(obj, null);
                    } else if (i2 == 1) {
                        method.invoke(obj, interfaceC0293t);
                    } else if (i2 == 2) {
                        method.invoke(obj, interfaceC0293t, enumC0288n);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to call observer method", e3.getCause());
                }
            }
        }
    }
}
