package p033m;

import E1.a;
import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import V.l;
import V.o;
import androidx.compose.foundation.d;
import p044q.j;

/* JADX INFO: renamed from: m.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0417u extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f5560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f5561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0.f f5562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f5563l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0417u(boolean z2, String str, A0.f fVar, a aVar) {
        super(3);
        this.f5560i = z2;
        this.f5561j = str;
        this.f5562k = fVar;
        this.f5563l = aVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        j jVar;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(-756081143);
        P p = (P) rVar.l(d.a);
        if (p instanceof V) {
            rVar.U(617140216);
            rVar.r(false);
            jVar = null;
        } else {
            rVar.U(617248189);
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = new j();
                rVar.e0(objK);
            }
            jVar = (j) objK;
            rVar.r(false);
        }
        j jVar2 = jVar;
        o oVarB = androidx.compose.foundation.a.b(l.f3043b, jVar2, p, this.f5560i, this.f5561j, this.f5562k, this.f5563l);
        rVar.r(false);
        return oVarB;
    }
}
