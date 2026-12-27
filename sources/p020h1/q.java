package p020h1;

import K1.j;
import M1.C0183q;
import S1.b;
import java.util.Arrays;
import p030l.AbstractC0382j;
import p040o0.a;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f4864h;

    public q() {
        int i2;
        this.a = false;
        this.f4858b = 1;
        int iC = AbstractC0382j.c(1);
        if (iC == 0) {
            i2 = 3;
        } else {
            if (iC != 1) {
                throw new C0183q();
            }
            i2 = 2;
        }
        this.f4859c = i2;
        this.f4861e = new a[20];
        this.f4862f = new float[20];
        this.f4863g = new float[20];
        this.f4864h = new float[3];
    }

    public void a(float f2, long j2) {
        int i2 = (this.f4860d + 1) % 20;
        this.f4860d = i2;
        a[] aVarArr = (a[]) this.f4861e;
        a aVar = aVarArr[i2];
        if (aVar != null) {
            aVar.a = j2;
            aVar.f6101b = f2;
        } else {
            a aVar2 = new a();
            aVar2.a = j2;
            aVar2.f6101b = f2;
            aVarArr[i2] = aVar2;
        }
    }

    public float b(float f2) {
        int i2;
        float[] fArr;
        float[] fArr2;
        boolean z2;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f2 <= 0.0f) {
            b.Y("maximumVelocity should be a positive value. You specified=" + f2);
            throw null;
        }
        int i3 = this.f4860d;
        a[] aVarArr = (a[]) this.f4861e;
        a aVar = aVarArr[i3];
        if (aVar == null) {
            f3 = 0.0f;
        } else {
            int i4 = 0;
            a aVar2 = aVar;
            do {
                a aVar3 = aVarArr[i3];
                boolean z3 = this.a;
                i2 = this.f4858b;
                fArr = (float[]) this.f4862f;
                fArr2 = (float[]) this.f4863g;
                if (aVar3 == null) {
                    z2 = z3;
                    break;
                }
                long j2 = aVar.a;
                int i5 = i3;
                long j3 = aVar3.a;
                float f5 = j2 - j3;
                z2 = z3;
                float fAbs = Math.abs(j3 - aVar2.a);
                aVar2 = (i2 == 1 || z2) ? aVar3 : aVar;
                if (f5 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i4] = aVar3.f6101b;
                fArr2[i4] = -f5;
                i3 = (i5 == 0 ? 20 : i5) - 1;
                i4++;
            } while (i4 < 20);
            if (i4 >= this.f4859c) {
                int iC = AbstractC0382j.c(i2);
                if (iC == 0) {
                    try {
                        float[] fArr3 = (float[]) this.f4864h;
                        S1.a.H(fArr2, fArr, i4, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iC != 1) {
                        throw new C0183q();
                    }
                    int i6 = i4 - 1;
                    float f6 = fArr2[i6];
                    int i7 = i6;
                    float fAbs2 = 0.0f;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f7 = fArr2[i8];
                        if (f6 != f7) {
                            float f8 = (z2 ? -fArr[i8] : fArr[i7] - fArr[i8]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f3 = fSignum * 1000;
            } else {
                f3 = 0.0f;
            }
            f4 = 0.0f;
        }
        if (f3 == f4 || Float.isNaN(f3)) {
            return f4;
        }
        return f3 > f4 ? j.q(f3, f2) : j.p(f3, -f2);
    }

    public void c() {
        this.f4858b = 1;
        this.f4862f = (t) this.f4861e;
        this.f4860d = 0;
    }

    public boolean d() {
        int[] iArr;
        p023i1.a aVarC = ((t) this.f4862f).f4876b.c();
        int iA = aVarC.a(6);
        if ((iA == 0 || aVarC.f4982b.get(iA + aVarC.a) == 0) && this.f4859c != 65039) {
            return this.a && ((iArr = (int[]) this.f4864h) == null || Arrays.binarySearch(iArr, ((t) this.f4862f).f4876b.a(0)) < 0);
        }
        return true;
    }

    public q(t tVar, boolean z2, int[] iArr) {
        this.f4858b = 1;
        this.f4861e = tVar;
        this.f4862f = tVar;
        this.a = z2;
        this.f4864h = iArr;
    }
}
