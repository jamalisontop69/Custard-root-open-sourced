package p050s1;

import E1.a;
import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class n implements d, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f6509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f6510i;

    @Override // p050s1.d
    public final Object getValue() {
        if (this.f6510i == l.a) {
            a aVar = this.f6509h;
            j.b(aVar);
            this.f6510i = aVar.b();
            this.f6509h = null;
        }
        return this.f6510i;
    }

    public final String toString() {
        return this.f6510i != l.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
