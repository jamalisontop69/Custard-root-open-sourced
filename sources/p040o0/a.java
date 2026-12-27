package p040o0;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6101b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && Float.compare(this.f6101b, aVar.f6101b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6101b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.a);
        sb.append(", dataPoint=");
        return j.h(sb, this.f6101b, ')');
    }
}
