package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class P extends H0.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static P f4264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final H0.a f4265m = new H0.a(12, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Application f4266k;

    public P(Application application) {
        super(13, false);
        this.f4266k = application;
    }

    @Override // H0.a, androidx.lifecycle.Q
    public final O b(Class cls) {
        Application application = this.f4266k;
        if (application != null) {
            return n(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // H0.a, androidx.lifecycle.Q
    public final O d(Class cls, p032l1.c cVar) {
        if (this.f4266k != null) {
            return b(cls);
        }
        Application application = (Application) cVar.a.get(f4265m);
        if (application != null) {
            return n(cls, application);
        }
        if (AbstractC0275a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.b(cls);
    }

    public final O n(Class cls, Application application) {
        if (!AbstractC0275a.class.isAssignableFrom(cls)) {
            return super.b(cls);
        }
        try {
            O o2 = (O) cls.getConstructor(Application.class).newInstance(application);
            F1.j.d(o2, "{\n                try {\n…          }\n            }");
            return o2;
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (NoSuchMethodException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        }
    }
}
