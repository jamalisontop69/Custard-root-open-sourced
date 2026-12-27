package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class M implements Q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Application f4258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P f4259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f4260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f4261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p041o1.e f4262l;

    public M(Application application, MainActivity mainActivity, Bundle bundle) {
        P p;
        this.f4262l = (p041o1.e) mainActivity.f4330k.f312d;
        this.f4261k = mainActivity.f4327h;
        this.f4260j = bundle;
        this.f4258h = application;
        if (application != null) {
            if (P.f4264l == null) {
                P.f4264l = new P(application);
            }
            p = P.f4264l;
            F1.j.b(p);
        } else {
            p = new P(null);
        }
        this.f4259i = p;
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return c(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final O c(String str, Class cls) {
        AutoCloseable autoCloseable;
        Application application;
        v vVar = this.f4261k;
        if (vVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0275a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.f4258h == null) ? N.a(cls, N.f4263b) : N.a(cls, N.a);
        if (constructorA == null) {
            if (this.f4258h != null) {
                return this.f4259i.b(cls);
            }
            if (H0.a.f1425i == null) {
                H0.a.f1425i = new H0.a(13, false);
            }
            H0.a aVar = H0.a.f1425i;
            F1.j.b(aVar);
            return aVar.b(cls);
        }
        p041o1.e eVar = this.f4262l;
        F1.j.b(eVar);
        Bundle bundle = this.f4260j;
        Bundle bundleA = eVar.a(str);
        Class[] clsArr = G.f4244f;
        G gB = J.b(bundleA, bundle);
        H h2 = new H(str, gB);
        h2.a(vVar, eVar);
        EnumC0289o enumC0289o = vVar.f4287c;
        if (enumC0289o == EnumC0289o.f4280i || enumC0289o.compareTo(EnumC0289o.f4282k) >= 0) {
            eVar.d();
        } else {
            vVar.a(new C0281g(vVar, eVar));
        }
        O oB = (!zIsAssignableFrom || (application = this.f4258h) == null) ? N.b(cls, constructorA, gB) : N.b(cls, constructorA, application, gB);
        oB.getClass();
        p035m1.a aVar2 = oB.a;
        if (aVar2 != null) {
            if (aVar2.f5612d) {
                p035m1.a.a(h2);
            } else {
                synchronized (aVar2.a) {
                    autoCloseable = (AutoCloseable) aVar2.f5610b.put("androidx.lifecycle.savedstate.vm.tag", h2);
                }
                p035m1.a.a(autoCloseable);
            }
        }
        return oB;
    }

    @Override // androidx.lifecycle.Q
    public final O d(Class cls, p032l1.c cVar) {
        p035m1.b bVar = p035m1.b.a;
        LinkedHashMap linkedHashMap = cVar.a;
        String str = (String) linkedHashMap.get(bVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(J.a) == null || linkedHashMap.get(J.f4252b) == null) {
            if (this.f4261k != null) {
                return c(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(P.f4265m);
        boolean zIsAssignableFrom = AbstractC0275a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? N.a(cls, N.f4263b) : N.a(cls, N.a);
        if (constructorA == null) {
            return this.f4259i.d(cls, cVar);
        }
        return (!zIsAssignableFrom || application == null) ? N.b(cls, constructorA, J.c(cVar)) : N.b(cls, constructorA, application, J.c(cVar));
    }
}
