package p039o;

import p033m.h0;

/* JADX INFO: renamed from: o.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0460p0 implements U {
    public final /* synthetic */ C0469u0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0463r0 f6042b;

    public C0460p0(C0469u0 c0469u0, C0463r0 c0463r0) {
        this.a = c0469u0;
        this.f6042b = c0463r0;
    }

    @Override // p039o.U
    public final float a(float f2) {
        C0469u0 c0469u0 = this.a;
        long jD = c0469u0.d(c0469u0.g(f2));
        C0469u0 c0469u1 = this.f6042b.a;
        c0469u1.f6068g = 2;
        h0 h0Var = c0469u1.f6063b;
        return c0469u0.c(c0469u0.f((h0Var == null || !(c0469u1.a.a() || c0469u1.a.e())) ? C0469u0.a(c0469u1, c0469u1.f6069h, jD, 2) : h0Var.b(jD, c0469u1.f6068g, c0469u1.f6071j)));
    }
}
