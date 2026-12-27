package I0;

import C0.J;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import p006c0.I;
import p055u0.C0618u;
import p055u0.M;

/* JADX INFO: renamed from: I0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104e {
    public final p037n0.x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f1676b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z f1684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0.H f1685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f1686l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p003b0.d f1688n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p003b0.d f1689o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1677c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E1.c f1687m = C0103d.f1670k;
    public final CursorAnchorInfo.Builder p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f1690q = p006c0.B.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Matrix f1691r = new Matrix();

    public C0104e(p037n0.x xVar, n nVar) {
        this.a = xVar;
        this.f1676b = nVar;
    }

    public final void a() {
        N0.h hVar;
        n nVar = this.f1676b;
        if (((InputMethodManager) ((p050s1.d) nVar.f1704b).getValue()).isActive((View) nVar.a)) {
            E1.c cVar = this.f1687m;
            float[] fArr = this.f1690q;
            cVar.k(new p006c0.B(fArr));
            C0618u c0618u = (C0618u) this.a;
            c0618u.C();
            p006c0.B.g(fArr, c0618u.f7365T);
            float fD = p003b0.c.d(c0618u.f7369a0);
            float fE = p003b0.c.e(c0618u.f7369a0);
            float[] fArr2 = c0618u.f7364S;
            p006c0.B.d(fArr2);
            p006c0.B.h(fArr2, fD, fE, 0.0f);
            M.v(fArr, fArr2);
            Matrix matrix = this.f1691r;
            I.v(matrix, fArr);
            z zVar = this.f1684j;
            F1.j.b(zVar);
            t tVar = this.f1686l;
            F1.j.b(tVar);
            C0.H h2 = this.f1685k;
            F1.j.b(h2);
            p003b0.d dVar = this.f1688n;
            F1.j.b(dVar);
            p003b0.d dVar2 = this.f1689o;
            F1.j.b(dVar2);
            boolean z2 = this.f1680f;
            boolean z3 = this.f1681g;
            boolean z4 = this.f1682h;
            boolean z5 = this.f1683i;
            CursorAnchorInfo.Builder builder = this.p;
            builder.reset();
            builder.setMatrix(matrix);
            long j2 = zVar.f1717b;
            int iE = J.e(j2);
            builder.setSelectionRange(iE, J.d(j2));
            N0.h hVar2 = N0.h.f2327i;
            if (!z2 || iE < 0) {
                hVar = hVar2;
            } else {
                int iA = tVar.a(iE);
                p003b0.d dVarC = h2.c(iA);
                float fS = K1.j.s(dVarC.a, 0.0f, (int) (h2.f516c >> 32));
                boolean zP = H1.a.p(dVar, fS, dVarC.f4366b);
                boolean zP2 = H1.a.p(dVar, fS, dVarC.f4368d);
                boolean z6 = h2.a(iA) == hVar2;
                int i2 = (zP || zP2) ? 1 : 0;
                if (!zP || !zP2) {
                    i2 |= 2;
                }
                int i3 = z6 ? i2 | 4 : i2;
                float f2 = dVarC.f4366b;
                float f3 = dVarC.f4368d;
                hVar = hVar2;
                builder.setInsertionMarkerLocation(fS, f2, f3, f3, i3);
            }
            if (z3) {
                J j3 = zVar.f1718c;
                int iE2 = j3 != null ? J.e(j3.a) : -1;
                int iD = j3 != null ? J.d(j3.a) : -1;
                if (iE2 >= 0 && iE2 < iD) {
                    builder.setComposingText(iE2, zVar.a.a.subSequence(iE2, iD));
                    int iA2 = tVar.a(iE2);
                    int iA3 = tVar.a(iD);
                    float[] fArr3 = new float[(iA3 - iA2) * 4];
                    h2.f515b.a(H1.a.c(iA2, iA3), fArr3);
                    while (iE2 < iD) {
                        int iA4 = tVar.a(iE2);
                        int i4 = (iA4 - iA2) * 4;
                        float f4 = fArr3[i4];
                        float f5 = fArr3[i4 + 1];
                        int i5 = iD;
                        float f6 = fArr3[i4 + 2];
                        float f7 = fArr3[i4 + 3];
                        int i6 = iA2;
                        int i7 = (dVar.f4367c <= f4 || f6 <= dVar.a || dVar.f4368d <= f5 || f7 <= dVar.f4366b) ? 0 : 1;
                        if (!H1.a.p(dVar, f4, f5) || !H1.a.p(dVar, f6, f7)) {
                            i7 |= 2;
                        }
                        if (h2.a(iA4) == hVar) {
                            i7 |= 4;
                        }
                        builder.addCharacterBounds(iE2, f4, f5, f6, f7, i7);
                        iE2++;
                        iD = i5;
                        iA2 = i6;
                        fArr3 = fArr3;
                    }
                }
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 33 && z4) {
                AbstractC0101b.a(builder, dVar2);
            }
            if (i8 >= 34 && z5) {
                AbstractC0102c.a(builder, h2, dVar);
            }
            ((InputMethodManager) ((p050s1.d) nVar.f1704b).getValue()).updateCursorAnchorInfo((View) nVar.a, builder.build());
            this.f1679e = false;
        }
    }
}
