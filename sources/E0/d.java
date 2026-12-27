package E0;

import B.j;
import C.C0026o;
import D0.l;
import java.text.BreakIterator;
import java.util.Locale;
import p053t1.k;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final /* synthetic */ int a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f668e;

    public /* synthetic */ d() {
    }

    public void a(int i2) {
        int i3 = this.f665b;
        int i4 = this.f666c;
        if (i2 > i4 || i3 > i2) {
            StringBuilder sb = new StringBuilder("Invalid offset: ");
            sb.append(i2);
            sb.append(". Valid range is [");
            sb.append(i3);
            sb.append(" , ");
            throw new IllegalArgumentException(j.i(sb, i4, ']').toString());
        }
    }

    public int b() {
        C0026o c0026o = (C0026o) this.f668e;
        if (c0026o == null) {
            return ((String) this.f667d).length();
        }
        return (c0026o.f407b - c0026o.b()) + (((String) this.f667d).length() - (this.f666c - this.f665b));
    }

    public boolean c(int i2) {
        return i2 <= this.f666c && this.f665b + 1 <= i2 && Character.isLetterOrDigit(Character.codePointBefore(this.f667d, i2));
    }

    public boolean d(int i2) {
        int i3 = this.f665b + 1;
        if (i2 > this.f666c || i3 > i2) {
            return false;
        }
        return p031l0.c.H(Character.codePointBefore(this.f667d, i2));
    }

    public boolean e(int i2) {
        return i2 < this.f666c && this.f665b <= i2 && Character.isLetterOrDigit(Character.codePointAt(this.f667d, i2));
    }

    public boolean f(int i2) {
        if (i2 >= this.f666c || this.f665b > i2) {
            return false;
        }
        return p031l0.c.H(Character.codePointAt(this.f667d, i2));
    }

    public void g(int i2, int i3, String str) {
        if (i2 > i3) {
            throw new IllegalArgumentException(j.g("start index must be less than or equal to end index: ", i2, " > ", i3).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(j.f("start must be non-negative, but was ", i2).toString());
        }
        C0026o c0026o = (C0026o) this.f668e;
        if (c0026o == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i2, 64);
            int iMin2 = Math.min(((String) this.f667d).length() - i3, 64);
            String str2 = (String) this.f667d;
            int i4 = i2 - iMin;
            F1.j.c(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i4, i2, cArr, 0);
            String str3 = (String) this.f667d;
            int i5 = iMax - iMin2;
            int i6 = iMin2 + i3;
            F1.j.c(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i3, i6, cArr, i5);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C0026o c0026o2 = new C0026o();
            c0026o2.f407b = iMax;
            c0026o2.f410e = cArr;
            c0026o2.f408c = length;
            c0026o2.f409d = i5;
            this.f668e = c0026o2;
            this.f665b = i4;
            this.f666c = i6;
            return;
        }
        int i7 = this.f665b;
        int i8 = i2 - i7;
        int i9 = i3 - i7;
        if (i8 < 0 || i9 > c0026o.f407b - c0026o.b()) {
            this.f667d = toString();
            this.f668e = null;
            this.f665b = -1;
            this.f666c = -1;
            g(i2, i3, str);
            return;
        }
        int length2 = str.length() - (i9 - i8);
        if (length2 > c0026o.b()) {
            int iB = length2 - c0026o.b();
            int i10 = c0026o.f407b;
            do {
                i10 *= 2;
            } while (i10 - c0026o.f407b < iB);
            char[] cArr2 = new char[i10];
            k.U((char[]) c0026o.f410e, cArr2, 0, 0, c0026o.f408c);
            int i11 = c0026o.f407b;
            int i12 = c0026o.f409d;
            int i13 = i11 - i12;
            int i14 = i10 - i13;
            k.U((char[]) c0026o.f410e, cArr2, i14, i12, i13 + i12);
            c0026o.f410e = cArr2;
            c0026o.f407b = i10;
            c0026o.f409d = i14;
        }
        int i15 = c0026o.f408c;
        if (i8 < i15 && i9 <= i15) {
            int i16 = i15 - i9;
            char[] cArr3 = (char[]) c0026o.f410e;
            k.U(cArr3, cArr3, c0026o.f409d - i16, i9, i15);
            c0026o.f408c = i8;
            c0026o.f409d -= i16;
        } else if (i8 >= i15 || i9 < i15) {
            int iB2 = c0026o.b() + i8;
            int iB3 = c0026o.b() + i9;
            int i17 = c0026o.f409d;
            char[] cArr4 = (char[]) c0026o.f410e;
            k.U(cArr4, cArr4, c0026o.f408c, i17, iB2);
            c0026o.f408c += iB2 - i17;
            c0026o.f409d = iB3;
        } else {
            c0026o.f409d = c0026o.b() + i9;
            c0026o.f408c = i8;
        }
        str.getChars(0, str.length(), (char[]) c0026o.f410e, c0026o.f408c);
        c0026o.f408c = str.length() + c0026o.f408c;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                C0026o c0026o = (C0026o) this.f668e;
                if (c0026o == null) {
                    return (String) this.f667d;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(this.f667d, 0, this.f665b);
                sb.append((char[]) c0026o.f410e, 0, c0026o.f408c);
                char[] cArr = (char[]) c0026o.f410e;
                int i2 = c0026o.f409d;
                sb.append(cArr, i2, c0026o.f407b - i2);
                String str = (String) this.f667d;
                sb.append((CharSequence) str, this.f666c, str.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d(CharSequence charSequence, int i2, Locale locale) {
        this.f667d = charSequence;
        if (charSequence.length() < 0) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (i2 < 0 || i2 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f668e = wordInstance;
        this.f665b = Math.max(0, -50);
        this.f666c = Math.min(charSequence.length(), i2 + 50);
        wordInstance.setText(new l(charSequence, i2));
    }
}
