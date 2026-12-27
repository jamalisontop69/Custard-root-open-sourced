package p030l;

import E1.c;
import F1.j;
import F1.k;
import F1.u;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f5167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f5168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0381i f5169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0386n f5170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f5171m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(u uVar, float f2, InterfaceC0381i interfaceC0381i, C0386n c0386n, c cVar) {
        super(1);
        this.f5167i = uVar;
        this.f5168j = f2;
        this.f5169k = interfaceC0381i;
        this.f5170l = c0386n;
        this.f5171m = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f5167i.f805h;
        j.b(obj2);
        AbstractC0377e.i((C0384l) obj2, jLongValue, this.f5168j, this.f5169k, this.f5170l, this.f5171m);
        return m.a;
    }
}
