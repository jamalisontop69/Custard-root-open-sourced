package p066y;

import E1.e;
import J.C0114d;
import J.I;
import p033m.a0;
import p039o.InterfaceC0456n0;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements InterfaceC0456n0 {
    public final /* synthetic */ InterfaceC0456n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f7718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f7719c;

    public m0(InterfaceC0456n0 interfaceC0456n0, p0 p0Var) {
        this.a = interfaceC0456n0;
        this.f7718b = C0114d.D(new l0(p0Var, 1));
        this.f7719c = C0114d.D(new l0(p0Var, 0));
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean a() {
        return ((Boolean) this.f7718b.getValue()).booleanValue();
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean b() {
        return this.a.b();
    }

    @Override // p039o.InterfaceC0456n0
    public final Object c(a0 a0Var, e eVar, d dVar) {
        return this.a.c(a0Var, eVar, dVar);
    }

    @Override // p039o.InterfaceC0456n0
    public final float d(float f2) {
        return this.a.d(f2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean e() {
        return ((Boolean) this.f7719c.getValue()).booleanValue();
    }
}
