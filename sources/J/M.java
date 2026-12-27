package J;

/* JADX INFO: loaded from: classes.dex */
public final class M implements Z0 {
    public final InterfaceC0119f0 a;

    public M(C0135n0 c0135n0) {
        this.a = c0135n0;
    }

    @Override // J.Z0
    public final Object a(InterfaceC0142r0 interfaceC0142r0) {
        return this.a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M) && F1.j.a(this.a, ((M) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}
