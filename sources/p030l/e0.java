package p030l;

import E1.c;
import J.C0114d;
import J.C0135n0;
import J.Z;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public final o0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0135n0 f5229b = C0114d.M(null, Z.f1892m);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f5230c;

    public e0(k0 k0Var, o0 o0Var, String str) {
        this.f5230c = k0Var;
        this.a = o0Var;
    }

    public final d0 a(c cVar, c cVar2) {
        C0135n0 c0135n0 = this.f5229b;
        d0 d0Var = (d0) c0135n0.getValue();
        k0 k0Var = this.f5230c;
        if (d0Var == null) {
            Object objK = cVar2.k(k0Var.c());
            Object objK2 = cVar2.k(k0Var.c());
            o0 o0Var = this.a;
            AbstractC0390s abstractC0390s = (AbstractC0390s) o0Var.a.k(objK2);
            abstractC0390s.d();
            h0 h0Var = new h0(k0Var, objK, abstractC0390s, o0Var);
            d0Var = new d0(this, h0Var, cVar, cVar2);
            c0135n0.setValue(d0Var);
            k0Var.f5266i.add(h0Var);
        }
        d0Var.f5220j = cVar2;
        d0Var.f5219i = cVar;
        d0Var.a(k0Var.f());
        return d0Var;
    }
}
