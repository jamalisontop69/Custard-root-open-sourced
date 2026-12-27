package A;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public final E1.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f7b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public I0.z f15j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0.H f16k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public I0.t f17l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p003b0.d f18m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p003b0.d f19n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f20o = new CursorAnchorInfo.Builder();
    public final float[] p = p006c0.B.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Matrix f21q = new Matrix();

    public C(C0004e c0004e, z zVar) {
        this.a = c0004e;
        this.f7b = zVar;
    }

    public final void a() {
        N0.h hVar;
        z zVar = this.f7b;
        if (zVar.r().isActive((View) zVar.f88i)) {
            float[] fArr = this.p;
            p006c0.B.d(fArr);
            this.a.k(new p006c0.B(fArr));
            p003b0.d dVar = this.f19n;
            F1.j.b(dVar);
            float f2 = -dVar.a;
            p003b0.d dVar2 = this.f19n;
            F1.j.b(dVar2);
            p006c0.B.h(fArr, f2, -dVar2.f4366b, 0.0f);
            Matrix matrix = this.f21q;
            p006c0.I.v(matrix, fArr);
            I0.z zVar2 = this.f15j;
            F1.j.b(zVar2);
            I0.t tVar = this.f17l;
            F1.j.b(tVar);
            C0.H h2 = this.f16k;
            F1.j.b(h2);
            p003b0.d dVar3 = this.f18m;
            F1.j.b(dVar3);
            p003b0.d dVar4 = this.f19n;
            F1.j.b(dVar4);
            boolean z2 = this.f11f;
            boolean z3 = this.f12g;
            boolean z4 = this.f13h;
            boolean z5 = this.f14i;
            CursorAnchorInfo.Builder builder = this.f20o;
            builder.reset();
            builder.setMatrix(matrix);
            long j2 = zVar2.f1717b;
            int iE = C0.J.e(j2);
            builder.setSelectionRange(iE, C0.J.d(j2));
            N0.h hVar2 = N0.h.f2327i;
            if (!z2 || iE < 0) {
                hVar = hVar2;
            } else {
                int iA = tVar.a(iE);
                p003b0.d dVarC = h2.c(iA);
                float fS = K1.j.s(dVarC.a, 0.0f, (int) (h2.f516c >> 32));
                boolean zW = K1.j.w(dVar3, fS, dVarC.f4366b);
                boolean zW2 = K1.j.w(dVar3, fS, dVarC.f4368d);
                boolean z6 = h2.a(iA) == hVar2;
                int i2 = (zW || zW2) ? 1 : 0;
                if (!zW || !zW2) {
                    i2 |= 2;
                }
                int i3 = z6 ? i2 | 4 : i2;
                float f3 = dVarC.f4366b;
                float f4 = dVarC.f4368d;
                hVar = hVar2;
                builder.setInsertionMarkerLocation(fS, f3, f4, f4, i3);
            }
            if (z3) {
                C0.J j3 = zVar2.f1718c;
                int iE2 = j3 != null ? C0.J.e(j3.a) : -1;
                int iD = j3 != null ? C0.J.d(j3.a) : -1;
                if (iE2 >= 0 && iE2 < iD) {
                    builder.setComposingText(iE2, zVar2.a.a.subSequence(iE2, iD));
                    int iA2 = tVar.a(iE2);
                    int iA3 = tVar.a(iD);
                    float[] fArr2 = new float[(iA3 - iA2) * 4];
                    h2.f515b.a(H1.a.c(iA2, iA3), fArr2);
                    while (iE2 < iD) {
                        int iA4 = tVar.a(iE2);
                        int i4 = (iA4 - iA2) * 4;
                        float f5 = fArr2[i4];
                        float f6 = fArr2[i4 + 1];
                        int i5 = iA2;
                        float f7 = fArr2[i4 + 2];
                        float f8 = fArr2[i4 + 3];
                        int i6 = iD;
                        int i7 = (dVar3.f4367c <= f5 || f7 <= dVar3.a || dVar3.f4368d <= f6 || f8 <= dVar3.f4366b) ? 0 : 1;
                        if (!K1.j.w(dVar3, f5, f6) || !K1.j.w(dVar3, f7, f8)) {
                            i7 |= 2;
                        }
                        if (h2.a(iA4) == hVar) {
                            i7 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f5, f6, f7, f8, i7);
                        iE2++;
                        iA2 = i5;
                        iD = i6;
                    }
                }
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 33 && z4) {
                m.a(builder, dVar4);
            }
            if (i8 >= 34 && z5) {
                o.a(builder, h2, dVar3);
            }
            zVar.r().updateCursorAnchorInfo((View) zVar.f88i, builder.build());
            this.f10e = false;
        }
    }
}
