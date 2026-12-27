package p033m;

import F1.j;
import O0.e;
import p006c0.AbstractC0313o;
import p006c0.P;

/* JADX INFO: renamed from: m.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0416t {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0313o f5559b;

    public C0416t(float f2, P p) {
        this.a = f2;
        this.f5559b = p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0416t)) {
            return false;
        }
        C0416t c0416t = (C0416t) obj;
        return e.a(this.a, c0416t.a) && j.a(this.f5559b, c0416t.f5559b);
    }

    public final int hashCode() {
        return this.f5559b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) e.b(this.a)) + ", brush=" + this.f5559b + ')';
    }
}
