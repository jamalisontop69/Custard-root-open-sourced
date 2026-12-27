package p030l;

import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    public final AbstractC0390s a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f5322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5323c;

    public u0(AbstractC0390s abstractC0390s, A a, int i2) {
        this.a = abstractC0390s;
        this.f5322b = a;
        this.f5323c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return j.a(this.a, u0Var.a) && j.a(this.f5322b, u0Var.f5322b) && this.f5323c == u0Var.f5323c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5323c) + ((this.f5322b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.f5322b + ", arcMode=" + ((Object) ("ArcMode(value=" + this.f5323c + ')')) + ')';
    }
}
