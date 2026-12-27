package K0;

import p006c0.AbstractC0313o;
import p006c0.L;
import p050s1.m;
import p052t0.K;
import p052t0.N;

/* JADX INFO: loaded from: classes.dex */
public final class e extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f2118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2119k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i2, long j2, Object obj) {
        super(0);
        this.f2117i = i2;
        this.f2119k = obj;
        this.f2118j = j2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f2117i) {
            case 0:
                return ((L) ((AbstractC0313o) this.f2119k)).b(this.f2118j);
            default:
                N nO0 = ((K) this.f2119k).a().O0();
                F1.j.b(nO0);
                nO0.e(this.f2118j);
                return m.a;
        }
    }
}
