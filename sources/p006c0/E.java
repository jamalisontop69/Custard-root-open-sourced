package p006c0;

import F1.j;
import S1.a;
import p003b0.d;
import p003b0.e;

/* JADX INFO: loaded from: classes.dex */
public final class E extends F {
    public final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0307i f4385b;

    public E(e eVar) {
        C0307i c0307iH;
        this.a = eVar;
        if (a.D(eVar)) {
            c0307iH = null;
        } else {
            c0307iH = I.h();
            G.b(c0307iH, eVar);
        }
        this.f4385b = c0307iH;
    }

    @Override // p006c0.F
    public final d a() {
        e eVar = this.a;
        return new d(eVar.a, eVar.f4369b, eVar.f4370c, eVar.f4371d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof E) {
            return j.a(this.a, ((E) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
