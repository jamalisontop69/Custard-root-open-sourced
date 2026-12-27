package androidx.compose.foundation;

import E1.f;
import F1.k;
import J.C0132m;
import J.r;
import V.l;
import V.o;
import p033m.P;
import p044q.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f4024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f4026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A0.f f4027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.a f4028m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(P p, boolean z2, String str, A0.f fVar, E1.a aVar) {
        super(3);
        this.f4024i = p;
        this.f4025j = z2;
        this.f4026k = str;
        this.f4027l = fVar;
        this.f4028m = aVar;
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
        o oVarG = d.a(l.f3043b, jVar, this.f4024i).g(new ClickableElement(jVar, null, this.f4025j, this.f4026k, this.f4027l, this.f4028m));
        rVar.r(false);
        return oVarG;
    }
}
