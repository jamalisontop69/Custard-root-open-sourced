package p066y;

import F1.j;
import I0.l;
import I0.o;
import I0.p;
import J0.b;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final S f7545g = new S(0, 127);
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f7546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f7549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f7550f;

    public S(int i2, int i3) {
        i2 = (i3 & 8) != 0 ? -1 : i2;
        this.a = -1;
        this.f7546b = null;
        this.f7547c = 0;
        this.f7548d = i2;
        this.f7549e = null;
        this.f7550f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s2 = (S) obj;
        if (!o.a(this.a, s2.a) || !j.a(this.f7546b, s2.f7546b) || !p.a(this.f7547c, s2.f7547c) || !l.a(this.f7548d, s2.f7548d)) {
            return false;
        }
        s2.getClass();
        return j.a(null, null) && j.a(this.f7549e, s2.f7549e) && j.a(this.f7550f, s2.f7550f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.f7546b;
        int iA = AbstractC0382j.a(this.f7548d, AbstractC0382j.a(this.f7547c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f7549e;
        int iHashCode2 = (iA + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        b bVar = this.f7550f;
        return iHashCode2 + (bVar != null ? bVar.f2047h.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) o.b(this.a)) + ", autoCorrectEnabled=" + this.f7546b + ", keyboardType=" + ((Object) p.b(this.f7547c)) + ", imeAction=" + ((Object) l.b(this.f7548d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f7549e + ", hintLocales=" + this.f7550f + ')';
    }
}
