package p048s;

import E1.e;
import S0.h;
import p039o.U;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ x f6457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6459n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, int i2, int i3, d dVar) {
        super(2, dVar);
        this.f6457l = xVar;
        this.f6458m = i2;
        this.f6459n = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        u uVar = (u) l((U) obj, (d) obj2);
        m mVar = m.a;
        uVar.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new u(this.f6457l, this.f6458m, this.f6459n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        this.f6457l.i(this.f6458m, this.f6459n);
        return m.a;
    }
}
