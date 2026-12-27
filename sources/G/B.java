package G;

import p006c0.C0316s;
import p006c0.InterfaceC0317t;
import p052t0.AbstractC0534f;

/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC0317t {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f814b;

    public /* synthetic */ B(Object obj, int i2) {
        this.a = i2;
        this.f814b = obj;
    }

    @Override // p006c0.InterfaceC0317t
    public final long a() {
        switch (this.a) {
            case 0:
                D d2 = (D) this.f814b;
                long jA = d2.f860z.a();
                if (jA != 16) {
                    return jA;
                }
                o0 o0Var = (o0) AbstractC0534f.i(d2, q0.f1222b);
                if (o0Var != null) {
                    long j2 = o0Var.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((C0316s) AbstractC0534f.i(d2, A.a)).a;
            default:
                return ((r0) this.f814b).f1231c;
        }
    }
}
