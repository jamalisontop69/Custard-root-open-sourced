package J;

import p039o.C0437e;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Z0 {
    public final E1.c a = C0437e.f5959j;

    @Override // J.Z0
    public final Object a(InterfaceC0142r0 interfaceC0142r0) {
        return this.a.k(interfaceC0142r0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && F1.j.a(this.a, ((C) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ')';
    }
}
