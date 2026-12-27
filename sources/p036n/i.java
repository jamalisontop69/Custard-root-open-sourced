package p036n;

import C.Y;
import C0.C0043g;
import C0.J;
import E1.a;
import E1.e;
import E1.f;
import F1.k;
import I0.t;
import I0.z;
import J.r;
import V.o;
import p050s1.m;
import p066y.H;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f5640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f5642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f5644n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Object obj, boolean z2, Object obj2, Object obj3, Object obj4, int i2) {
        super(3);
        this.f5639i = i2;
        this.f5641k = obj;
        this.f5640j = z2;
        this.f5642l = obj2;
        this.f5643m = obj3;
        this.f5644n = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) throws Throwable {
        Object obj4 = this.f5644n;
        boolean z2 = true;
        Object obj5 = this.f5643m;
        Object obj6 = this.f5642l;
        Object obj7 = this.f5641k;
        switch (this.f5639i) {
            case 0:
                c cVar = (c) obj;
                r rVar = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= rVar.g(cVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && rVar.A()) {
                    rVar.P();
                } else {
                    String str = (String) ((e) obj7).i(rVar, 0);
                    if (!(true ^ L1.i.g0(str))) {
                        throw new IllegalStateException("Label must not be blank".toString());
                    }
                    p.b(str, this.f5640j, cVar, (o) obj6, (f) obj5, (a) obj4, rVar, (iIntValue << 6) & 896);
                }
                return m.a;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                t tVar = (t) obj7;
                if (!zBooleanValue) {
                    iIntValue2 = tVar.b(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = tVar.b(iIntValue3);
                }
                if (this.f5640j) {
                    z zVar = (z) obj6;
                    long j2 = zVar.f1717b;
                    int i2 = J.f524c;
                    if (iIntValue2 == ((int) (j2 >> 32)) && iIntValue3 == ((int) (j2 & 4294967295L))) {
                        z2 = false;
                    } else {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        H h2 = H.f7523h;
                        Y y2 = (Y) obj5;
                        if (iMin >= 0) {
                            int iMax = Math.max(iIntValue2, iIntValue3);
                            C0043g c0043g = zVar.a;
                            if (iMax <= c0043g.a.length()) {
                                if (zBooleanValue || iIntValue2 == iIntValue3) {
                                    y2.u(false);
                                    y2.r(h2);
                                } else {
                                    y2.h(true);
                                }
                                ((T) obj4).f7568t.k(new z(c0043g, H1.a.c(iIntValue2, iIntValue3), (J) null));
                            }
                        }
                        y2.u(false);
                        y2.r(h2);
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
        }
    }
}
