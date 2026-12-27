package N0;

import p006c0.AbstractC0313o;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m {
    public final long a;

    public c(long j2) {
        this.a = j2;
        if (j2 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // N0.m
    public final long a() {
        return this.a;
    }

    @Override // N0.m
    public final AbstractC0313o b() {
        return null;
    }

    @Override // N0.m
    public final float c() {
        return C0316s.d(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && C0316s.c(this.a, ((c) obj).a);
    }

    public final int hashCode() {
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C0316s.i(this.a)) + ')';
    }
}
