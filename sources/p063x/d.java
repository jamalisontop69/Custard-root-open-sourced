package p063x;

import F1.j;
import O0.b;
import O0.k;
import S0.h;
import p003b0.e;
import p003b0.f;
import p006c0.D;
import p006c0.E;
import p006c0.F;
import p006c0.N;

/* JADX INFO: loaded from: classes.dex */
public final class d implements N {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f7490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f7491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f7492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f7493k;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f7490h = aVar;
        this.f7491i = aVar2;
        this.f7492j = aVar3;
        this.f7493k = aVar4;
    }

    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i2) {
        a aVar = bVar;
        if ((i2 & 1) != 0) {
            aVar = dVar.f7490h;
        }
        a aVar2 = dVar.f7491i;
        a aVar3 = bVar2;
        if ((i2 & 4) != 0) {
            aVar3 = dVar.f7492j;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, bVar3);
    }

    @Override // p006c0.N
    public final F c(long j2, k kVar, b bVar) {
        float fA = this.f7490h.a(j2, bVar);
        float fA2 = this.f7491i.a(j2, bVar);
        float fA3 = this.f7492j.a(j2, bVar);
        float fA4 = this.f7493k.a(j2, bVar);
        float fC = f.c(j2);
        float f2 = fA + fA4;
        if (f2 > fC) {
            float f3 = fC / f2;
            fA *= f3;
            fA4 *= f3;
        }
        float f4 = fA2 + fA3;
        if (f4 > fC) {
            float f5 = fC / f4;
            fA2 *= f5;
            fA3 *= f5;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new D(h.g(0L, j2));
        }
        p003b0.d dVarG = h.g(0L, j2);
        k kVar2 = k.f2388h;
        float f6 = kVar == kVar2 ? fA : fA2;
        long jM = S1.b.m(f6, f6);
        if (kVar == kVar2) {
            fA = fA2;
        }
        long jM2 = S1.b.m(fA, fA);
        float f7 = kVar == kVar2 ? fA3 : fA4;
        long jM3 = S1.b.m(f7, f7);
        if (kVar != kVar2) {
            fA4 = fA3;
        }
        return new E(new e(dVarG.a, dVarG.f4366b, dVarG.f4367c, dVarG.f4368d, jM, jM2, jM3, S1.b.m(fA4, fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!j.a(this.f7490h, dVar.f7490h)) {
            return false;
        }
        if (!j.a(this.f7491i, dVar.f7491i)) {
            return false;
        }
        if (j.a(this.f7492j, dVar.f7492j)) {
            return j.a(this.f7493k, dVar.f7493k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7493k.hashCode() + ((this.f7492j.hashCode() + ((this.f7491i.hashCode() + (this.f7490h.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f7490h + ", topEnd = " + this.f7491i + ", bottomEnd = " + this.f7492j + ", bottomStart = " + this.f7493k + ')';
    }
}
