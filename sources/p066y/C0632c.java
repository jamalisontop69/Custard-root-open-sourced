package p066y;

import C.h0;
import C.i0;
import E1.c;
import E1.e;
import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import V.l;
import V.o;
import androidx.compose.ui.draw.a;
import p050s1.m;

/* JADX INFO: renamed from: y.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0632c extends k implements f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0632c f7626j = new C0632c(3, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0632c f7627k = new C0632c(3, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7628i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0632c(int i2, int i3) {
        super(i2);
        this.f7628i = i3;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        switch (this.f7628i) {
            case 0:
                o oVar = (o) obj;
                r rVar = (r) obj2;
                ((Number) obj3).intValue();
                rVar.U(-2126899193);
                long j2 = ((h0) rVar.l(i0.a)).a;
                l lVar = l.f3043b;
                boolean zF = rVar.f(j2);
                Object objK = rVar.K();
                if (zF || objK == C0132m.a) {
                    objK = new C0631b(j2, 0);
                    rVar.e0(objK);
                }
                o oVarG = oVar.g(a.b(lVar, (c) objK));
                rVar.r(false);
                return oVarG;
            default:
                e eVar = (e) obj;
                r rVar2 = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= rVar2.i(eVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && rVar2.A()) {
                    rVar2.P();
                } else {
                    eVar.i(rVar2, Integer.valueOf(iIntValue & 14));
                }
                return m.a;
        }
    }
}
