package p030l;

import T1.j;

/* JADX INFO: loaded from: classes.dex */
public final class S implements InterfaceC0397z {
    public final int a = 0;

    public final boolean equals(Object obj) {
        return (obj instanceof S) && ((S) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }

    @Override // p030l.InterfaceC0385m
    public final r0 a(o0 o0Var) {
        return new j(this.a);
    }
}
