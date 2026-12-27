package p027k;

import E1.c;
import F1.j;
import p030l.C;
import p030l.n0;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f5023b;

    public P(c cVar, n0 n0Var) {
        this.a = cVar;
        this.f5023b = n0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p = (P) obj;
        return j.a(this.a, p.a) && j.a(this.f5023b, p.f5023b);
    }

    public final int hashCode() {
        return this.f5023b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.f5023b + ')';
    }
}
