package p057v;

import E1.a;
import F1.h;
import F1.i;
import p046r0.r;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e extends h implements a {
    public final /* synthetic */ i p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f7452q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a f7453r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Z z2, a aVar) {
        super(0, i.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.p = iVar;
        this.f7452q = z2;
        this.f7453r = aVar;
    }

    @Override // E1.a
    public final Object b() {
        return i.I0(this.p, (Z) this.f7452q, this.f7453r);
    }
}
