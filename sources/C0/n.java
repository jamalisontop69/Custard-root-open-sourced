package C0;

import android.text.Layout;
import java.io.Serializable;
import p006c0.C0304f;
import p006c0.C0310l;

/* JADX INFO: loaded from: classes.dex */
public final class n extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f557i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Serializable f560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f561m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(long j2, float[] fArr, F1.s sVar, F1.r rVar) {
        super(1);
        this.f558j = j2;
        this.f559k = fArr;
        this.f560l = sVar;
        this.f561m = rVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        D0.B b2;
        boolean z2;
        boolean z3;
        float fA;
        float fA2;
        switch (this.f557i) {
            case 0:
                r rVar = (r) obj;
                int i2 = rVar.f575b;
                long j2 = this.f558j;
                int iE = i2 > J.e(j2) ? rVar.f575b : J.e(j2);
                int iD = J.d(j2);
                int iD2 = rVar.f576c;
                if (iD2 >= iD) {
                    iD2 = J.d(j2);
                }
                long jC = H1.a.c(rVar.b(iE), rVar.b(iD2));
                F1.s sVar = (F1.s) this.f560l;
                int i3 = sVar.f803h;
                C0038b c0038b = rVar.a;
                c0038b.getClass();
                int iE2 = J.e(jC);
                int iD3 = J.d(jC);
                D0.B b3 = c0038b.f532d;
                Layout layout = b3.f619f;
                int length = layout.getText().length();
                if (iE2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0".toString());
                }
                if (iE2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length".toString());
                }
                if (iD3 <= iE2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
                }
                if (iD3 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
                }
                int i4 = (iD3 - iE2) * 4;
                float[] fArr = (float[]) this.f559k;
                if (fArr.length - i3 < i4) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
                }
                int lineForOffset = layout.getLineForOffset(iE2);
                int lineForOffset2 = layout.getLineForOffset(iD3 - 1);
                D0.m mVar = new D0.m(b3);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF = b3.f(lineForOffset);
                        int iMax = Math.max(iE2, lineStart);
                        int iMin = Math.min(iD3, iF);
                        float fG = b3.g(lineForOffset);
                        float fE = b3.e(lineForOffset);
                        int i5 = i3;
                        int i6 = iE2;
                        int i7 = iD3;
                        boolean z4 = false;
                        boolean z5 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean z6 = !z5;
                        int i8 = iMax;
                        int i9 = i5;
                        while (i8 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i8);
                            if (!z5 || zIsRtlCharAt) {
                                b2 = b3;
                                if (z5 && zIsRtlCharAt) {
                                    float fA3 = mVar.a(i8, false, false, false);
                                    z2 = z5;
                                    fA = mVar.a(i8 + 1, true, true, false);
                                    z3 = false;
                                    fA2 = fA3;
                                } else {
                                    z2 = z5;
                                    if (z6 && zIsRtlCharAt) {
                                        float fA4 = mVar.a(i8, false, false, true);
                                        fA = mVar.a(i8 + 1, true, true, true);
                                        fA2 = fA4;
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                        fA = mVar.a(i8, false, false, false);
                                        fA2 = mVar.a(i8 + 1, true, true, false);
                                    }
                                }
                            } else {
                                b2 = b3;
                                fA = mVar.a(i8, z4, z4, true);
                                fA2 = mVar.a(i8 + 1, true, true, true);
                                z2 = z5;
                                z3 = false;
                            }
                            fArr[i9] = fA;
                            fArr[i9 + 1] = fG;
                            fArr[i9 + 2] = fA2;
                            fArr[i9 + 3] = fE;
                            i9 += 4;
                            i8++;
                            z4 = z3;
                            b3 = b2;
                            z5 = z2;
                        }
                        D0.B b4 = b3;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i3 = i9;
                            iE2 = i6;
                            iD3 = i7;
                            b3 = b4;
                        }
                    }
                }
                int iC = (J.c(jC) * 4) + sVar.f803h;
                int i10 = sVar.f803h;
                while (true) {
                    F1.r rVar2 = (F1.r) this.f561m;
                    if (i10 >= iC) {
                        sVar.f803h = iC;
                        rVar2.f802h = c0038b.b() + rVar2.f802h;
                        return p050s1.m.a;
                    }
                    int i11 = i10 + 1;
                    float f2 = fArr[i11];
                    float f3 = rVar2.f802h;
                    fArr[i11] = f2 + f3;
                    int i12 = i10 + 3;
                    fArr[i12] = fArr[i12] + f3;
                    i10 += 4;
                }
                break;
            default:
                p052t0.F f4 = (p052t0.F) obj;
                f4.a();
                p003b0.d dVar = (p003b0.d) this.f559k;
                float f5 = dVar.a;
                F1.u uVar = (F1.u) this.f560l;
                long j3 = this.f558j;
                C0310l c0310l = (C0310l) this.f561m;
                p010e0.b bVar = f4.f6678h;
                A.F f6 = (A.F) bVar.f4586i.a;
                float f7 = dVar.f4366b;
                f6.E(f5, f7);
                try {
                    p010e0.d.G(f4, (C0304f) uVar.f805h, 0L, j3, 0L, 0.0f, c0310l, 0, 890);
                    return p050s1.m.a;
                } finally {
                    ((A.F) bVar.f4586i.a).E(-f5, -f7);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p003b0.d dVar, F1.u uVar, long j2, C0310l c0310l) {
        super(1);
        this.f559k = dVar;
        this.f560l = uVar;
        this.f558j = j2;
        this.f561m = c0310l;
    }
}
