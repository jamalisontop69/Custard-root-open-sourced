package p048s;

import V.m;
import p039o.InterfaceC0456n0;
import p051t.x;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public final class s implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0456n0 f6451c;

    public /* synthetic */ s(InterfaceC0456n0 interfaceC0456n0, int i2) {
        this.f6450b = i2;
        this.f6451c = interfaceC0456n0;
    }

    public final void j(D d2) {
        switch (this.f6450b) {
            case 0:
                ((x) this.f6451c).f6474k = d2;
                break;
            default:
                ((x) this.f6451c).f6623h = d2;
                break;
        }
    }
}
