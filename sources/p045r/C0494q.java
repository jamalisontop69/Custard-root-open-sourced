package p045r;

import E1.c;
import F1.j;
import F1.k;
import F1.s;
import java.util.List;
import p046r0.G;
import p046r0.J;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: renamed from: r.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0494q extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P[] f6229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f6230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f6231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ s f6232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ s f6233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f6234n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0494q(P[] pArr, List list, J j2, s sVar, s sVar2, r rVar) {
        super(1);
        this.f6229i = pArr;
        this.f6230j = list;
        this.f6231k = j2;
        this.f6232l = sVar;
        this.f6233m = sVar2;
        this.f6234n = rVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        O o2 = (O) obj;
        P[] pArr = this.f6229i;
        int length = pArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            P p = pArr[i3];
            j.c(p, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            AbstractC0492o.b(o2, p, (G) this.f6230j.get(i2), this.f6231k.getLayoutDirection(), this.f6232l.f803h, this.f6233m.f803h, this.f6234n.a);
            i3++;
            i2++;
        }
        return m.a;
    }
}
