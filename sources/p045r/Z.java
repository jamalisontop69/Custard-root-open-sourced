package p045r;

import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6189i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(int i2, int i3) {
        super(i2);
        this.f6189i = i3;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        J.Z z2 = C0132m.a;
        switch (this.f6189i) {
            case 0:
                r rVar = (r) obj2;
                ((Number) obj3).intValue();
                rVar.U(359872873);
                WeakHashMap weakHashMap = W.f6169u;
                W wE = C0479b.e(rVar);
                boolean zG = rVar.g(wE);
                Object objK = rVar.K();
                if (zG || objK == z2) {
                    objK = new E(wE.f6171c);
                    rVar.e0(objK);
                }
                E e2 = (E) objK;
                rVar.r(false);
                return e2;
            default:
                r rVar2 = (r) obj2;
                ((Number) obj3).intValue();
                rVar2.U(359872873);
                WeakHashMap weakHashMap2 = W.f6169u;
                W wE2 = C0479b.e(rVar2);
                boolean zG2 = rVar2.g(wE2);
                Object objK2 = rVar2.K();
                if (zG2 || objK2 == z2) {
                    objK2 = new E(wE2.f6175g);
                    rVar2.e0(objK2);
                }
                E e3 = (E) objK2;
                rVar2.r(false);
                return e3;
        }
    }
}
