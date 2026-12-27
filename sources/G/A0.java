package G;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f806i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ V.o f807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z0 f810m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ E1.e f811n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p044q.j f812o;
    public final /* synthetic */ int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f813q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(V.o oVar, boolean z2, boolean z3, z0 z0Var, E1.e eVar, p044q.j jVar, p006c0.N n2, int i2) {
        super(2);
        this.f807j = oVar;
        this.f808k = z2;
        this.f809l = z3;
        this.f810m = z0Var;
        this.f811n = eVar;
        this.f812o = jVar;
        this.f813q = n2;
        this.p = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f806i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.p | 1);
                E1.e eVar = this.f811n;
                boolean z2 = this.f809l;
                androidx.compose.material3.a.a(this.f808k, (E1.c) this.f813q, this.f807j, eVar, z2, this.f810m, this.f812o, (J.r) obj, iW);
                break;
            default:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.p | 1);
                E1.e eVar2 = this.f811n;
                p044q.j jVar = this.f812o;
                androidx.compose.material3.a.b(this.f807j, this.f808k, this.f809l, this.f810m, eVar2, jVar, (p006c0.N) this.f813q, (J.r) obj, iW2);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(boolean z2, E1.c cVar, V.o oVar, E1.e eVar, boolean z3, z0 z0Var, p044q.j jVar, int i2) {
        super(2);
        this.f808k = z2;
        this.f813q = cVar;
        this.f807j = oVar;
        this.f811n = eVar;
        this.f809l = z3;
        this.f810m = z0Var;
        this.f812o = jVar;
        this.p = i2;
    }
}
