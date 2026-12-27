package G;

import p006c0.C0316s;
import p006c0.InterfaceC0317t;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0 implements InterfaceC0317t, F1.f {
    public final /* synthetic */ E1.a a;

    public C0(Q q2) {
        this.a = q2;
    }

    @Override // p006c0.InterfaceC0317t
    public final /* synthetic */ long a() {
        return ((C0316s) this.a.b()).a;
    }

    @Override // F1.f
    public final p050s1.c b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC0317t) || !(obj instanceof F1.f)) {
            return false;
        }
        return F1.j.a(this.a, ((F1.f) obj).b());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
