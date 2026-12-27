package p033m;

import E1.c;
import F1.k;
import I0.n;
import p003b0.a;
import p003b0.f;
import p006c0.AbstractC0313o;
import p010e0.b;
import p010e0.d;
import p010e0.h;
import p050s1.m;
import p052t0.F;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f5547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC0313o f5548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f5549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f5550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f5551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f5552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f5553o;
    public final /* synthetic */ h p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z2, AbstractC0313o abstractC0313o, long j2, float f2, float f3, long j3, long j4, h hVar) {
        super(1);
        this.f5547i = z2;
        this.f5548j = abstractC0313o;
        this.f5549k = j2;
        this.f5550l = f2;
        this.f5551m = f3;
        this.f5552n = j3;
        this.f5553o = j4;
        this.p = hVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        F f2 = (F) obj;
        f2.a();
        if (this.f5547i) {
            d.n0(f2, this.f5548j, 0L, 0L, this.f5549k, null, 246);
        } else {
            long j2 = this.f5549k;
            float fB = a.b(j2);
            float f3 = this.f5550l;
            if (fB < f3) {
                float f4 = this.f5551m;
                b bVar = f2.f6678h;
                float fD = f.d(bVar.c());
                float f5 = this.f5551m;
                float f6 = fD - f5;
                float fB2 = f.b(bVar.c()) - f5;
                AbstractC0313o abstractC0313o = this.f5548j;
                long j3 = this.f5549k;
                n nVar = bVar.f4586i;
                long jH = nVar.h();
                nVar.d().k();
                try {
                    ((n) ((A.F) nVar.a).f23i).d().p(f4, f4, f6, fB2, 0);
                    d.n0(f2, abstractC0313o, 0L, 0L, j3, null, 246);
                } finally {
                    nVar.d().c();
                    nVar.p(jH);
                }
            } else {
                d.n0(f2, this.f5548j, this.f5552n, this.f5553o, S0.h.Q(f3, j2), this.p, 208);
            }
        }
        return m.a;
    }
}
