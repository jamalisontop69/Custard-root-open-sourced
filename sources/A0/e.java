package A0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f95d = new e(0.0f, new I1.a(0.0f, 0.0f));
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I1.a f96b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f97c = 0;

    public e(float f2, I1.a aVar) {
        this.a = f2;
        this.f96b = aVar;
        if (!(!Float.isNaN(f2))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && F1.j.a(this.f96b, eVar.f96b) && this.f97c == eVar.f97c;
    }

    public final int hashCode() {
        return ((this.f96b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.f97c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.f96b);
        sb.append(", steps=");
        return B.j.i(sb, this.f97c, ')');
    }
}
