package P1;

/* JADX INFO: loaded from: classes.dex */
public final class C implements B {
    public final /* synthetic */ int a;

    @Override // P1.B
    public final InterfaceC0196e a(Q1.y yVar) {
        switch (this.a) {
            case 0:
                return new N.e(1);
            default:
                return new A.F(new E(yVar, null), 9);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "SharingStarted.Eagerly";
            default:
                return "SharingStarted.Lazily";
        }
    }
}
