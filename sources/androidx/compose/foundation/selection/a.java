package androidx.compose.foundation.selection;

import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import V.l;
import V.o;
import androidx.compose.foundation.d;
import p033m.P;
import p033m.V;
import p044q.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0.f f4108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.a f4109l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z2, boolean z3, A0.f fVar, E1.a aVar) {
        super(3);
        this.f4106i = z2;
        this.f4107j = z3;
        this.f4108k = fVar;
        this.f4109l = aVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        j jVar;
        o oVarG;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(-2124609672);
        P p = (P) rVar.l(d.a);
        boolean z2 = p instanceof V;
        if (z2) {
            rVar.U(-1412264498);
            rVar.r(false);
            jVar = null;
        } else {
            rVar.U(-1412156525);
            Object objK = rVar.K();
            if (objK == C0132m.a) {
                objK = new j();
                rVar.e0(objK);
            }
            jVar = (j) objK;
            rVar.r(false);
        }
        j jVar2 = jVar;
        l lVar = l.f3043b;
        boolean z3 = this.f4106i;
        boolean z4 = this.f4107j;
        A0.f fVar = this.f4108k;
        E1.a aVar = this.f4109l;
        if (z2) {
            oVarG = new SelectableElement(z3, jVar2, (V) p, z4, fVar, aVar);
        } else if (p == null) {
            oVarG = new SelectableElement(z3, jVar2, null, z4, fVar, aVar);
        } else {
            oVarG = jVar2 != null ? d.a(lVar, jVar2, p).g(new SelectableElement(z3, jVar2, null, z4, fVar, aVar)) : V.a.b(lVar, new b(p, z3, z4, fVar, aVar));
        }
        rVar.r(false);
        return oVarG;
    }
}
