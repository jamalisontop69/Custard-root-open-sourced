package C0;

import D0.C0051b;
import M1.C0183q;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p006c0.AbstractC0301c;
import p006c0.AbstractC0313o;
import p006c0.InterfaceC0315q;

/* JADX INFO: renamed from: C0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0038b {
    public final K0.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.B f532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f534f;

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    public C0038b(K0.d dVar, int i2, boolean z2, long j2) {
        int i3;
        int i4;
        M0.b[] bVarArr;
        List list;
        p003b0.d dVar2;
        float fH;
        this.a = dVar;
        this.f530b = i2;
        this.f531c = j2;
        if (O0.a.i(j2) != 0 || O0.a.j(j2) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        if (i2 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0".toString());
        }
        K k2 = dVar.f2106b;
        CharSequence charSequence = dVar.f2112h;
        CharSequence charSequence2 = charSequence;
        if (z2) {
            charSequence2 = charSequence;
            if (!O0.m.a(k2.a.f494h, p031l0.c.D(0))) {
                charSequence2 = charSequence;
                if (!O0.m.a(k2.a.f494h, O0.m.f2392c)) {
                    u uVar = k2.f526b;
                    charSequence2 = charSequence;
                    if (!N0.i.a(uVar.a, Integer.MIN_VALUE)) {
                        int i5 = uVar.a;
                        charSequence2 = charSequence;
                        if (!N0.i.a(i5, 5)) {
                            charSequence2 = charSequence;
                            if (!N0.i.a(i5, 4)) {
                                int length = charSequence.length();
                                charSequence2 = charSequence;
                                if (length != 0) {
                                    Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                                    spannableString.setSpan(new F0.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence2 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f533e = charSequence2;
        int i6 = k2.f526b.a;
        int i7 = N0.i.a(i6, 1) ? 3 : N0.i.a(i6, 2) ? 4 : N0.i.a(i6, 3) ? 2 : (!N0.i.a(i6, 5) && N0.i.a(i6, 6)) ? 1 : 0;
        u uVar2 = k2.f526b;
        boolean zA = N0.i.a(uVar2.a, 4);
        int i8 = N0.d.a(uVar2.f589h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i9 = uVar2.f588g;
        int i10 = i9 & 255;
        if (p031l0.c.s(i10, 1)) {
            i3 = 0;
        } else if (p031l0.c.s(i10, 2)) {
            i3 = 1;
        } else if (p031l0.c.s(i10, 3)) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int i11 = (i9 >> 8) & 255;
        if (H1.a.r(i11, 1)) {
            i4 = 0;
        } else if (H1.a.r(i11, 2)) {
            i4 = 1;
        } else if (H1.a.r(i11, 3)) {
            i4 = 2;
        } else if (H1.a.r(i11, 4)) {
            i4 = 3;
        } else {
            i4 = 0;
        }
        int i12 = (i9 >> 16) & 255;
        int i13 = (i12 != 1 && i12 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z2 ? TextUtils.TruncateAt.END : null;
        D0.B bA = a(i7, zA ? 1 : 0, truncateAt, i2, i8, i3, i4, i13);
        if (!z2 || bA.a() <= O0.a.g(j2) || i2 <= 1) {
            this.f532d = bA;
        } else {
            int iG = O0.a.g(j2);
            int i14 = 0;
            while (true) {
                int i15 = bA.f620g;
                if (i14 >= i15) {
                    i14 = i15;
                    break;
                } else if (bA.e(i14) > iG) {
                    break;
                } else {
                    i14++;
                }
            }
            if (i14 >= 0 && i14 != this.f530b) {
                bA = a(i7, zA ? 1 : 0, truncateAt, i14 < 1 ? 1 : i14, i8, i3, i4, i13);
            }
            this.f532d = bA;
        }
        K0.f fVar = this.a.f2111g;
        D d2 = k2.a;
        fVar.c(d2.a.b(), S1.b.y(d(), b()), d2.a.c());
        D0.B b2 = this.f532d;
        if (b2.f619f.getText() instanceof Spanned) {
            Layout layout = b2.f619f;
            CharSequence text = layout.getText();
            F1.j.c(text, "null cannot be cast to non-null type android.text.Spanned");
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), M0.b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                F1.j.c(text2, "null cannot be cast to non-null type android.text.Spanned");
                bVarArr = (M0.b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), M0.b.class);
            } else {
                bVarArr = null;
            }
        } else {
            bVarArr = null;
        }
        if (bVarArr != null) {
            int i16 = 0;
            while (true) {
                if (!(i16 < bVarArr.length)) {
                    break;
                }
                int i17 = i16 + 1;
                try {
                    bVarArr[i16].f2196c.setValue(new p003b0.f(S1.b.y(d(), b())));
                    i16 = i17;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new NoSuchElementException(e2.getMessage());
                }
            }
        }
        CharSequence charSequence3 = this.f533e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), F0.i.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                F0.i iVar = (F0.i) obj;
                int spanStart = spanned2.getSpanStart(iVar);
                int spanEnd = spanned2.getSpanEnd(iVar);
                int lineForOffset = this.f532d.f619f.getLineForOffset(spanStart);
                boolean z3 = lineForOffset >= this.f530b;
                boolean z4 = this.f532d.f619f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f532d.f619f.getEllipsisStart(lineForOffset);
                boolean z5 = spanEnd > this.f532d.f(lineForOffset);
                if (z4 || z5 || z3) {
                    dVar2 = null;
                } else {
                    int iOrdinal = (this.f532d.f619f.isRtlCharAt(spanStart) ? N0.h.f2327i : N0.h.f2326h).ordinal();
                    if (iOrdinal == 0) {
                        fH = this.f532d.h(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new C0183q();
                        }
                        fH = this.f532d.h(spanStart, false) - iVar.c();
                    }
                    float fC = iVar.c() + fH;
                    float fD = this.f532d.d(lineForOffset) - iVar.b();
                    dVar2 = new p003b0.d(fH, fD, fC, iVar.b() + fD);
                }
                arrayList.add(dVar2);
            }
            list = arrayList;
        } else {
            list = p053t1.t.f6911h;
        }
        this.f534f = list;
    }

    public final D0.B a(int i2, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, int i6, int i7, int i8) {
        w wVar;
        float fD = d();
        K0.d dVar = this.a;
        K0.f fVar = dVar.f2111g;
        K0.a aVar = K0.b.a;
        y yVar = dVar.f2106b.f527c;
        return new D0.B(this.f533e, fD, fVar, i2, truncateAt, dVar.f2116l, (yVar == null || (wVar = yVar.f594b) == null) ? false : wVar.a, i4, i6, i7, i8, i5, i3, dVar.f2113i);
    }

    public final float b() {
        return this.f532d.a();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    public final long c(p003b0.d dVar, int i2, C.r rVar) {
        int i3;
        char c2;
        int[] iArrA;
        RectF rectFA = p006c0.I.A(dVar);
        int i4 = (!(i2 == 0) && i2 == 1) ? 1 : 0;
        C0037a c0037a = new C0037a(rVar, 0);
        int i5 = Build.VERSION.SDK_INT;
        D0.B b2 = this.f532d;
        if (i5 >= 34) {
            b2.getClass();
            iArrA = C0051b.a.a(b2, rectFA, i4, c0037a);
            c2 = 1;
        } else {
            q qVarC = b2.c();
            Layout layout = b2.f619f;
            A.z zVar = i4 == 1 ? new A.z(layout.getText(), 2, b2.j()) : new A.z(layout.getText(), 1, b2.a);
            int lineForVertical = layout.getLineForVertical((int) rectFA.top);
            if (rectFA.top <= b2.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < b2.f620g) {
                int i6 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFA.bottom);
                if (lineForVertical2 != 0 || rectFA.bottom >= b2.g(0)) {
                    int iD = D0.w.d(b2, layout, qVarC, i6, rectFA, zVar, c0037a, true);
                    while (true) {
                        i3 = i6;
                        if (iD != -1 || i3 >= lineForVertical2) {
                            break;
                        }
                        i6 = i3 + 1;
                        iD = D0.w.d(b2, layout, qVarC, i6, rectFA, zVar, c0037a, true);
                    }
                    if (iD == -1) {
                        c2 = 1;
                        iArrA = null;
                    } else {
                        int i7 = i3;
                        int i8 = iD;
                        int iD2 = D0.w.d(b2, layout, qVarC, lineForVertical2, rectFA, zVar, c0037a, false);
                        int i9 = lineForVertical2;
                        while (iD2 == -1) {
                            int i10 = i7;
                            if (i10 >= i9) {
                                break;
                            }
                            int i11 = i9 - 1;
                            iD2 = D0.w.d(b2, layout, qVarC, i11, rectFA, zVar, c0037a, false);
                            i7 = i10;
                            i9 = i11;
                        }
                        if (iD2 == -1) {
                            iArrA = null;
                            c2 = 1;
                        } else {
                            c2 = 1;
                            iArrA = new int[]{zVar.h(i8 + 1), zVar.i(iD2 - 1)};
                        }
                    }
                } else {
                    c2 = 1;
                    iArrA = null;
                }
            } else {
                c2 = 1;
                iArrA = null;
            }
        }
        return iArrA == null ? J.f523b : H1.a.c(iArrA[0], iArrA[c2]);
    }

    public final float d() {
        return O0.a.h(this.f531c);
    }

    public final void e(InterfaceC0315q interfaceC0315q) {
        Canvas canvasA = AbstractC0301c.a(interfaceC0315q);
        D0.B b2 = this.f532d;
        if (b2.f617d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, d(), b());
        }
        if (canvasA.getClipBounds(b2.p)) {
            int i2 = b2.f621h;
            if (i2 != 0) {
                canvasA.translate(0.0f, i2);
            }
            D0.A a = D0.C.a;
            a.a = canvasA;
            b2.f619f.draw(a);
            if (i2 != 0) {
                canvasA.translate(0.0f, (-1) * i2);
            }
        }
        if (b2.f617d) {
            canvasA.restore();
        }
    }

    public final void f(InterfaceC0315q interfaceC0315q, long j2, p006c0.M m2, N0.j jVar, p010e0.e eVar, int i2) {
        K0.d dVar = this.a;
        K0.f fVar = dVar.f2111g;
        int i3 = fVar.f2121c;
        fVar.d(j2);
        fVar.f(m2);
        fVar.g(jVar);
        fVar.e(eVar);
        fVar.b(i2);
        e(interfaceC0315q);
        dVar.f2111g.b(i3);
    }

    public final void g(InterfaceC0315q interfaceC0315q, AbstractC0313o abstractC0313o, float f2, p006c0.M m2, N0.j jVar, p010e0.e eVar, int i2) {
        K0.d dVar = this.a;
        K0.f fVar = dVar.f2111g;
        int i3 = fVar.f2121c;
        fVar.c(abstractC0313o, S1.b.y(d(), b()), f2);
        fVar.f(m2);
        fVar.g(jVar);
        fVar.e(eVar);
        fVar.b(i2);
        e(interfaceC0315q);
        dVar.f2111g.b(i3);
    }
}
