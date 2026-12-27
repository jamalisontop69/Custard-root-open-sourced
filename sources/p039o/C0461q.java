package p039o;

import E1.c;
import E1.e;
import J.C0114d;
import J.C0135n0;
import J.Z;
import M1.A;
import p033m.a0;
import p033m.d0;
import p050s1.m;
import p062w1.d;
import p065x1.a;

/* JADX INFO: renamed from: o.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0461q implements InterfaceC0456n0 {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0459p f6043b = new C0459p(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f6044c = new d0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0135n0 f6045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f6046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f6047f;

    public C0461q(c cVar) {
        this.a = cVar;
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f6045d = C0114d.M(bool, z2);
        this.f6046e = C0114d.M(bool, z2);
        this.f6047f = C0114d.M(bool, z2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean b() {
        return ((Boolean) this.f6045d.getValue()).booleanValue();
    }

    @Override // p039o.InterfaceC0456n0
    public final Object c(a0 a0Var, e eVar, d dVar) {
        Object objD = A.d(new C0457o(this, a0Var, eVar, null), dVar);
        return objD == a.f7495h ? objD : m.a;
    }

    @Override // p039o.InterfaceC0456n0
    public final float d(float f2) {
        return ((Number) this.a.k(Float.valueOf(f2))).floatValue();
    }
}
