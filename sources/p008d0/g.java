package p008d0;

import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f4531d;

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.a = cVar;
        this.f4529b = cVar2;
        this.f4530c = cVar3;
        this.f4531d = fArr;
    }

    public long a(long j2) {
        float fH = C0316s.h(j2);
        float fG = C0316s.g(j2);
        float fE = C0316s.e(j2);
        float fD = C0316s.d(j2);
        c cVar = this.f4529b;
        long jD = cVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cVar.e(fH, fG, fE);
        float[] fArr = this.f4531d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f2 = fIntBitsToFloat;
        float f3 = fIntBitsToFloat2;
        return this.f4530c.f(f2, f3, fE2, fD, this.a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i2) {
        long j2 = cVar.f4505b;
        long j3 = b.a;
        c cVarA = b.a(j2, j3) ? j.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f4505b, j3) ? j.a(cVar2) : cVar2;
        float[] fArr = null;
        if (i2 == 3) {
            boolean zA = b.a(cVar.f4505b, j3);
            boolean zA2 = b.a(cVar2.f4505b, j3);
            if ((!zA || !zA2) && (zA || zA2)) {
                cVar = zA ? cVar : cVar2;
                float[] fArrA = j.f4535e;
                s sVar = ((q) cVar).f4547d;
                float[] fArrA2 = zA ? sVar.a() : fArrA;
                fArrA = zA2 ? sVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
