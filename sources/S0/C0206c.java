package S0;

import A.C0007h;
import p030l.G;
import p030l.H;
import p030l.c0;
import p066y.T;

/* JADX INFO: renamed from: S0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0206c extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2766m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0206c(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        super(0);
        this.f2762i = i2;
        this.f2763j = obj;
        this.f2764k = obj2;
        this.f2765l = obj3;
        this.f2766m = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    @Override // E1.a
    public final Object b() {
        P1.r rVarI;
        switch (this.f2762i) {
            case 0:
                ((x) this.f2763j).h((E1.a) this.f2764k, (v) this.f2765l, (O0.k) this.f2766m);
                return p050s1.m.a;
            case 1:
                H h2 = (H) this.f2764k;
                if (!F1.j.a(this.f2763j, h2.f5109h)) {
                    Object obj = this.f2763j;
                    h2.f5109h = obj;
                    Object obj2 = this.f2765l;
                    h2.f5110i = obj2;
                    h2.f5113l = new c0((G) this.f2766m, h2.f5111j, obj, obj2, null);
                    h2.p.f5122b.setValue(Boolean.TRUE);
                    h2.f5114m = false;
                    h2.f5115n = true;
                } else if (!F1.j.a(this.f2765l, h2.f5110i)) {
                    Object obj3 = this.f2763j;
                    h2.f5109h = obj3;
                    Object obj4 = this.f2765l;
                    h2.f5110i = obj4;
                    h2.f5113l = new c0((G) this.f2766m, h2.f5111j, obj3, obj4, null);
                    h2.p.f5122b.setValue(Boolean.TRUE);
                    h2.f5114m = false;
                    h2.f5115n = true;
                }
                return p050s1.m.a;
            default:
                if (!((T) this.f2763j).b()) {
                    ((p000a0.p) this.f2764k).a(p000a0.i.f3947m);
                }
                I0.m mVar = (I0.m) this.f2765l;
                if (!I0.p.a(mVar.f1701d, 7) && !I0.p.a(mVar.f1701d, 8) && (rVarI = ((C0007h) this.f2766m).i()) != null) {
                    ((P1.w) rVarI).e(p050s1.m.a);
                }
                return Boolean.TRUE;
        }
    }
}
