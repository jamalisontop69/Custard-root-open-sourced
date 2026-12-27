package p036n;

import H1.a;
import O0.i;
import O0.k;
import S0.B;

/* JADX INFO: loaded from: classes.dex */
public final class h implements B {
    public final long a;

    public h(long j2) {
        this.a = j2;
    }

    @Override // S0.B
    public final long a(i iVar, long j2, k kVar, long j3) {
        int i2 = iVar.a;
        long j4 = this.a;
        return a.b(S0.h.k(i2 + ((int) (j4 >> 32)), (int) (j3 >> 32), (int) (j2 >> 32), kVar == k.f2388h), S0.h.k(iVar.f2385b + ((int) (j4 & 4294967295L)), (int) (j3 & 4294967295L), (int) (j2 & 4294967295L), true));
    }
}
