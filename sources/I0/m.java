package I0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f1698g = new m(false, 0, true, 1, 1, J0.b.f2046j);
    public final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J0.b f1703f;

    public m(boolean z2, int i2, boolean z3, int i3, int i4, J0.b bVar) {
        this.a = z2;
        this.f1699b = i2;
        this.f1700c = z3;
        this.f1701d = i3;
        this.f1702e = i4;
        this.f1703f = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.a != mVar.a || !o.a(this.f1699b, mVar.f1699b) || this.f1700c != mVar.f1700c || !p.a(this.f1701d, mVar.f1701d) || !l.a(this.f1702e, mVar.f1702e)) {
            return false;
        }
        mVar.getClass();
        return F1.j.a(null, null) && F1.j.a(this.f1703f, mVar.f1703f);
    }

    public final int hashCode() {
        return this.f1703f.f2047h.hashCode() + AbstractC0382j.a(this.f1702e, AbstractC0382j.a(this.f1701d, B.j.d(AbstractC0382j.a(this.f1699b, Boolean.hashCode(this.a) * 31, 31), 31, this.f1700c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) o.b(this.f1699b)) + ", autoCorrect=" + this.f1700c + ", keyboardType=" + ((Object) p.b(this.f1701d)) + ", imeAction=" + ((Object) l.b(this.f1702e)) + ", platformImeOptions=null, hintLocales=" + this.f1703f + ')';
    }
}
