package p068y1;

import F1.j;
import I0.n;
import S0.h;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d, d, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f7853h;

    public a(d dVar) {
        this.f7853h = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p062w1.d
    public final void d(Object obj) {
        ?? r2 = this;
        while (true) {
            a aVar = (a) r2;
            d dVar = aVar.f7853h;
            j.b(dVar);
            try {
                obj = aVar.o(obj);
                if (obj == p065x1.a.f7495h) {
                    return;
                }
            } catch (Throwable th) {
                obj = h.t(th);
            }
            aVar.p();
            if (!(dVar instanceof a)) {
                dVar.d(obj);
                return;
            }
            r2 = dVar;
        }
    }

    public d l(Object obj, d dVar) {
        j.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement n() {
        int iIntValue;
        String strC;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null) {
            return null;
        }
        int iV = eVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i2 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        n nVar = f.f7857b;
        n nVar2 = f.a;
        if (nVar == null) {
            try {
                n nVar3 = new n(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                f.f7857b = nVar3;
                nVar = nVar3;
            } catch (Exception unused2) {
                f.f7857b = nVar2;
                nVar = nVar2;
            }
        }
        if (nVar != nVar2) {
            Method method = (Method) nVar.a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) nVar.f1704b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) nVar.f1705c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i2);
    }

    public abstract Object o(Object obj);

    public void p() {
    }

    public d r() {
        d dVar = this.f7853h;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objN = n();
        if (objN == null) {
            objN = getClass().getName();
        }
        sb.append(objN);
        return sb.toString();
    }
}
