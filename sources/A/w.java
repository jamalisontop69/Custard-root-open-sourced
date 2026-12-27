package A;

import C.Y;
import C0.C0043g;
import I0.C0100a;
import I0.C0106g;
import android.graphics.PointF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p055u0.M0;
import p066y.T;
import p066y.r0;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final w a = new w();

    private final void C(L l2, SelectGesture selectGesture, K k2) {
        p006c0.I.D(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final void D(T t2, SelectGesture selectGesture, Y y2) {
        if (y2 != null) {
            long jA = H1.a.A(t2, p006c0.I.D(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
            T t3 = y2.f327d;
            if (t3 != null) {
                t3.g(jA);
            }
            T t4 = y2.f327d;
            if (t4 != null) {
                t4.f(C0.J.f523b);
            }
            if (C0.J.b(jA)) {
                return;
            }
            y2.u(false);
            y2.r(p066y.H.f7523h);
        }
    }

    private final void E(L l2, SelectRangeGesture selectRangeGesture, K k2) {
        p006c0.I.D(selectRangeGesture.getSelectionStartArea());
        p006c0.I.D(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final void F(T t2, SelectRangeGesture selectRangeGesture, Y y2) {
        if (y2 != null) {
            long jF = H1.a.f(t2, p006c0.I.D(selectRangeGesture.getSelectionStartArea()), p006c0.I.D(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
            T t3 = y2.f327d;
            if (t3 != null) {
                t3.g(jF);
            }
            T t4 = y2.f327d;
            if (t4 != null) {
                t4.f(C0.J.f523b);
            }
            if (C0.J.b(jF)) {
                return;
            }
            y2.u(false);
            y2.r(p066y.H.f7523h);
        }
    }

    private final int G(int i2) {
        return i2 != 1 ? 0 : 1;
    }

    private final int a(L l2, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, E1.c cVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        cVar.k(new C0100a(fallbackText, 1));
        return 5;
    }

    private final int c(L l2, DeleteGesture deleteGesture, K k2) {
        G(deleteGesture.getGranularity());
        p006c0.I.D(deleteGesture.getDeletionArea());
        throw null;
    }

    private final int d(T t2, DeleteGesture deleteGesture, C0043g c0043g, E1.c cVar) {
        int iG = G(deleteGesture.getGranularity());
        long jA = H1.a.A(t2, p006c0.I.D(deleteGesture.getDeletionArea()), iG);
        if (C0.J.b(jA)) {
            return a.b(t.i(deleteGesture), cVar);
        }
        h(jA, c0043g, iG == 1, cVar);
        return 1;
    }

    private final int e(L l2, DeleteRangeGesture deleteRangeGesture, K k2) {
        G(deleteRangeGesture.getGranularity());
        p006c0.I.D(deleteRangeGesture.getDeletionStartArea());
        p006c0.I.D(deleteRangeGesture.getDeletionEndArea());
        throw null;
    }

    private final int f(T t2, DeleteRangeGesture deleteRangeGesture, C0043g c0043g, E1.c cVar) {
        int iG = G(deleteRangeGesture.getGranularity());
        long jF = H1.a.f(t2, p006c0.I.D(deleteRangeGesture.getDeletionStartArea()), p006c0.I.D(deleteRangeGesture.getDeletionEndArea()), iG);
        if (C0.J.b(jF)) {
            return a.b(t.i(deleteRangeGesture), cVar);
        }
        h(jF, c0043g, iG == 1, cVar);
        return 1;
    }

    private final void g(L l2, long j2, boolean z2) {
        if (!z2) {
            throw null;
        }
        throw null;
    }

    private final void h(long j2, C0043g c0043g, boolean z2, E1.c cVar) {
        if (z2) {
            int i2 = C0.J.f524c;
            int iCharCount = (int) (j2 >> 32);
            int iCharCount2 = (int) (j2 & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(c0043g, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < c0043g.length() ? Character.codePointAt(c0043g, iCharCount2) : 10;
            if (H1.a.J(iCodePointBefore) && (H1.a.I(iCodePointAt) || H1.a.H(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(c0043g, iCharCount);
                    }
                } while (H1.a.J(iCodePointBefore));
                j2 = H1.a.c(iCharCount, iCharCount2);
            } else if (H1.a.J(iCodePointAt) && (H1.a.I(iCodePointBefore) || H1.a.H(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == c0043g.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(c0043g, iCharCount2);
                    }
                } while (H1.a.J(iCodePointAt));
                j2 = H1.a.c(iCharCount, iCharCount2);
            }
        }
        int i3 = (int) (4294967295L & j2);
        cVar.k(new x(new I0.i[]{new I0.y(i3, i3), new C0106g(C0.J.c(j2), 0)}));
    }

    private final int k(L l2, InsertGesture insertGesture, K k2, M0 m2) {
        PointF insertionPoint = insertGesture.getInsertionPoint();
        S1.b.v(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    private final int l(T t2, InsertGesture insertGesture, M0 m2, E1.c cVar) {
        r0 r0VarD;
        C0.H h2;
        C0.H h3;
        C0.o oVar;
        p046r0.r rVarC;
        long jC;
        int iX;
        if (m2 == null) {
            return b(t.i(insertGesture), cVar);
        }
        PointF insertionPoint = insertGesture.getInsertionPoint();
        long jV = S1.b.v(insertionPoint.x, insertionPoint.y);
        r0 r0VarD2 = t2.d();
        int iE = (r0VarD2 == null || (h3 = r0VarD2.a) == null || (oVar = h3.f515b) == null || (rVarC = t2.c()) == null || (iX = H1.a.x(oVar, (jC = rVarC.C(jV)), m2)) == -1) ? -1 : oVar.e(p003b0.c.a(jC, (oVar.b(iX) + oVar.d(iX)) / 2.0f, 1));
        if (iE == -1 || !((r0VarD = t2.d()) == null || (h2 = r0VarD.a) == null || !H1.a.h(h2, iE))) {
            return b(t.i(insertGesture), cVar);
        }
        m(iE, insertGesture.getTextToInsert(), cVar);
        return 1;
    }

    private final void m(int i2, String str, E1.c cVar) {
        cVar.k(new x(new I0.i[]{new I0.y(i2, i2), new C0100a(str, 1)}));
    }

    private final int n(L l2, JoinOrSplitGesture joinOrSplitGesture, K k2, M0 m2) {
        throw null;
    }

    private final int o(T t2, JoinOrSplitGesture joinOrSplitGesture, C0043g c0043g, M0 m2, E1.c cVar) {
        r0 r0VarD;
        C0.H h2;
        C0.H h3;
        C0.o oVar;
        p046r0.r rVarC;
        long jC;
        int iX;
        if (m2 == null) {
            return b(t.i(joinOrSplitGesture), cVar);
        }
        PointF joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long jV = S1.b.v(joinOrSplitPoint.x, joinOrSplitPoint.y);
        r0 r0VarD2 = t2.d();
        int iE = (r0VarD2 == null || (h3 = r0VarD2.a) == null || (oVar = h3.f515b) == null || (rVarC = t2.c()) == null || (iX = H1.a.x(oVar, (jC = rVarC.C(jV)), m2)) == -1) ? -1 : oVar.e(p003b0.c.a(jC, (oVar.b(iX) + oVar.d(iX)) / 2.0f, 1));
        if (iE == -1 || !((r0VarD = t2.d()) == null || (h2 = r0VarD.a) == null || !H1.a.h(h2, iE))) {
            return b(t.i(joinOrSplitGesture), cVar);
        }
        int iCharCount = iE;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(c0043g, iCharCount);
            if (!H1.a.I(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (iE < c0043g.length()) {
            int iCodePointAt = Character.codePointAt(c0043g, iE);
            if (!H1.a.I(iCodePointAt)) {
                break;
            }
            iE += Character.charCount(iCodePointAt);
        }
        long jC2 = H1.a.c(iCharCount, iE);
        if (C0.J.b(jC2)) {
            m((int) (jC2 >> 32), " ", cVar);
        } else {
            h(jC2, c0043g, false, cVar);
        }
        return 1;
    }

    private final int p(L l2, RemoveSpaceGesture removeSpaceGesture, K k2, M0 m2) {
        throw null;
    }

    private final int q(T t2, RemoveSpaceGesture removeSpaceGesture, C0043g c0043g, M0 m2, E1.c cVar) {
        long jF;
        int i2;
        int i3;
        int i4;
        String string;
        r0 r0VarD = t2.d();
        C0.H h2 = r0VarD != null ? r0VarD.a : null;
        PointF startPoint = removeSpaceGesture.getStartPoint();
        long jV = S1.b.v(startPoint.x, startPoint.y);
        PointF endPoint = removeSpaceGesture.getEndPoint();
        long jV2 = S1.b.v(endPoint.x, endPoint.y);
        p046r0.r rVarC = t2.c();
        if (h2 == null || rVarC == null) {
            jF = C0.J.f523b;
        } else {
            long jC = rVarC.C(jV);
            long jC2 = rVarC.C(jV2);
            C0.o oVar = h2.f515b;
            int iX = H1.a.x(oVar, jC, m2);
            int iX2 = H1.a.x(oVar, jC2, m2);
            if (iX != -1) {
                if (iX2 != -1) {
                    iX = Math.min(iX, iX2);
                }
                iX2 = iX;
            } else if (iX2 == -1) {
                jF = C0.J.f523b;
            }
            float fB = (oVar.b(iX2) + oVar.d(iX2)) / 2;
            jF = oVar.f(new p003b0.d(Math.min(p003b0.c.d(jC), p003b0.c.d(jC2)), fB - 0.1f, Math.max(p003b0.c.d(jC), p003b0.c.d(jC2)), fB + 0.1f), 0, C0.F.a);
        }
        if (C0.J.b(jF)) {
            return a.b(t.i(removeSpaceGesture), cVar);
        }
        String string2 = c0043g.subSequence(C0.J.e(jF), C0.J.d(jF)).toString();
        Pattern patternCompile = Pattern.compile("\\s+");
        F1.j.d(patternCompile, "compile(...)");
        F1.j.e(string2, "input");
        Matcher matcher = patternCompile.matcher(string2);
        F1.j.d(matcher, "matcher(...)");
        L1.e eVarG = p031l0.c.g(matcher, 0, string2);
        if (eVarG == null) {
            string = string2.toString();
            i3 = -1;
            i2 = -1;
        } else {
            int length = string2.length();
            StringBuilder sb = new StringBuilder(length);
            int i5 = 0;
            i2 = -1;
            while (true) {
                sb.append((CharSequence) string2, i5, eVarG.b().f1720h);
                if (i2 == -1) {
                    i2 = eVarG.b().f1720h;
                }
                i3 = eVarG.b().f1721i + 1;
                sb.append((CharSequence) "");
                i4 = eVarG.b().f1721i + 1;
                eVarG = eVarG.c();
                if (i4 >= length || eVarG == null) {
                    break;
                }
                i5 = i4;
            }
            if (i4 < length) {
                sb.append((CharSequence) string2, i4, length);
            }
            string = sb.toString();
            F1.j.d(string, "toString(...)");
        }
        if (i2 == -1 || i3 == -1) {
            return b(t.i(removeSpaceGesture), cVar);
        }
        int i6 = (int) (jF >> 32);
        String strSubstring = string.substring(i2, string.length() - (C0.J.c(jF) - i3));
        F1.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        cVar.k(new x(new I0.i[]{new I0.y(i6 + i2, i6 + i3), new C0100a(strSubstring, 1)}));
        return 1;
    }

    private final int r(L l2, SelectGesture selectGesture, K k2) {
        p006c0.I.D(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final int s(T t2, SelectGesture selectGesture, Y y2, E1.c cVar) {
        long jA = H1.a.A(t2, p006c0.I.D(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
        if (C0.J.b(jA)) {
            return a.b(t.i(selectGesture), cVar);
        }
        v(jA, y2, cVar);
        return 1;
    }

    private final int t(L l2, SelectRangeGesture selectRangeGesture, K k2) {
        p006c0.I.D(selectRangeGesture.getSelectionStartArea());
        p006c0.I.D(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final int u(T t2, SelectRangeGesture selectRangeGesture, Y y2, E1.c cVar) {
        long jF = H1.a.f(t2, p006c0.I.D(selectRangeGesture.getSelectionStartArea()), p006c0.I.D(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
        if (C0.J.b(jF)) {
            return a.b(t.i(selectRangeGesture), cVar);
        }
        v(jF, y2, cVar);
        return 1;
    }

    private final void v(long j2, Y y2, E1.c cVar) {
        int i2 = C0.J.f524c;
        cVar.k(new I0.y((int) (j2 >> 32), (int) (j2 & 4294967295L)));
        if (y2 != null) {
            y2.h(true);
        }
    }

    private final void w(L l2, DeleteGesture deleteGesture, K k2) {
        p006c0.I.D(deleteGesture.getDeletionArea());
        G(deleteGesture.getGranularity());
        throw null;
    }

    private final void x(T t2, DeleteGesture deleteGesture, Y y2) {
        if (y2 != null) {
            long jA = H1.a.A(t2, p006c0.I.D(deleteGesture.getDeletionArea()), G(deleteGesture.getGranularity()));
            T t3 = y2.f327d;
            if (t3 != null) {
                t3.f(jA);
            }
            T t4 = y2.f327d;
            if (t4 != null) {
                t4.g(C0.J.f523b);
            }
            if (C0.J.b(jA)) {
                return;
            }
            y2.u(false);
            y2.r(p066y.H.f7523h);
        }
    }

    private final void y(L l2, DeleteRangeGesture deleteRangeGesture, K k2) {
        p006c0.I.D(deleteRangeGesture.getDeletionStartArea());
        p006c0.I.D(deleteRangeGesture.getDeletionEndArea());
        G(deleteRangeGesture.getGranularity());
        throw null;
    }

    private final void z(T t2, DeleteRangeGesture deleteRangeGesture, Y y2) {
        if (y2 != null) {
            long jF = H1.a.f(t2, p006c0.I.D(deleteRangeGesture.getDeletionStartArea()), p006c0.I.D(deleteRangeGesture.getDeletionEndArea()), G(deleteRangeGesture.getGranularity()));
            T t3 = y2.f327d;
            if (t3 != null) {
                t3.f(jF);
            }
            T t4 = y2.f327d;
            if (t4 != null) {
                t4.g(C0.J.f523b);
            }
            if (C0.J.b(jF)) {
                return;
            }
            y2.u(false);
            y2.r(p066y.H.f7523h);
        }
    }

    public final boolean A(L l2, PreviewableHandwritingGesture previewableHandwritingGesture, K k2, CancellationSignal cancellationSignal) {
        if (t.m(previewableHandwritingGesture)) {
            C(l2, t.j(previewableHandwritingGesture), k2);
        } else if (n.r(previewableHandwritingGesture)) {
            w(l2, n.g(previewableHandwritingGesture), k2);
        } else if (n.u(previewableHandwritingGesture)) {
            E(l2, n.l(previewableHandwritingGesture), k2);
        } else {
            if (!n.w(previewableHandwritingGesture)) {
                return false;
            }
            y(l2, n.h(previewableHandwritingGesture), k2);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new v());
        return true;
    }

    public final boolean B(T t2, PreviewableHandwritingGesture previewableHandwritingGesture, Y y2, CancellationSignal cancellationSignal) {
        C0.H h2;
        C0.G g2;
        C0043g c0043g = t2.f7559j;
        if (c0043g == null) {
            return false;
        }
        r0 r0VarD = t2.d();
        if (!c0043g.equals((r0VarD == null || (h2 = r0VarD.a) == null || (g2 = h2.a) == null) ? null : g2.a)) {
            return false;
        }
        if (t.m(previewableHandwritingGesture)) {
            D(t2, t.j(previewableHandwritingGesture), y2);
        } else if (n.r(previewableHandwritingGesture)) {
            x(t2, n.g(previewableHandwritingGesture), y2);
        } else if (n.u(previewableHandwritingGesture)) {
            F(t2, n.l(previewableHandwritingGesture), y2);
        } else {
            if (!n.w(previewableHandwritingGesture)) {
                return false;
            }
            z(t2, n.h(previewableHandwritingGesture), y2);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new u(y2, 0));
        return true;
    }

    public final int i(L l2, HandwritingGesture handwritingGesture, K k2, M0 m2) {
        if (t.m(handwritingGesture)) {
            return r(l2, t.j(handwritingGesture), k2);
        }
        if (n.r(handwritingGesture)) {
            return c(l2, n.g(handwritingGesture), k2);
        }
        if (n.u(handwritingGesture)) {
            return t(l2, n.l(handwritingGesture), k2);
        }
        if (n.w(handwritingGesture)) {
            return e(l2, n.h(handwritingGesture), k2);
        }
        if (n.C(handwritingGesture)) {
            return n(l2, n.j(handwritingGesture), k2, m2);
        }
        if (n.y(handwritingGesture)) {
            return k(l2, n.i(handwritingGesture), k2, m2);
        }
        if (n.A(handwritingGesture)) {
            return p(l2, n.k(handwritingGesture), k2, m2);
        }
        return 2;
    }

    public final int j(T t2, HandwritingGesture handwritingGesture, Y y2, M0 m2, E1.c cVar) {
        C0.H h2;
        C0.G g2;
        C0043g c0043g = t2.f7559j;
        if (c0043g == null) {
            return 3;
        }
        r0 r0VarD = t2.d();
        if (!c0043g.equals((r0VarD == null || (h2 = r0VarD.a) == null || (g2 = h2.a) == null) ? null : g2.a)) {
            return 3;
        }
        if (t.m(handwritingGesture)) {
            return s(t2, t.j(handwritingGesture), y2, cVar);
        }
        if (n.r(handwritingGesture)) {
            return d(t2, n.g(handwritingGesture), c0043g, cVar);
        }
        if (n.u(handwritingGesture)) {
            return u(t2, n.l(handwritingGesture), y2, cVar);
        }
        if (n.w(handwritingGesture)) {
            return f(t2, n.h(handwritingGesture), c0043g, cVar);
        }
        if (n.C(handwritingGesture)) {
            return o(t2, n.j(handwritingGesture), c0043g, m2, cVar);
        }
        if (n.y(handwritingGesture)) {
            return l(t2, n.i(handwritingGesture), m2, cVar);
        }
        if (n.A(handwritingGesture)) {
            return q(t2, n.k(handwritingGesture), c0043g, m2, cVar);
        }
        return 2;
    }
}
