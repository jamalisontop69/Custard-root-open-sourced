package p043p1;

import M1.C0183q;
import S0.h;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f6119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f6120e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6122c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f6121b = new HashSet();
    public final HashMap a = new HashMap();

    public a(Context context) {
        this.f6122c = context.getApplicationContext();
    }

    public static a c(Context context) {
        if (f6119d == null) {
            synchronized (f6120e) {
                try {
                    if (f6119d == null) {
                        f6119d = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6119d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f6122c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f6121b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new C0183q(e2);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object objB;
        if (h.A()) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = this.a;
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                b bVar = (b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = bVar.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                objB = bVar.b(this.f6122c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new C0183q(th2);
            }
        }
        Trace.endSection();
        return objB;
    }
}
