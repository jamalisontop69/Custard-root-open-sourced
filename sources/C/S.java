package C;

import J.C0114d;

/* JADX INFO: loaded from: classes.dex */
public final class S extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ V.o f307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ E1.e f308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f309l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(V.o oVar, E1.e eVar, int i2, int i3) {
        super(2);
        this.f306i = i3;
        this.f307j = oVar;
        this.f308k = eVar;
        this.f309l = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2 = this.f306i;
        J.r rVar = (J.r) obj;
        ((Number) obj2).intValue();
        switch (i2) {
            case 0:
                int iW = C0114d.W(this.f309l | 1);
                K1.j.h(this.f307j, (R.a) this.f308k, rVar, iW);
                break;
            case 1:
                int iW2 = C0114d.W(this.f309l | 1);
                S0.h.i(this.f307j, (R.a) this.f308k, rVar, iW2);
                break;
            default:
                p046r0.V.b(this.f307j, this.f308k, rVar, C0114d.W(this.f309l | 1));
                break;
        }
        return p050s1.m.a;
    }
}
