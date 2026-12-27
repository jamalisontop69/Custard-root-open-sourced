package C;

import J.C0114d;

/* JADX INFO: renamed from: C.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0018g extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f386i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f387j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f388k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f389l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f390m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0018g(V.o oVar, E1.a aVar, boolean z2, int i2) {
        super(2);
        this.f389l = oVar;
        this.f390m = aVar;
        this.f387j = z2;
        this.f388k = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = this.f386i;
        J.r rVar = (J.r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                int iW = C0114d.W(this.f388k | 1);
                K1.j.f((V.o) this.f389l, (E1.a) this.f390m, this.f387j, rVar, iW);
                break;
            default:
                int iW2 = C0114d.W(this.f388k | 1);
                p031l0.c.d(this.f387j, (N0.h) this.f389l, (Y) this.f390m, rVar, iW2);
                break;
        }
        return p050s1.m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0018g(boolean z2, N0.h hVar, Y y2, int i2) {
        super(2);
        this.f387j = z2;
        this.f389l = hVar;
        this.f390m = y2;
        this.f388k = i2;
    }
}
