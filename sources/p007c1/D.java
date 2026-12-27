package p007c1;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {
    public static final Field a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f4456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f4457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f4458d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f4456b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f4457c = declaredField3;
            declaredField3.setAccessible(true);
            f4458d = true;
        } catch (ReflectiveOperationException e2) {
            Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e2.getMessage(), e2);
        }
    }
}
