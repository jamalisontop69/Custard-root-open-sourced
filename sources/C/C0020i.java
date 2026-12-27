package C;

import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.C0311m;

/* JADX INFO: renamed from: C.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0020i extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.a f397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f398k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0020i(long j2, E1.a aVar, boolean z2) {
        super(1);
        this.f396i = j2;
        this.f397j = aVar;
        this.f398k = z2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        Z.c cVar = (Z.c) obj;
        C0304f c0304fX = K1.j.x(cVar, p003b0.f.d(cVar.f3904h.c()) / 2.0f);
        C0311m c0311m = C0311m.a;
        long j2 = this.f396i;
        return cVar.a(new C0019h(this.f397j, this.f398k, c0304fX, new C0310l(j2, 5, c0311m.a(j2, 5))));
    }
}
