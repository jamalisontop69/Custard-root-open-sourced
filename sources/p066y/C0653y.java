package p066y;

import A0.a;
import A0.h;
import A0.i;
import A0.s;
import C.X;
import C.Y;
import C.d0;
import C0.C0043g;
import C0.J;
import E1.c;
import F1.k;
import I0.G;
import I0.l;
import I0.m;
import I0.t;
import I0.z;
import J1.d;
import p000a0.p;
import p055u0.C0604m0;

/* JADX INFO: renamed from: y.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0653y extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ G f7843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f7844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f7845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f7847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ T f7848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f7849o;
    public final /* synthetic */ Y p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p f7850q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0653y(G g2, z zVar, boolean z2, boolean z3, m mVar, T t2, t tVar, Y y2, p pVar) {
        super(1);
        this.f7843i = g2;
        this.f7844j = zVar;
        this.f7845k = z2;
        this.f7846l = z3;
        this.f7847m = mVar;
        this.f7848n = t2;
        this.f7849o = tVar;
        this.p = y2;
        this.f7850q = pVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        i iVar = (i) obj;
        C0043g c0043g = this.f7843i.a;
        d[] dVarArr = s.a;
        A0.t tVar = A0.p.f176x;
        d[] dVarArr2 = s.a;
        d dVar = dVarArr2[16];
        tVar.a(iVar, c0043g);
        z zVar = this.f7844j;
        long j2 = zVar.f1717b;
        A0.t tVar2 = A0.p.f177y;
        d dVar2 = dVarArr2[17];
        tVar2.a(iVar, new J(j2));
        p050s1.m mVar = p050s1.m.a;
        boolean z2 = this.f7845k;
        if (!z2) {
            iVar.c(A0.p.f162i, mVar);
        }
        boolean z3 = this.f7846l;
        boolean z4 = z2 && !z3;
        A0.t tVar3 = A0.p.f153F;
        d dVar3 = dVarArr2[23];
        tVar3.a(iVar, Boolean.valueOf(z4));
        T t2 = this.f7848n;
        s.c(iVar, new C0647s(t2, 2));
        if (z4) {
            iVar.c(h.f108i, new a(null, new C0647s(t2, iVar)));
            iVar.c(h.f112m, new a(null, new C0652x(this.f7846l, this.f7845k, this.f7848n, iVar, this.f7844j)));
        }
        iVar.c(h.f107h, new a(null, new p036n.i(this.f7849o, this.f7845k, this.f7844j, this.p, this.f7848n, 1)));
        m mVar2 = this.f7847m;
        int i2 = mVar2.f1702e;
        d0 d0Var = new d0(t2, 15, mVar2);
        iVar.c(A0.p.f178z, new l(i2));
        iVar.c(h.f113n, new a(null, d0Var));
        iVar.c(h.f101b, new a(null, new C0604m0(t2, this.f7850q, z3)));
        Y y2 = this.p;
        iVar.c(h.f102c, new a(null, new X(y2, 5)));
        if (!J.b(zVar.f1717b)) {
            iVar.c(h.f114o, new a(null, new X(y2, 6)));
            if (z2 && !z3) {
                iVar.c(h.p, new a(null, new X(y2, 7)));
            }
        }
        if (z2 && !z3) {
            iVar.c(h.f115q, new a(null, new X(y2, 4)));
        }
        return mVar;
    }
}
