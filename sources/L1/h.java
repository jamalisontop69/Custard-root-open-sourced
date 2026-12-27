package L1;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pattern f2189h;

    public h(String str) {
        Pattern patternCompile = Pattern.compile(str);
        F1.j.d(patternCompile, "compile(...)");
        this.f2189h = patternCompile;
    }

    public static K1.f b(h hVar, String str) {
        F1.j.e(str, "input");
        if (str.length() >= 0) {
            return new K1.f(0, g.p, new f(hVar, str, 0));
        }
        StringBuilder sbJ = B.j.j(0, "Start index out of bounds: ", ", input length: ");
        sbJ.append(str.length());
        throw new IndexOutOfBoundsException(sbJ.toString());
    }

    public final e a(String str, int i2) {
        F1.j.e(str, "input");
        Matcher matcher = this.f2189h.matcher(str);
        F1.j.d(matcher, "matcher(...)");
        return p031l0.c.g(matcher, i2, str);
    }

    public final String toString() {
        String string = this.f2189h.toString();
        F1.j.d(string, "toString(...)");
        return string;
    }
}
