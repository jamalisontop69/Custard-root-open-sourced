package C;

import p030l.AbstractC0382j;

/* JADX INFO: renamed from: C.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0027p {
    public final N0.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f412c;

    public C0027p(N0.h hVar, int i2, long j2) {
        this.a = hVar;
        this.f411b = i2;
        this.f412c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0027p)) {
            return false;
        }
        C0027p c0027p = (C0027p) obj;
        return this.a == c0027p.a && this.f411b == c0027p.f411b && this.f412c == c0027p.f412c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f412c) + AbstractC0382j.a(this.f411b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.a + ", offset=" + this.f411b + ", selectableId=" + this.f412c + ')';
    }
}
