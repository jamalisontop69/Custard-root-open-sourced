package p041o1;

import F1.j;
import android.os.Bundle;
import androidx.lifecycle.C0285k;
import java.util.Iterator;
import java.util.Map;
import p018h.b;
import p018h.c;
import p018h.f;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f6107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f6109e;
    public final f a = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6110f = true;

    public final Bundle a(String str) {
        j.e(str, "key");
        if (!this.f6108d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f6107c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f6107c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f6107c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f6107c = null;
        }
        return bundle2;
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.a.iterator();
        do {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            j.d(entry, "components");
            str = (String) entry.getKey();
            dVar = (d) entry.getValue();
        } while (!j.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(String str, d dVar) {
        Object obj;
        j.e(str, "key");
        j.e(dVar, "provider");
        f fVar = this.a;
        c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f4648i;
        } else {
            c cVar = new c(str, dVar);
            fVar.f4657k++;
            c cVar2 = fVar.f4655i;
            if (cVar2 == null) {
                fVar.f4654h = cVar;
                fVar.f4655i = cVar;
            } else {
                cVar2.f4649j = cVar;
                cVar.f4650k = cVar2;
                fVar.f4655i = cVar;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void d() {
        if (!this.f6110f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        a aVar = this.f6109e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f6109e = aVar;
        try {
            C0285k.class.getDeclaredConstructor(null);
            a aVar2 = this.f6109e;
            if (aVar2 != null) {
                aVar2.a.add(C0285k.class.getName());
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + C0285k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
