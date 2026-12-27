package p008d0;

import F1.j;
import java.util.Arrays;
import p006c0.C0316s;
import p006c0.I;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f4526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f4527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f4528g;

    public f(q qVar, q qVar2, int i2) {
        float[] fArrH;
        super(qVar2, qVar, qVar2, null);
        this.f4526e = qVar;
        this.f4527f = qVar2;
        s sVar = qVar2.f4547d;
        s sVar2 = qVar.f4547d;
        boolean zD = j.d(sVar2, sVar);
        float[] fArrH2 = qVar.f4552i;
        float[] fArrG = qVar2.f4553j;
        if (zD) {
            fArrH = j.h(fArrG, fArrH2);
        } else {
            float[] fArrA = sVar2.a();
            s sVar3 = qVar2.f4547d;
            float[] fArrA2 = sVar3.a();
            s sVar4 = j.f4532b;
            boolean zD2 = j.d(sVar2, sVar4);
            float[] fArr = j.f4535e;
            float[] fArr2 = a.f4500b.a;
            if (!zD2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                j.d(fArrCopyOf, "copyOf(this, size)");
                fArrH2 = j.h(j.c(fArr2, fArrA, fArrCopyOf), fArrH2);
            }
            if (!j.d(sVar3, sVar4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                j.d(fArrCopyOf2, "copyOf(this, size)");
                fArrG = j.g(j.h(j.c(fArr2, fArrA2, fArrCopyOf2), qVar2.f4552i));
            }
            fArrH = j.h(fArrG, i2 == 3 ? j.i(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrH2) : fArrH2);
        }
        this.f4528g = fArrH;
    }

    @Override // p008d0.g
    public final long a(long j2) {
        float fH = C0316s.h(j2);
        float fG = C0316s.g(j2);
        float fE = C0316s.e(j2);
        float fD = C0316s.d(j2);
        q qVar = this.f4526e;
        float fA = (float) qVar.p.a(fH);
        m mVar = qVar.p;
        float fA2 = (float) mVar.a(fG);
        float fA3 = (float) mVar.a(fE);
        float[] fArr = this.f4528g;
        float f2 = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f3 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        float f4 = (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
        q qVar2 = this.f4527f;
        float fA4 = (float) qVar2.f4556m.a(f2);
        m mVar2 = qVar2.f4556m;
        return I.b(fA4, (float) mVar2.a(f3), (float) mVar2.a(f4), fD, qVar2);
    }
}
