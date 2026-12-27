package p019h0;

import A.F;
import A.y;
import I0.n;
import J.C0114d;
import J.C0129k0;
import J.C0135n0;
import J.Z;
import O0.k;
import p003b0.f;
import p006c0.C0310l;
import p010e0.d;
import p016g0.b;

/* JADX INFO: loaded from: classes.dex */
public final class I extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f4683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0135n0 f4684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f4685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0129k0 f4686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0310l f4688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4689k;

    public I(C0338c c0338c) {
        f fVar = new f(0L);
        Z z2 = Z.f1892m;
        this.f4683e = C0114d.M(fVar, z2);
        this.f4684f = C0114d.M(Boolean.FALSE, z2);
        E e2 = new E(c0338c);
        e2.f4666f = new y(this, 18);
        this.f4685g = e2;
        this.f4686h = C0114d.L(0);
        this.f4687i = 1.0f;
        this.f4689k = -1;
    }

    @Override // p016g0.b
    public final void a(float f2) {
        this.f4687i = f2;
    }

    @Override // p016g0.b
    public final void b(C0310l c0310l) {
        this.f4688j = c0310l;
    }

    @Override // p016g0.b
    public final long d() {
        return ((f) this.f4683e.getValue()).a;
    }

    @Override // p016g0.b
    public final void e(d dVar) {
        C0310l c0310l = this.f4688j;
        E e2 = this.f4685g;
        if (c0310l == null) {
            c0310l = (C0310l) e2.f4667g.getValue();
        }
        if (((Boolean) this.f4684f.getValue()).booleanValue() && dVar.getLayoutDirection() == k.f2389i) {
            long jP = dVar.P();
            n nVarB = dVar.B();
            long jH = nVarB.h();
            nVarB.d().k();
            try {
                ((F) nVarB.a).B(-1.0f, 1.0f, jP);
                e2.e(dVar, this.f4687i, c0310l);
                nVarB.d().c();
                nVarB.p(jH);
            } catch (Throwable th) {
                nVarB.d().c();
                nVarB.p(jH);
                throw th;
            }
        } else {
            e2.e(dVar, this.f4687i, c0310l);
        }
        this.f4689k = this.f4686h.g();
    }
}
