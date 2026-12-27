package p042p0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6118d;

    public b(float f2, float f3, int i2, long j2) {
        this.a = f2;
        this.f6116b = f3;
        this.f6117c = j2;
        this.f6118d = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.a == this.a && bVar.f6116b == this.f6116b && bVar.f6117c == this.f6117c && bVar.f6118d == this.f6118d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6118d) + j.b(j.a(this.f6116b, Float.hashCode(this.a) * 31, 31), 31, this.f6117c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.a);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.f6116b);
        sb.append(",uptimeMillis=");
        sb.append(this.f6117c);
        sb.append(",deviceId=");
        return j.i(sb, this.f6118d, ')');
    }
}
