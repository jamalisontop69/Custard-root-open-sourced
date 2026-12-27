package p000a0;

import E1.c;
import F1.f;
import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements f {
    public final /* synthetic */ c a = i.f3944j;

    @Override // F1.f
    public final p050s1.c b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m) || !(obj instanceof f)) {
            return false;
        }
        return j.a(this.a, ((f) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
