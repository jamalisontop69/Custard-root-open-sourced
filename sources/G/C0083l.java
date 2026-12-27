package G;

import C.C0034x;
import J.C0114d;

/* JADX INFO: renamed from: G.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0083l extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p050s1.c f1166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1170n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0083l(Object obj, Object obj2, Object obj3, E1.e eVar, int i2, int i3) {
        super(2);
        this.f1165i = i3;
        this.f1168l = obj;
        this.f1169m = obj2;
        this.f1170n = obj3;
        this.f1166j = eVar;
        this.f1167k = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1165i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f1167k | 1);
                V.o oVar = (V.o) this.f1169m;
                R.a aVar = (R.a) ((E1.e) this.f1166j);
                AbstractC0085m.d((E1.a) this.f1168l, oVar, (S0.v) this.f1170n, aVar, (J.r) obj, iW);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f1167k | 1);
                t0 t0Var = (t0) this.f1169m;
                R.a aVar2 = (R.a) ((E1.e) this.f1166j);
                N.a((C0096w) this.f1168l, t0Var, (M0) this.f1170n, aVar2, (J.r) obj, iW2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f1167k | 1);
                p036n.h hVar = (p036n.h) ((S0.B) this.f1170n);
                C0034x c0034x = (C0034x) ((E1.c) this.f1166j);
                p036n.p.c(hVar, (E1.a) this.f1168l, (V.o) this.f1169m, c0034x, (J.r) obj, iW3);
                break;
            default:
                ((Number) obj2).intValue();
                int iW4 = C0114d.W(this.f1167k | 1);
                V.o oVar2 = (V.o) this.f1169m;
                S1.b.q((J1.c) ((E1.a) this.f1168l), oVar2, (p054u.J) this.f1170n, (E1.e) this.f1166j, (J.r) obj, iW4);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083l(p036n.h hVar, E1.a aVar, V.o oVar, C0034x c0034x, int i2) {
        super(2);
        this.f1165i = 2;
        this.f1170n = hVar;
        this.f1168l = aVar;
        this.f1169m = oVar;
        this.f1166j = c0034x;
        this.f1167k = i2;
    }
}
