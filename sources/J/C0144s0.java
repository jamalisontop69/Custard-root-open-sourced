package J;

import M1.InterfaceC0190y;

/* JADX INFO: renamed from: J.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0144s0 implements InterfaceC0119f0, InterfaceC0190y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p062w1.i f1989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f1990i;

    public C0144s0(InterfaceC0119f0 interfaceC0119f0, p062w1.i iVar) {
        this.f1989h = iVar;
        this.f1990i = interfaceC0119f0;
    }

    @Override // J.W0
    public final Object getValue() {
        return this.f1990i.getValue();
    }

    @Override // J.InterfaceC0119f0
    public final void setValue(Object obj) {
        this.f1990i.setValue(obj);
    }

    @Override // M1.InterfaceC0190y
    public final p062w1.i z() {
        return this.f1989h;
    }
}
