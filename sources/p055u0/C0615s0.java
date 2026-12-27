package p055u0;

import H0.d;
import java.lang.reflect.Method;
import p062w1.h;

/* JADX INFO: renamed from: u0.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0615s0 implements h, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C0615s0 f7331h = new C0615s0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final U0 f7332i = new U0();

    public static final boolean a() {
        Class cls = C0618u.f7340G0;
        try {
            if (C0618u.f7340G0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C0618u.f7340G0 = cls2;
                C0618u.f7341H0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C0618u.f7341H0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
