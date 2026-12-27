package p041o1;

import A.F;
import F1.j;
import android.os.Bundle;
import androidx.lifecycle.EnumC0288n;
import androidx.lifecycle.InterfaceC0283i;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import androidx.lifecycle.K;
import androidx.lifecycle.O;
import androidx.lifecycle.S;
import androidx.lifecycle.r;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p002b.h;
import p002b.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6105i;

    public /* synthetic */ b(Object obj, int i2) {
        this.f6104h = i2;
        this.f6105i = obj;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        switch (this.f6104h) {
            case 0:
                if (enumC0288n != EnumC0288n.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                interfaceC0293t.c().f(this);
                f fVar = (f) this.f6105i;
                Bundle bundleA = fVar.b().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(c.class);
                        j.d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                j.d(objNewInstance, "{\n                constr…wInstance()\n            }");
                                if (!(fVar instanceof S)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
                                }
                                F fE = ((l) ((S) fVar)).e();
                                e eVarB = fVar.b();
                                LinkedHashMap linkedHashMap = (LinkedHashMap) fE.f23i;
                                for (String str2 : new HashSet(linkedHashMap.keySet())) {
                                    j.e(str2, "key");
                                    O o2 = (O) linkedHashMap.get(str2);
                                    j.b(o2);
                                    J.a(o2, eVarB, fVar.c());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    eVarB.d();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException("Failed to instantiate " + str, e2);
                            }
                        } catch (NoSuchMethodException e3) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                        }
                    } catch (ClassNotFoundException e4) {
                        throw new RuntimeException("Class " + str + " wasn't found", e4);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC0283i[] interfaceC0283iArr = (InterfaceC0283i[]) this.f6105i;
                if (interfaceC0283iArr.length > 0) {
                    InterfaceC0283i interfaceC0283i = interfaceC0283iArr[0];
                    throw null;
                }
                if (interfaceC0283iArr.length <= 0) {
                    return;
                }
                InterfaceC0283i interfaceC0283i2 = interfaceC0283iArr[0];
                throw null;
            case 2:
                if (enumC0288n != EnumC0288n.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0288n).toString());
                }
                interfaceC0293t.c().f(this);
                ((K) this.f6105i).b();
                return;
            default:
                l lVar = (l) this.f6105i;
                if (lVar.f4331l == null) {
                    h hVar = (h) lVar.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        lVar.f4331l = hVar.a;
                    }
                    if (lVar.f4331l == null) {
                        lVar.f4331l = new F(11);
                    }
                }
                lVar.f4327h.f(this);
                return;
        }
    }

    public b(f fVar) {
        this.f6104h = 0;
        j.e(fVar, "owner");
        this.f6105i = fVar;
    }
}
