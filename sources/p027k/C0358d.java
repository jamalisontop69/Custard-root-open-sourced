package p027k;

import E1.c;
import E1.e;
import E1.g;
import F1.k;
import J.C0114d;
import J.r;
import R.a;
import S1.b;
import V.o;
import p030l.k0;
import p050s1.f;
import p050s1.m;

/* JADX INFO: renamed from: k.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0358d extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5035i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f5036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ o f5037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f5040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f5041o;
    public final /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f5042q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0358d(k0 k0Var, c cVar, o oVar, H h2, I i2, e eVar, a aVar, int i3) {
        super(2);
        this.f5039m = k0Var;
        this.f5036j = cVar;
        this.f5037k = oVar;
        this.f5040n = h2;
        this.f5041o = i2;
        this.p = eVar;
        this.f5042q = aVar;
        this.f5038l = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f5035i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f5038l | 1);
                f fVar = (f) this.f5039m;
                a aVar = (a) ((g) this.f5042q);
                b.h(fVar, this.f5037k, this.f5036j, (V.c) this.f5041o, (String) this.p, (c) this.f5040n, aVar, (r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f5038l | 1);
                e eVar = (e) this.p;
                a aVar2 = (a) ((E1.f) this.f5042q);
                androidx.compose.animation.a.a((k0) this.f5039m, this.f5036j, this.f5037k, (H) this.f5040n, (I) this.f5041o, eVar, aVar2, (r) obj, iW2);
                break;
        }
        return m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0358d(f fVar, o oVar, c cVar, V.c cVar2, String str, c cVar3, a aVar, int i2) {
        super(2);
        this.f5039m = fVar;
        this.f5037k = oVar;
        this.f5036j = cVar;
        this.f5041o = cVar2;
        this.p = str;
        this.f5040n = cVar3;
        this.f5042q = aVar;
        this.f5038l = i2;
    }
}
