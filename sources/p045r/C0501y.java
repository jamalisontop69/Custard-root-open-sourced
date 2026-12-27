package p045r;

import F1.j;
import O0.k;
import V.e;

/* JADX INFO: renamed from: r.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0501y {
    public final e a;

    public C0501y(e eVar) {
        this.a = eVar;
    }

    public final int a(int i2, k kVar) {
        return this.a.a(0, i2, kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0501y) && j.a(this.a, ((C0501y) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.a + ')';
    }
}
