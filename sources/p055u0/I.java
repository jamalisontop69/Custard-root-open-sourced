package p055u0;

import A0.h;
import A0.i;
import A0.p;
import E1.a;
import F1.j;
import X.c;
import android.view.View;
import android.view.translation.ViewTranslationCallback;
import p021i.q;

/* JADX INFO: loaded from: classes.dex */
public final class I implements ViewTranslationCallback {
    public static final I a = new I();

    /* JADX WARN: Code duplicated, block: B:23:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[LOOP:0: B:5:0x001d->B:24:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[EDGE_INSN: B:27:0x007b->B:25:0x007b BREAK  A[LOOP:0: B:5:0x001d->B:24:0x0078], SYNTHETIC] */
    public final boolean onClearTranslation(View view) {
        a aVar;
        j.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C0618u) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f3267n = 1;
        q qVarE = contentCaptureManager$ui_release.e();
        Object[] objArr = qVarE.f4928c;
        long[] jArr = qVarE.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            i iVar = ((H0) objArr[(i2 << 3) + i4]).a.f133d;
                            if (H1.a.y(iVar, p.f175w) != null) {
                                Object obj = iVar.f125h.get(h.f111l);
                                if (obj == null) {
                                    obj = null;
                                }
                                A0.a aVar2 = (A0.a) obj;
                                if (aVar2 != null && (aVar = (a) aVar2.f90b) != null) {
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0080 A[LOOP:0: B:5:0x001d->B:24:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[EDGE_INSN: B:27:0x0083->B:25:0x0083 BREAK  A[LOOP:0: B:5:0x001d->B:24:0x0080], SYNTHETIC] */
    public final boolean onHideTranslation(View view) {
        E1.c cVar;
        j.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C0618u) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f3267n = 1;
        q qVarE = contentCaptureManager$ui_release.e();
        Object[] objArr = qVarE.f4928c;
        long[] jArr = qVarE.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            i iVar = ((H0) objArr[(i2 << 3) + i4]).a.f133d;
                            if (j.a(H1.a.y(iVar, p.f175w), Boolean.TRUE)) {
                                Object obj = iVar.f125h.get(h.f110k);
                                if (obj == null) {
                                    obj = null;
                                }
                                A0.a aVar = (A0.a) obj;
                                if (aVar != null && (cVar = (E1.c) aVar.f90b) != null) {
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        E1.c cVar;
        j.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        c contentCaptureManager$ui_release = ((C0618u) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f3267n = 2;
        q qVarE = contentCaptureManager$ui_release.e();
        Object[] objArr = qVarE.f4928c;
        long[] jArr = qVarE.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        i iVar = ((H0) objArr[(i2 << 3) + i4]).a.f133d;
                        if (j.a(H1.a.y(iVar, p.f175w), Boolean.FALSE)) {
                            Object obj = iVar.f125h.get(h.f110k);
                            if (obj == null) {
                                obj = null;
                            }
                            A0.a aVar = (A0.a) obj;
                            if (aVar != null && (cVar = (E1.c) aVar.f90b) != null) {
                            }
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return true;
                }
            }
            if (i2 == length) {
                return true;
            }
            i2++;
        }
    }
}
