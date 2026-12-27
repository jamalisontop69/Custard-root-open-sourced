package C;

import J.C0114d;
import p055u0.AbstractC0596i0;
import p055u0.M0;

/* JADX INFO: renamed from: C.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0015d extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ M0 f363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ V.o f366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0025n f367m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0015d(M0 m2, long j2, boolean z2, V.o oVar, InterfaceC0025n interfaceC0025n) {
        super(2);
        this.f363i = m2;
        this.f364j = j2;
        this.f365k = z2;
        this.f366l = oVar;
        this.f367m = interfaceC0025n;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        J.r rVar = (J.r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
            rVar.P();
        } else {
            C0114d.a(AbstractC0596i0.f7274q.a(this.f363i), R.f.b(-1426434671, new C0014c(this.f364j, this.f365k, this.f366l, this.f367m), rVar), rVar, 56);
        }
        return p050s1.m.a;
    }
}
