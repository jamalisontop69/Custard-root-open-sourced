package L1;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Charset a;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        F1.j.d(charsetForName, "forName(...)");
        a = charsetForName;
        F1.j.d(Charset.forName("UTF-16"), "forName(...)");
        F1.j.d(Charset.forName("UTF-16BE"), "forName(...)");
        F1.j.d(Charset.forName("UTF-16LE"), "forName(...)");
        F1.j.d(Charset.forName("US-ASCII"), "forName(...)");
        F1.j.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
