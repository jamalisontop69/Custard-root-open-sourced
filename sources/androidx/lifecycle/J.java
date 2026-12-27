package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {
    public static final H0.a a = new H0.a(10, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.a f4252b = new H0.a(11, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H0.a f4253c = new H0.a(9, false);

    public static final void a(O o2, p041o1.e eVar, v vVar) {
        AutoCloseable autoCloseable;
        F1.j.e(eVar, "registry");
        F1.j.e(vVar, "lifecycle");
        p035m1.a aVar = o2.a;
        if (aVar != null) {
            synchronized (aVar.a) {
                autoCloseable = (AutoCloseable) aVar.f5610b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        H h2 = (H) autoCloseable;
        if (h2 == null || h2.f4251j) {
            return;
        }
        h2.a(vVar, eVar);
        EnumC0289o enumC0289o = vVar.f4287c;
        if (enumC0289o == EnumC0289o.f4280i || enumC0289o.compareTo(EnumC0289o.f4282k) >= 0) {
            eVar.d();
        } else {
            vVar.a(new C0281g(vVar, eVar));
        }
    }

    public static G b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new G();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                F1.j.d(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new G(map);
        }
        ClassLoader classLoader = G.class.getClassLoader();
        F1.j.b(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = parcelableArrayList.get(i2);
            F1.j.c(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i2));
        }
        return new G(linkedHashMap);
    }

    public static final G c(p032l1.c cVar) {
        H0.a aVar = a;
        LinkedHashMap linkedHashMap = cVar.a;
        p041o1.f fVar = (p041o1.f) linkedHashMap.get(aVar);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        S s2 = (S) linkedHashMap.get(f4252b);
        if (s2 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f4253c);
        String str = (String) linkedHashMap.get(p035m1.b.a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        p041o1.d dVarB = fVar.b().b();
        K k2 = dVarB instanceof K ? (K) dVarB : null;
        if (k2 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = g(s2).f4257b;
        G g2 = (G) linkedHashMap2.get(str);
        if (g2 != null) {
            return g2;
        }
        Class[] clsArr = G.f4244f;
        k2.b();
        Bundle bundle2 = k2.f4255c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = k2.f4255c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = k2.f4255c;
        if (bundle5 != null && bundle5.isEmpty()) {
            k2.f4255c = null;
        }
        G gB = b(bundle3, bundle);
        linkedHashMap2.put(str, gB);
        return gB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(Activity activity, EnumC0288n enumC0288n) {
        F1.j.e(activity, "activity");
        F1.j.e(enumC0288n, "event");
        if (activity instanceof InterfaceC0293t) {
            v vVarC = ((InterfaceC0293t) activity).c();
            if (vVarC instanceof v) {
                vVarC.d(enumC0288n);
            }
        }
    }

    public static final InterfaceC0293t e(View view) {
        F1.j.e(view, "<this>");
        return (InterfaceC0293t) K1.i.X(K1.i.Z(K1.i.Y(view, T.f4267j), T.f4268k));
    }

    public static final S f(View view) {
        F1.j.e(view, "<this>");
        return (S) K1.i.X(K1.i.Z(K1.i.Y(view, T.f4269l), T.f4270m));
    }

    public static final L g(S s2) {
        p032l1.b cVar;
        boolean zIsInstance;
        O oB;
        I i2 = new I();
        A.F fE = ((p002b.l) s2).e();
        if (s2 instanceof InterfaceC0284j) {
            p002b.l lVar = (p002b.l) ((InterfaceC0284j) s2);
            cVar = new p032l1.c(p032l1.a.f5374b);
            Application application = lVar.getApplication();
            LinkedHashMap linkedHashMap = cVar.a;
            if (application != null) {
                H0.a aVar = P.f4265m;
                Application application2 = lVar.getApplication();
                F1.j.d(application2, "application");
                linkedHashMap.put(aVar, application2);
            }
            linkedHashMap.put(a, lVar);
            linkedHashMap.put(f4252b, lVar);
            Intent intent = lVar.getIntent();
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (extras != null) {
                linkedHashMap.put(f4253c, extras);
            }
        } else {
            cVar = p032l1.a.f5374b;
        }
        F1.j.e(cVar, "defaultCreationExtras");
        F1.e eVarA = F1.v.a(L.class);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) fE.f23i;
        O o2 = (O) linkedHashMap2.get("androidx.lifecycle.internal.SavedStateHandlesVM");
        Class clsY = eVarA.a;
        F1.j.e(clsY, "jClass");
        Map map = F1.e.f795b;
        F1.j.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsY);
        if (num != null) {
            zIsInstance = F1.x.e(num.intValue(), o2);
        } else {
            if (clsY.isPrimitive()) {
                clsY = p031l0.c.y(F1.v.a(clsY));
            }
            zIsInstance = clsY.isInstance(o2);
        }
        if (zIsInstance) {
            F1.j.c(o2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        } else {
            p032l1.c cVar2 = new p032l1.c(cVar);
            cVar2.a.put(p035m1.b.a, "androidx.lifecycle.internal.SavedStateHandlesVM");
            try {
                try {
                    oB = i2.a(eVarA, cVar2);
                } catch (AbstractMethodError unused) {
                    oB = i2.d(p031l0.c.x(eVarA), cVar2);
                }
            } catch (AbstractMethodError unused2) {
                oB = i2.b(p031l0.c.x(eVarA));
            }
            o2 = oB;
            F1.j.e(o2, "viewModel");
            O o3 = (O) linkedHashMap2.put("androidx.lifecycle.internal.SavedStateHandlesVM", o2);
            if (o3 != null) {
                o3.a();
            }
        }
        return (L) o2;
    }

    public static void h(Activity activity) {
        F1.j.e(activity, "activity");
        D.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new D());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new E(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static final void i(View view, InterfaceC0293t interfaceC0293t) {
        F1.j.e(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC0293t);
    }
}
