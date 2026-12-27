package Y1;

import J.C0135n0;
import J.InterfaceC0119f0;

/* JADX INFO: renamed from: Y1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0232e implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3590j;

    public /* synthetic */ C0232e(int i2, Object obj, boolean z2) {
        this.f3588h = i2;
        this.f3589i = z2;
        this.f3590j = obj;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3588h) {
            case 0:
                ((InterfaceC0119f0) this.f3590j).setValue(Boolean.valueOf(this.f3589i));
                break;
            default:
                C0135n0 c0135n0 = AbstractC0264u0.f3813d;
                boolean z2 = this.f3589i;
                c0135n0.setValue(Boolean.valueOf(z2));
                AbstractC0264u0.c(false);
                if (z2) {
                    for (String str : L1.i.i0(L1.i.r0((String) this.f3590j).toString())) {
                        if (!L1.i.g0(str)) {
                            AbstractC0264u0.a(str, 1);
                        }
                    }
                    AbstractC0264u0.a("root live - type a command", 1);
                } else {
                    AbstractC0264u0.a("root not reachable - run root first", 2);
                }
                break;
        }
        return p050s1.m.a;
    }
}
