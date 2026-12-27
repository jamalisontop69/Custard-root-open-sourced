package B;

import p046r0.O;
import p046r0.P;

/* JADX INFO: loaded from: classes.dex */
public final class h extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f228j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(P p, int i2) {
        super(1);
        this.f227i = i2;
        this.f228j = p;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f227i) {
            case 0:
                O.d((O) obj, this.f228j, 0, 0);
                break;
            case 1:
                O.d((O) obj, this.f228j, 0, 0);
                break;
            case 2:
                O.f((O) obj, this.f228j, 0, 0);
                break;
            case 3:
                O.f((O) obj, this.f228j, 0, 0);
                break;
            case 4:
                O.d((O) obj, this.f228j, 0, 0);
                break;
            case 5:
                O.d((O) obj, this.f228j, 0, 0);
                break;
            case 6:
                O.f((O) obj, this.f228j, 0, 0);
                break;
            case 7:
                O o2 = (O) obj;
                O0.k kVarB = o2.b();
                O0.k kVar = O0.k.f2388h;
                P p = this.f228j;
                if (kVarB == kVar || o2.c() == 0) {
                    O.a(o2, p);
                    p.c0(O0.h.c(0L, p.f6278l), 0.0f, null);
                } else {
                    int i2 = (int) 0;
                    long jB = H1.a.b((o2.c() - p.f6274h) - i2, i2);
                    O.a(o2, p);
                    p.c0(O0.h.c(jB, p.f6278l), 0.0f, null);
                }
                break;
            case 8:
                O.f((O) obj, this.f228j, 0, 0);
                break;
            case 9:
                O.f((O) obj, this.f228j, 0, 0);
                break;
            case 10:
                O.g((O) obj, this.f228j, 0, 0);
                break;
            default:
                O.f((O) obj, this.f228j, 0, 0);
                break;
        }
        return p050s1.m.a;
    }
}
