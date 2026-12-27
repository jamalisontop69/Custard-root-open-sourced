package G;

import p006c0.C0316s;
import p052t0.InterfaceC0540l;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements p033m.V {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1231c;

    public r0(boolean z2, float f2, long j2) {
        this.a = z2;
        this.f1230b = f2;
        this.f1231c = j2;
    }

    @Override // p033m.V
    public final InterfaceC0540l b(p044q.j jVar) {
        B b2 = new B(this, 1);
        return new D(jVar, this.a, this.f1230b, b2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        if (this.a == r0Var.a && O0.e.a(this.f1230b, r0Var.f1230b) && F1.j.a(null, null)) {
            return C0316s.c(this.f1231c, r0Var.f1231c);
        }
        return false;
    }

    public final int hashCode() {
        int iA = B.j.a(this.f1230b, Boolean.hashCode(this.a) * 31, 961);
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f1231c) + iA;
    }
}
