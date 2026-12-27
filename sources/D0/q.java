package D0;

import J.S;
import java.util.Comparator;
import p052t0.D;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ q(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                p050s1.f fVar = (p050s1.f) obj;
                p050s1.f fVar2 = (p050s1.f) obj2;
                return (((Number) fVar.f6500i).intValue() - ((Number) fVar.f6499h).intValue()) - (((Number) fVar2.f6500i).intValue() - ((Number) fVar2.f6499h).intValue());
            case 1:
                return F1.j.f(((S) obj).f1860b, ((S) obj2).f1860b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b2 = bArr[i2];
                    byte b3 = bArr2[i2];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 3:
                D d2 = (D) obj;
                D d3 = (D) obj2;
                float f2 = d2.E.f6739r.f6702F;
                float f3 = d3.E.f6739r.f6702F;
                return f2 == f3 ? F1.j.f(d2.u(), d3.u()) : Float.compare(f2, f3);
            default:
                A0.m mVar = (A0.m) obj2;
                A0.i iVar = ((A0.m) obj).f133d;
                A0.t tVar = A0.p.f167n;
                Object objValueOf = iVar.f125h.get(tVar);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = mVar.f133d.f125h.get(tVar);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue())).intValue();
        }
    }
}
