package p036n;

import C.C0034x;
import E1.a;
import E1.e;
import E1.f;
import F1.k;
import J.C0114d;
import J.r;
import V.o;
import p050s1.c;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5619i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f5620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ o f5621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f5622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f5623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f5624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f5625o;
    public final /* synthetic */ c p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, boolean z2, c cVar, o oVar, f fVar, a aVar, int i2) {
        super(2);
        this.f5624n = str;
        this.f5620j = z2;
        this.f5625o = cVar;
        this.f5621k = oVar;
        this.p = fVar;
        this.f5622l = aVar;
        this.f5623m = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) throws Throwable {
        switch (this.f5619i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f5623m | 1);
                C0034x c0034x = (C0034x) ((E1.c) this.f5625o);
                R.a aVar = (R.a) ((e) this.p);
                S1.a.d((o) this.f5624n, this.f5622l, c0034x, this.f5621k, this.f5620j, aVar, (r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f5623m | 1);
                c cVar = (c) this.f5625o;
                o oVar = this.f5621k;
                p.b((String) this.f5624n, this.f5620j, cVar, oVar, (f) this.p, this.f5622l, (r) obj, iW2);
                break;
        }
        return m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar, a aVar, C0034x c0034x, o oVar2, boolean z2, R.a aVar2, int i2) {
        super(2);
        this.f5624n = oVar;
        this.f5622l = aVar;
        this.f5625o = c0034x;
        this.f5621k = oVar2;
        this.f5620j = z2;
        this.p = aVar2;
        this.f5623m = i2;
    }
}
