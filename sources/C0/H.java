package C0;

import G.O;
import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import p006c0.C0307i;

/* JADX INFO: loaded from: classes.dex */
public final class H {
    public final G a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f519f;

    public H(G g2, o oVar, long j2) {
        this.a = g2;
        this.f515b = oVar;
        this.f516c = j2;
        ArrayList arrayList = oVar.f568h;
        float fD = 0.0f;
        this.f517d = arrayList.isEmpty() ? 0.0f : ((r) arrayList.get(0)).a.f532d.d(0);
        ArrayList arrayList2 = oVar.f568h;
        if (!arrayList2.isEmpty()) {
            r rVar = (r) p053t1.l.p0(arrayList2);
            D0.B b2 = rVar.a.f532d;
            fD = b2.d(b2.f620g - 1) + rVar.f579f;
        }
        this.f518e = fD;
        this.f519f = oVar.f567g;
    }

    public final N0.h a(int i2) {
        o oVar = this.f515b;
        oVar.j(i2);
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(i2 == length ? p053t1.m.Z(arrayList) : K1.j.y(arrayList, i2));
        return rVar.a.f532d.f619f.isRtlCharAt(rVar.b(i2)) ? N0.h.f2327i : N0.h.f2326h;
    }

    public final p003b0.d b(int i2) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        o oVar = this.f515b;
        oVar.i(i2);
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(K1.j.y(arrayList, i2));
        C0038b c0038b = rVar.a;
        int iB = rVar.b(i2);
        CharSequence charSequence = c0038b.f533e;
        if (iB < 0 || iB >= charSequence.length()) {
            StringBuilder sbJ = B.j.j(iB, "offset(", ") is out of bounds [0,");
            sbJ.append(charSequence.length());
            sbJ.append(')');
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
        D0.B b2 = c0038b.f532d;
        Layout layout = b2.f619f;
        int lineForOffset = layout.getLineForOffset(iB);
        float fG = b2.g(lineForOffset);
        float fE = b2.e(lineForOffset);
        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iB);
        if (!z2 || zIsRtlCharAt) {
            if (z2 && zIsRtlCharAt) {
                fH = b2.i(iB, false);
                fH2 = b2.i(iB + 1, true);
            } else if (zIsRtlCharAt) {
                fH = b2.h(iB, false);
                fH2 = b2.h(iB + 1, true);
            } else {
                fI = b2.i(iB, false);
                fI2 = b2.i(iB + 1, true);
            }
            float f2 = fH;
            fI = fH2;
            fI2 = f2;
        } else {
            fI = b2.h(iB, false);
            fI2 = b2.h(iB + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        long jV = S1.b.v(0.0f, rVar.f579f);
        return new p003b0.d(p003b0.c.d(jV) + f3, p003b0.c.e(jV) + f4, p003b0.c.d(jV) + f5, p003b0.c.e(jV) + f6);
    }

    public final p003b0.d c(int i2) {
        o oVar = this.f515b;
        oVar.j(i2);
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(i2 == length ? p053t1.m.Z(arrayList) : K1.j.y(arrayList, i2));
        C0038b c0038b = rVar.a;
        int iB = rVar.b(i2);
        CharSequence charSequence = c0038b.f533e;
        if (iB < 0 || iB > charSequence.length()) {
            StringBuilder sbJ = B.j.j(iB, "offset(", ") is out of bounds [0,");
            sbJ.append(charSequence.length());
            sbJ.append(']');
            throw new IllegalArgumentException(sbJ.toString().toString());
        }
        D0.B b2 = c0038b.f532d;
        float fH = b2.h(iB, false);
        int lineForOffset = b2.f619f.getLineForOffset(iB);
        float fG = b2.g(lineForOffset);
        float fE = b2.e(lineForOffset);
        long jV = S1.b.v(0.0f, rVar.f579f);
        return new p003b0.d(p003b0.c.d(jV) + fH, p003b0.c.e(jV) + fG, p003b0.c.d(jV) + fH, p003b0.c.e(jV) + fE);
    }

    public final int d(int i2, boolean z2) {
        int iF;
        o oVar = this.f515b;
        oVar.k(i2);
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        int i3 = i2 - rVar.f577d;
        D0.B b2 = c0038b.f532d;
        if (z2) {
            Layout layout = b2.f619f;
            if (layout.getEllipsisStart(i3) == 0) {
                q qVarC = b2.c();
                Layout layout2 = (Layout) qVarC.f571b;
                iF = qVarC.i(layout2.getLineEnd(i3), layout2.getLineStart(i3));
            } else {
                iF = layout.getEllipsisStart(i3) + layout.getLineStart(i3);
            }
        } else {
            iF = b2.f(i3);
        }
        return iF + rVar.f575b;
    }

    public final int e(int i2) {
        int iY;
        o oVar = this.f515b;
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        if (i2 >= length) {
            iY = p053t1.m.Z(arrayList);
        } else {
            iY = i2 < 0 ? 0 : K1.j.y(arrayList, i2);
        }
        r rVar = (r) arrayList.get(iY);
        return rVar.a.f532d.f619f.getLineForOffset(rVar.b(i2)) + rVar.f577d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return F1.j.a(this.a, h2.a) && F1.j.a(this.f515b, h2.f515b) && O0.j.a(this.f516c, h2.f516c) && this.f517d == h2.f517d && this.f518e == h2.f518e && F1.j.a(this.f519f, h2.f519f);
    }

    public final float f(int i2) {
        o oVar = this.f515b;
        oVar.k(i2);
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        int i3 = i2 - rVar.f577d;
        D0.B b2 = c0038b.f532d;
        return b2.f619f.getLineLeft(i3) + (i3 == b2.f620g + (-1) ? b2.f623j : 0.0f);
    }

    public final float g(int i2) {
        o oVar = this.f515b;
        oVar.k(i2);
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        int i3 = i2 - rVar.f577d;
        D0.B b2 = c0038b.f532d;
        return b2.f619f.getLineRight(i3) + (i3 == b2.f620g + (-1) ? b2.f624k : 0.0f);
    }

    public final int h(int i2) {
        o oVar = this.f515b;
        oVar.k(i2);
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(K1.j.z(i2, arrayList));
        C0038b c0038b = rVar.a;
        return c0038b.f532d.f619f.getLineStart(i2 - rVar.f577d) + rVar.f575b;
    }

    public final int hashCode() {
        return this.f519f.hashCode() + B.j.a(this.f518e, B.j.a(this.f517d, B.j.b((this.f515b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.f516c), 31), 31);
    }

    public final N0.h i(int i2) {
        o oVar = this.f515b;
        oVar.j(i2);
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(i2 == length ? p053t1.m.Z(arrayList) : K1.j.y(arrayList, i2));
        C0038b c0038b = rVar.a;
        int iB = rVar.b(i2);
        D0.B b2 = c0038b.f532d;
        return b2.f619f.getParagraphDirection(b2.f619f.getLineForOffset(iB)) == 1 ? N0.h.f2326h : N0.h.f2327i;
    }

    public final C0307i j(int i2, int i3) {
        o oVar = this.f515b;
        q qVar = oVar.a;
        if (i2 >= 0 && i2 <= i3 && i3 <= ((C0043g) qVar.f571b).a.length()) {
            if (i2 == i3) {
                return p006c0.I.h();
            }
            C0307i c0307iH = p006c0.I.h();
            K1.j.B(oVar.f568h, H1.a.c(i2, i3), new O(c0307iH, i2, i3, 4));
            return c0307iH;
        }
        throw new IllegalArgumentException(("Start(" + i2 + ") or End(" + i3 + ") is out of range [0.." + ((C0043g) qVar.f571b).a.length() + "), or start > end!").toString());
    }

    public final long k(int i2) {
        int iPreceding;
        int iFollowing;
        int iFollowing2;
        o oVar = this.f515b;
        oVar.j(i2);
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        r rVar = (r) arrayList.get(i2 == length ? p053t1.m.Z(arrayList) : K1.j.y(arrayList, i2));
        C0038b c0038b = rVar.a;
        int iB = rVar.b(i2);
        E0.d dVarJ = c0038b.f532d.j();
        dVarJ.a(iB);
        BreakIterator breakIterator = (BreakIterator) dVarJ.f668e;
        if (dVarJ.f(breakIterator.preceding(iB))) {
            dVarJ.a(iB);
            iPreceding = iB;
            while (iPreceding != -1 && (!dVarJ.f(iPreceding) || dVarJ.d(iPreceding))) {
                dVarJ.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            dVarJ.a(iB);
            if (dVarJ.e(iB)) {
                iPreceding = (!breakIterator.isBoundary(iB) || dVarJ.c(iB)) ? breakIterator.preceding(iB) : iB;
            } else {
                iPreceding = dVarJ.c(iB) ? breakIterator.preceding(iB) : -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iB;
        }
        dVarJ.a(iB);
        if (dVarJ.d(breakIterator.following(iB))) {
            dVarJ.a(iB);
            iFollowing = iB;
            while (iFollowing != -1 && (dVarJ.f(iFollowing) || !dVarJ.d(iFollowing))) {
                dVarJ.a(iFollowing);
                iFollowing = breakIterator.following(iFollowing);
            }
        } else {
            dVarJ.a(iB);
            if (dVarJ.c(iB)) {
                iFollowing2 = (!breakIterator.isBoundary(iB) || dVarJ.e(iB)) ? breakIterator.following(iB) : iB;
            } else if (dVarJ.e(iB)) {
                iFollowing2 = breakIterator.following(iB);
            } else {
                iFollowing = -1;
            }
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iB = iFollowing;
        }
        return rVar.a(H1.a.c(iPreceding, iB), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.f515b + ", size=" + ((Object) O0.j.b(this.f516c)) + ", firstBaseline=" + this.f517d + ", lastBaseline=" + this.f518e + ", placeholderRects=" + this.f519f + ')';
    }
}
