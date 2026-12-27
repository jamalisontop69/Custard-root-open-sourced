package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0278d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0278d f4274c = new C0278d();
    public final HashMap a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f4275b = new HashMap();

    public static void b(HashMap map, C0277c c0277c, EnumC0288n enumC0288n, Class cls) {
        EnumC0288n enumC0288n2 = (EnumC0288n) map.get(c0277c);
        if (enumC0288n2 == null || enumC0288n == enumC0288n2) {
            if (enumC0288n2 == null) {
                map.put(c0277c, enumC0288n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0277c.f4273b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0288n2 + ", new value " + enumC0288n);
    }

    public final C0276b a(Class cls, Method[] methodArr) {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            C0276b c0276bA = (C0276b) map2.get(superclass);
            if (c0276bA == null) {
                c0276bA = a(superclass, null);
            }
            map.putAll(c0276bA.f4272b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0276b c0276bA2 = (C0276b) map2.get(cls2);
            if (c0276bA2 == null) {
                c0276bA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0276bA2.f4272b.entrySet()) {
                b(map, (C0277c) entry.getKey(), (EnumC0288n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            x xVar = (x) method.getAnnotation(x.class);
            if (xVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else {
                    if (!InterfaceC0293t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i2 = 1;
                }
                EnumC0288n enumC0288nValue = xVar.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0288n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0288nValue != EnumC0288n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i2 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0277c(i2, method), enumC0288nValue, cls);
                z2 = true;
            }
        }
        C0276b c0276b = new C0276b(map);
        map2.put(cls, c0276b);
        this.f4275b.put(cls, Boolean.valueOf(z2));
        return c0276b;
    }
}
