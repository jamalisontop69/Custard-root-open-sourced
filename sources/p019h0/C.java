package p019h0;

import A.I;
import E1.c;
import p010e0.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public c a;

    public abstract void a(d dVar);

    public c b() {
        return this.a;
    }

    public final void c() {
        c cVarB = b();
        if (cVarB != null) {
            cVarB.k(this);
        }
    }

    public void d(I i2) {
        this.a = i2;
    }
}
