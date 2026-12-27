package p027k;

import E1.c;
import F1.k;
import K1.j;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: renamed from: k.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0368n extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0370p f5069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f5070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f5071k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0368n(C0370p c0370p, P p, long j2) {
        super(1);
        this.f5069i = c0370p;
        this.f5070j = p;
        this.f5071k = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        V.c cVar = this.f5069i.f5075b;
        P p = this.f5070j;
        O.e((O) obj, p, cVar.a(j.d(p.f6274h, p.f6275i), this.f5071k, O0.k.f2388h));
        return m.a;
    }
}
