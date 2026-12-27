package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements InterfaceC0397z {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f5285c;

    public n0(int i2, A a, int i3) {
        this(i2, 0, (i3 & 4) != 0 ? B.a : a);
    }

    @Override // p030l.InterfaceC0385m
    public final q0 a(o0 o0Var) {
        return new w0(this.a, this.f5284b, this.f5285c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return n0Var.a == this.a && n0Var.f5284b == this.f5284b && j.a(n0Var.f5285c, this.f5285c);
    }

    public final int hashCode() {
        return ((this.f5285c.hashCode() + (this.a * 31)) * 31) + this.f5284b;
    }

    @Override // p030l.InterfaceC0397z, p030l.InterfaceC0385m
    public final r0 a(o0 o0Var) {
        return new w0(this.a, this.f5284b, this.f5285c);
    }

    public n0(int i2, int i3, A a) {
        this.a = i2;
        this.f5284b = i3;
        this.f5285c = a;
    }
}
