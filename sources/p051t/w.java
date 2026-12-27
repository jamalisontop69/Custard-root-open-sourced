package p051t;

import E1.e;
import S0.h;
import p039o.U;
import p048s.q;
import p050s1.m;
import p052t0.D;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class w extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ x f6613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6615n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, int i2, int i3, d dVar) {
        super(2, dVar);
        this.f6613l = xVar;
        this.f6614m = i2;
        this.f6615n = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        w wVar = (w) l((U) obj, (d) obj2);
        m mVar = m.a;
        wVar.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new w(this.f6613l, this.f6614m, this.f6615n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        x xVar = this.f6613l;
        q qVar = xVar.f6617b;
        int iG = qVar.f6444b.g();
        int i2 = this.f6615n;
        int i3 = this.f6614m;
        if (iG != i3 || qVar.f6445c.g() != i2) {
            xVar.f6626k.e();
        }
        qVar.c(i3, i2);
        qVar.f6447e = null;
        D d2 = xVar.f6623h;
        if (d2 != null) {
            d2.l();
        }
        return m.a;
    }
}
