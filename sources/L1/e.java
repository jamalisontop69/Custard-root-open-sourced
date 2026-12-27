package L1;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final Matcher a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f2184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f2185c;

    public e(Matcher matcher, CharSequence charSequence) {
        F1.j.e(charSequence, "input");
        this.a = matcher;
        this.f2184b = charSequence;
    }

    public final List a() {
        if (this.f2185c == null) {
            this.f2185c = new d(this);
        }
        d dVar = this.f2185c;
        F1.j.b(dVar);
        return dVar;
    }

    public final I1.d b() {
        Matcher matcher = this.a;
        return K1.j.T(matcher.start(), matcher.end());
    }

    public final e c() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f2184b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        F1.j.d(matcher2, "matcher(...)");
        return p031l0.c.g(matcher2, iEnd, charSequence);
    }
}
