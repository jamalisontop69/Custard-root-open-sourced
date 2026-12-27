package B;

import J.C0114d;
import J.r;
import p006c0.C0316s;
import p052t0.C0536h;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static int a(float f2, int i2, int i3) {
        return (Float.hashCode(f2) + i2) * i3;
    }

    public static int b(int i2, int i3, long j2) {
        return (Long.hashCode(j2) + i2) * i3;
    }

    public static int c(int i2, int i3, String str) {
        return (str.hashCode() + i2) * i3;
    }

    public static int d(int i2, int i3, boolean z2) {
        return (Boolean.hashCode(z2) + i2) * i3;
    }

    public static Object e(r rVar, boolean z2, int i2) {
        rVar.r(z2);
        rVar.U(i2);
        return rVar.K();
    }

    public static String f(String str, int i2) {
        return str + i2;
    }

    public static String g(String str, int i2, String str2, int i3) {
        return str + i2 + str2 + i3;
    }

    public static String h(StringBuilder sb, float f2, char c2) {
        sb.append(f2);
        sb.append(c2);
        return sb.toString();
    }

    public static String i(StringBuilder sb, int i2, char c2) {
        sb.append(i2);
        sb.append(c2);
        return sb.toString();
    }

    public static StringBuilder j(int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder k(String str, String str2) {
        F1.j.d(str, str2);
        return new StringBuilder();
    }

    public static void l(int i2, int i3, int i4, int i5, int i6) {
        S1.b.p(i2);
        S1.b.p(i3);
        S1.b.p(i4);
        S1.b.p(i5);
        S1.b.p(i6);
    }

    public static void m(int i2, r rVar, int i3, C0536h c0536h) {
        rVar.e0(Integer.valueOf(i2));
        rVar.c(Integer.valueOf(i3), c0536h);
    }

    public static void n(long j2, StringBuilder sb, String str) {
        sb.append((Object) C0316s.i(j2));
        sb.append(str);
    }

    public static /* synthetic */ void o(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void p(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ void q(Object obj) {
        throw new ClassCastException();
    }

    public static void r(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C0114d.V(sb.toString());
        throw null;
    }

    public static /* synthetic */ String s(int i2) {
        if (i2 == 1) {
            return "Measuring";
        }
        if (i2 == 2) {
            return "LookaheadMeasuring";
        }
        if (i2 == 3) {
            return "LayingOut";
        }
        if (i2 != 4) {
            return i2 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }
}
