package p033m;

import A.I;
import A.z;
import E1.e;
import J.C0114d;
import J.C0129k0;
import S.o;
import p039o.C0461q;
import p039o.InterfaceC0456n0;
import p044q.j;
import p050s1.m;
import p062w1.d;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements InterfaceC0456n0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f5519i;
    public final C0129k0 a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5523e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0129k0 f5520b = C0114d.L(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f5521c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0129k0 f5522d = C0114d.L(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0461q f5524f = new C0461q(new I(this, 21));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J.I f5525g = C0114d.D(new m0(this, 1));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J.I f5526h = C0114d.D(new m0(this, 0));

    static {
        l0 l0Var = l0.f5508i;
        C0414q c0414q = C0414q.f5545n;
        z zVar = o.a;
        f5519i = new z(l0Var, 8, c0414q);
    }

    public n0(int i2) {
        this.a = C0114d.L(i2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean a() {
        return ((Boolean) this.f5525g.getValue()).booleanValue();
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean b() {
        return this.f5524f.b();
    }

    @Override // p039o.InterfaceC0456n0
    public final Object c(a0 a0Var, e eVar, d dVar) {
        Object objC = this.f5524f.c(a0Var, eVar, dVar);
        return objC == a.f7495h ? objC : m.a;
    }

    @Override // p039o.InterfaceC0456n0
    public final float d(float f2) {
        return this.f5524f.d(f2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean e() {
        return ((Boolean) this.f5526h.getValue()).booleanValue();
    }

    public final int f() {
        return this.a.g();
    }
}
