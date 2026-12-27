package p054u;

import F1.u;
import p046r0.InterfaceC0508f;

/* JADX INFO: renamed from: u.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0569o implements InterfaceC0508f {
    public final /* synthetic */ C0570p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f7027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7028c;

    public C0569o(C0570p c0570p, u uVar, int i2) {
        this.a = c0570p;
        this.f7027b = uVar;
        this.f7028c = i2;
    }

    @Override // p046r0.InterfaceC0508f
    public final boolean a() {
        return this.a.j((C0567m) this.f7027b.f805h, this.f7028c);
    }
}
