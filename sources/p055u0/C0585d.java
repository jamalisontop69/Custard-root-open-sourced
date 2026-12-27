package p055u0;

import A0.m;
import C0.H;
import C0.o;
import F1.j;
import N0.h;

/* JADX INFO: renamed from: u0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0585d extends AbstractC0581b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0585d f7243e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f7244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f7245d;

    @Override // p055u0.AbstractC0581b
    public final int[] a(int i2) {
        int iC;
        if (c().length() <= 0 || i2 >= c().length()) {
            return null;
        }
        try {
            m mVar = this.f7245d;
            if (mVar == null) {
                j.h("node");
                throw null;
            }
            int iRound = Math.round(mVar.e().c());
            if (i2 <= 0) {
                i2 = 0;
            }
            H h2 = this.f7244c;
            if (h2 == null) {
                j.h("layoutResult");
                throw null;
            }
            int iE = h2.e(i2);
            H h3 = this.f7244c;
            if (h3 == null) {
                j.h("layoutResult");
                throw null;
            }
            float fD = h3.f515b.d(iE) + iRound;
            H h4 = this.f7244c;
            if (h4 == null) {
                j.h("layoutResult");
                throw null;
            }
            o oVar = h4.f515b;
            if (fD < oVar.d(oVar.f566f - 1)) {
                H h5 = this.f7244c;
                if (h5 == null) {
                    j.h("layoutResult");
                    throw null;
                }
                iC = h5.f515b.c(fD);
            } else {
                H h6 = this.f7244c;
                if (h6 == null) {
                    j.h("layoutResult");
                    throw null;
                }
                iC = h6.f515b.f566f;
            }
            return b(i2, e(iC - 1, h.f2326h) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p055u0.AbstractC0581b
    public final int[] d(int i2) {
        int iC;
        if (c().length() <= 0 || i2 <= 0) {
            return null;
        }
        try {
            m mVar = this.f7245d;
            if (mVar == null) {
                j.h("node");
                throw null;
            }
            int iRound = Math.round(mVar.e().c());
            int length = c().length();
            if (length <= i2) {
                i2 = length;
            }
            H h2 = this.f7244c;
            if (h2 == null) {
                j.h("layoutResult");
                throw null;
            }
            int iE = h2.e(i2);
            H h3 = this.f7244c;
            if (h3 == null) {
                j.h("layoutResult");
                throw null;
            }
            float fD = h3.f515b.d(iE) - iRound;
            if (fD > 0.0f) {
                H h4 = this.f7244c;
                if (h4 == null) {
                    j.h("layoutResult");
                    throw null;
                }
                iC = h4.f515b.c(fD);
            } else {
                iC = 0;
            }
            if (i2 == c().length() && iC < iE) {
                iC++;
            }
            return b(e(iC, h.f2327i), i2);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i2, h hVar) {
        H h2 = this.f7244c;
        if (h2 == null) {
            j.h("layoutResult");
            throw null;
        }
        int iH = h2.h(i2);
        H h3 = this.f7244c;
        if (h3 == null) {
            j.h("layoutResult");
            throw null;
        }
        if (hVar != h3.i(iH)) {
            H h4 = this.f7244c;
            if (h4 != null) {
                return h4.h(i2);
            }
            j.h("layoutResult");
            throw null;
        }
        H h5 = this.f7244c;
        if (h5 != null) {
            return h5.d(i2, false) - 1;
        }
        j.h("layoutResult");
        throw null;
    }
}
