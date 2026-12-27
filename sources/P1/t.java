package P1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements I, InterfaceC0196e, Q1.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I f2512h;

    public t(K k2) {
        this.f2512h = k2;
    }

    @Override // P1.InterfaceC0196e
    public final Object g(InterfaceC0197f interfaceC0197f, p062w1.d dVar) {
        return this.f2512h.g(interfaceC0197f, dVar);
    }

    @Override // P1.I
    public final Object getValue() {
        return this.f2512h.getValue();
    }

    @Override // Q1.p
    public final InterfaceC0196e k(p062w1.i iVar, int i2, O1.a aVar) {
        if (((i2 < 0 || i2 >= 2) && i2 != -2) || aVar != O1.a.f2394i) {
            return ((i2 == 0 || i2 == -3) && aVar == O1.a.f2393h) ? this : new Q1.i(this, iVar, i2, aVar);
        }
        return this;
    }
}
