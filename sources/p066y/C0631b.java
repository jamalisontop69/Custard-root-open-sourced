package p066y;

import A0.i;
import C.E;
import C.F;
import E1.c;
import F1.k;
import G.J0;
import K1.j;
import p003b0.f;
import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.C0311m;
import p050s1.m;

/* JADX INFO: renamed from: y.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0631b extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f7625j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0631b(long j2, int i2) {
        super(1);
        this.f7624i = i2;
        this.f7625j = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7624i) {
            case 0:
                Z.c cVar = (Z.c) obj;
                float fD = f.d(cVar.f3904h.c()) / 2.0f;
                C0304f c0304fX = j.x(cVar, fD);
                C0311m c0311m = C0311m.a;
                long j2 = this.f7625j;
                return cVar.a(new J0(fD, c0304fX, new C0310l(j2, 5, c0311m.a(j2, 5)), 3));
            default:
                ((i) obj).c(F.f278c, new E(G.f7519h, this.f7625j, 2, true));
                return m.a;
        }
    }
}
