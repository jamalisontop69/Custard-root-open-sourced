package androidx.compose.foundation.selection;

import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import V.l;
import V.o;
import androidx.compose.foundation.d;
import p033m.P;
import p044q.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f4110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f4112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A0.f f4113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.a f4114m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(P p, boolean z2, boolean z3, A0.f fVar, E1.a aVar) {
        super(3);
        this.f4110i = p;
        this.f4111j = z2;
        this.f4112k = z3;
        this.f4113l = fVar;
        this.f4114m = aVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.U(-1525724089);
        Object objK = rVar.K();
        if (objK == C0132m.a) {
            objK = new j();
            rVar.e0(objK);
        }
        j jVar = (j) objK;
        o oVarG = d.a(l.f3043b, jVar, this.f4110i).g(new SelectableElement(this.f4111j, jVar, null, this.f4112k, this.f4113l, this.f4114m));
        rVar.r(false);
        return oVarG;
    }
}
