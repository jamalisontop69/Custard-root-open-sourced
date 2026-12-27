package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC0385m {
    public final InterfaceC0397z a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5108c;

    public G(InterfaceC0397z interfaceC0397z, int i2, long j2) {
        this.a = interfaceC0397z;
        this.f5107b = i2;
        this.f5108c = j2;
    }

    @Override // p030l.InterfaceC0385m
    public final q0 a(o0 o0Var) {
        return new t0(this.a.a(o0Var), this.f5107b, this.f5108c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        if (j.a(g2.a, this.a) && g2.f5107b == this.f5107b) {
            return g2.f5108c == this.f5108c;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5108c) + ((AbstractC0382j.c(this.f5107b) + (this.a.hashCode() * 31)) * 31);
    }
}
