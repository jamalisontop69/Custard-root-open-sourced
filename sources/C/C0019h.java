package C;

import p006c0.C0304f;
import p006c0.C0310l;

/* JADX INFO: renamed from: C.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0019h extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.a f391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0304f f393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0310l f394l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0019h(E1.a aVar, boolean z2, C0304f c0304f, C0310l c0310l) {
        super(1);
        this.f391i = aVar;
        this.f392j = z2;
        this.f393k = c0304f;
        this.f394l = c0310l;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p052t0.F f2 = (p052t0.F) obj;
        f2.a();
        if (((Boolean) this.f391i.b()).booleanValue()) {
            boolean z2 = this.f392j;
            C0310l c0310l = this.f394l;
            C0304f c0304f = this.f393k;
            if (z2) {
                p010e0.b bVar = f2.f6678h;
                long jP = bVar.P();
                I0.n nVar = bVar.f4586i;
                long jH = nVar.h();
                nVar.d().k();
                try {
                    ((A.F) nVar.a).B(-1.0f, 1.0f, jP);
                    f2.y(c0304f, 0L, 1.0f, p010e0.g.a, c0310l, 3);
                } finally {
                    nVar.d().c();
                    nVar.p(jH);
                }
            } else {
                f2.y(c0304f, 0L, 1.0f, p010e0.g.a, c0310l, 3);
            }
        }
        return p050s1.m.a;
    }
}
