package L1;

import A.I;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends p {
    public static boolean a0(CharSequence charSequence, String str, boolean z2) {
        F1.j.e(charSequence, "<this>");
        F1.j.e(str, "other");
        return f0(charSequence, str, 0, z2, 2) >= 0;
    }

    public static String b0(String str, int i2) {
        F1.j.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested character count " + i2 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        String strSubstring = str.substring(i2);
        F1.j.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int c0(CharSequence charSequence) {
        F1.j.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int d0(int i2, CharSequence charSequence, String str, boolean z2) {
        F1.j.e(charSequence, "<this>");
        F1.j.e(str, "string");
        if (!z2 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i2);
        }
        int length = charSequence.length();
        if (i2 < 0) {
            i2 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        I1.d dVar = new I1.d(i2, length, 1);
        boolean z3 = charSequence instanceof String;
        int i3 = dVar.f1722j;
        int i4 = dVar.f1721i;
        int i5 = dVar.f1720h;
        if (z3 && (str instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!p.U(str, 0, (String) charSequence, i5, str.length(), z2)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
            return -1;
        }
        if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!k0(str, 0, charSequence, i5, str.length(), z2)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static int e0(CharSequence charSequence, char c2, int i2, boolean z2, int i3) {
        char upperCase;
        char upperCase2;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        F1.j.e(charSequence, "<this>");
        if (!z2 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c2, i2);
        }
        char[] cArr = {c2};
        F1.j.e(charSequence, "<this>");
        if (!z2 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length == 1) {
                return ((String) charSequence).indexOf(cArr[0], i2);
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int iC0 = c0(charSequence);
        if (i2 <= iC0) {
            loop0: while (true) {
                char cCharAt = charSequence.charAt(i2);
                for (char c3 : cArr) {
                    if (c3 == cCharAt || (z2 && ((upperCase = Character.toUpperCase(c3)) == (upperCase2 = Character.toUpperCase(cCharAt)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                        break loop0;
                    }
                }
                if (i2 != iC0) {
                    i2++;
                }
            }
            return i2;
        }
        return -1;
    }

    public static /* synthetic */ int f0(CharSequence charSequence, String str, int i2, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return d0(i2, charSequence, str, z2);
    }

    public static boolean g0(CharSequence charSequence) {
        F1.j.e(charSequence, "<this>");
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!K1.j.J(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static K1.f h0(CharSequence charSequence) {
        F1.j.e(charSequence, "<this>");
        c cVarJ0 = j0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0);
        return new K1.f(1, new I(charSequence, 7), cVarJ0);
    }

    public static List i0(CharSequence charSequence) {
        F1.j.e(charSequence, "<this>");
        return K1.i.a0(h0(charSequence));
    }

    public static c j0(CharSequence charSequence, String[] strArr, boolean z2, int i2) {
        m0(i2);
        return new c(charSequence, 0, i2, new q(p053t1.k.T(strArr), z2));
    }

    public static final boolean k0(CharSequence charSequence, int i2, CharSequence charSequence2, int i3, int i4, boolean z2) {
        char upperCase;
        char upperCase2;
        F1.j.e(charSequence, "<this>");
        F1.j.e(charSequence2, "other");
        if (i3 < 0 || i2 < 0 || i2 > charSequence.length() - i4 || i3 > charSequence2.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            char cCharAt = charSequence.charAt(i2 + i5);
            char cCharAt2 = charSequence2.charAt(i3 + i5);
            if (cCharAt != cCharAt2 && (!z2 || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    public static String l0(String str, String str2) {
        if (!str.startsWith(str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        F1.j.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void m0(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException(B.j.f("Limit must be non-negative, but was ", i2).toString());
        }
    }

    public static final List n0(int i2, CharSequence charSequence, String str, boolean z2) {
        m0(i2);
        int length = 0;
        int iD0 = d0(0, charSequence, str, z2);
        if (iD0 == -1 || i2 == 1) {
            return S1.a.F(charSequence.toString());
        }
        boolean z3 = i2 > 0;
        int i3 = 10;
        if (z3 && i2 <= 10) {
            i3 = i2;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(length, iD0).toString());
            length = str.length() + iD0;
            if (z3 && arrayList.size() == i2 - 1) {
                break;
            }
            iD0 = d0(length, charSequence, str, z2);
        } while (iD0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static String o0(String str, String str2) {
        F1.j.e(str2, "delimiter");
        int iF0 = f0(str, str2, 0, false, 6);
        if (iF0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iF0, str.length());
        F1.j.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String p0(String str, char c2) {
        F1.j.e(str, "<this>");
        F1.j.e(str, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(c2, c0(str));
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        F1.j.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String q0(String str, int i2) {
        F1.j.e(str, "<this>");
        if (i2 < 0) {
            throw new IllegalArgumentException(("Requested character count " + i2 + " is less than zero.").toString());
        }
        int length = str.length();
        if (i2 > length) {
            i2 = length;
        }
        String strSubstring = str.substring(0, i2);
        F1.j.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence r0(CharSequence charSequence) {
        F1.j.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            boolean zJ = K1.j.J(charSequence.charAt(!z2 ? i2 : length));
            if (z2) {
                if (!zJ) {
                    break;
                }
                length--;
            } else if (zJ) {
                i2++;
            } else {
                z2 = true;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }
}
