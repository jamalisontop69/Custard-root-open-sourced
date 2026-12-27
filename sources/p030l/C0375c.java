package p030l;

import E1.c;
import S0.h;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: l.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0375c extends i implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0376d f5199l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5200m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0375c(C0376d c0376d, Object obj, d dVar) {
        super(1, dVar);
        this.f5199l = c0376d;
        this.f5200m = obj;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        C0375c c0375c = new C0375c(this.f5199l, this.f5200m, (d) obj);
        m mVar = m.a;
        c0375c.o(mVar);
        return mVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        h.R(obj);
        C0376d c0376d = this.f5199l;
        C0376d.b(c0376d);
        Object objA = C0376d.a(c0376d, this.f5200m);
        c0376d.f5210c.f5279i.setValue(objA);
        c0376d.f5212e.setValue(objA);
        return m.a;
    }
}
