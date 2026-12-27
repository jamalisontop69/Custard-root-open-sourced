package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class K implements p041o1.d {
    public final p041o1.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f4255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p050s1.j f4256d;

    public K(p041o1.e eVar, MainActivity mainActivity) {
        F1.j.e(eVar, "savedStateRegistry");
        this.a = eVar;
        this.f4256d = S1.b.K(new A.y(mainActivity, 17));
    }

    @Override // p041o1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4255c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((L) this.f4256d.getValue()).f4257b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((G) entry.getValue()).f4248e.a();
            if (!F1.j.a(bundleA, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleA);
            }
        }
        this.f4254b = false;
        return bundle;
    }

    public final void b() {
        if (this.f4254b) {
            return;
        }
        Bundle bundleA = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4255c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.f4255c = bundle;
        this.f4254b = true;
    }
}
