package G;

import J.C0114d;
import p033m.C0416t;

/* JADX INFO: renamed from: G.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0095v extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.a f1254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V.o f1255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f1256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p006c0.N f1257m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0089o f1258n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0092s f1259o;
    public final /* synthetic */ C0416t p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p045r.J f1260q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p044q.j f1261r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ E1.f f1262s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f1263t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f1264u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0095v(E1.a aVar, V.o oVar, boolean z2, p006c0.N n2, C0089o c0089o, C0092s c0092s, C0416t c0416t, p045r.J j2, p044q.j jVar, R.a aVar2, int i2, int i3, int i4) {
        super(2);
        this.f1253i = i4;
        this.f1254j = aVar;
        this.f1255k = oVar;
        this.f1256l = z2;
        this.f1257m = n2;
        this.f1258n = c0089o;
        this.f1259o = c0092s;
        this.p = c0416t;
        this.f1260q = j2;
        this.f1261r = jVar;
        this.f1262s = aVar2;
        this.f1263t = i2;
        this.f1264u = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f1253i) {
            case 0:
                ((Number) obj2).intValue();
                int iW = C0114d.W(this.f1263t | 1);
                int i2 = this.f1264u;
                R.a aVar = (R.a) this.f1262s;
                p0.b(this.f1254j, this.f1255k, this.f1256l, this.f1257m, this.f1258n, this.f1259o, this.p, this.f1260q, this.f1261r, aVar, (J.r) obj, iW, i2);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iW2 = C0114d.W(this.f1263t | 1);
                int i3 = this.f1264u;
                R.a aVar2 = (R.a) this.f1262s;
                p0.e(this.f1254j, this.f1255k, this.f1256l, this.f1257m, this.f1258n, this.f1259o, this.p, this.f1260q, this.f1261r, aVar2, (J.r) obj, iW2, i3);
                break;
            default:
                ((Number) obj2).intValue();
                int iW3 = C0114d.W(this.f1263t | 1);
                int i4 = this.f1264u;
                R.a aVar3 = (R.a) this.f1262s;
                p0.f(this.f1254j, this.f1255k, this.f1256l, this.f1257m, this.f1258n, this.f1259o, this.p, this.f1260q, this.f1261r, aVar3, (J.r) obj, iW3, i4);
                break;
        }
        return p050s1.m.a;
    }
}
