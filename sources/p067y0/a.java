package p067y0;

import F1.j;
import p019h0.C0341f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final C0341f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7851b;

    public a(C0341f c0341f, int i2) {
        this.a = c0341f;
        this.f7851b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.a, aVar.a) && this.f7851b == aVar.f7851b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7851b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.a);
        sb.append(", configFlags=");
        return B.j.i(sb, this.f7851b, ')');
    }
}
