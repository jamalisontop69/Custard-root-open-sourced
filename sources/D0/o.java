package D0;

import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f638c;

    public o(int i2, int i3, boolean z2) {
        this.a = i2;
        this.f637b = i3;
        this.f638c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && this.f637b == oVar.f637b && this.f638c == oVar.f638c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f638c) + AbstractC0382j.a(this.f637b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.a + ", end=" + this.f637b + ", isRtl=" + this.f638c + ')';
    }
}
