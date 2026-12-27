package p045r;

import O0.b;

/* JADX INFO: renamed from: r.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0481d implements InterfaceC0485h {
    public final /* synthetic */ int a = 1;

    @Override // p045r.InterfaceC0485h
    public final void b(b bVar, int i2, int[] iArr, int[] iArr2) {
        switch (this.a) {
            case 0:
                AbstractC0488k.c(i2, iArr, iArr2, false);
                break;
            default:
                AbstractC0488k.b(iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
