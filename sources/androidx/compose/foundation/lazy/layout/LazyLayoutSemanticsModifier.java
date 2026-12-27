package androidx.compose.foundation.lazy.layout;

import F1.j;
import V.n;
import p039o.N;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p054u.L;
import p054u.P;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.a f4075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f4076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f4077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4079f;

    public LazyLayoutSemanticsModifier(J1.c cVar, L l2, N n2, boolean z2, boolean z3) {
        this.f4075b = cVar;
        this.f4076c = l2;
        this.f4077d = n2;
        this.f4078e = z2;
        this.f4079f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f4075b == lazyLayoutSemanticsModifier.f4075b && j.a(this.f4076c, lazyLayoutSemanticsModifier.f4076c) && this.f4077d == lazyLayoutSemanticsModifier.f4077d && this.f4078e == lazyLayoutSemanticsModifier.f4078e && this.f4079f == lazyLayoutSemanticsModifier.f4079f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4079f) + B.j.d((this.f4077d.hashCode() + ((this.f4076c.hashCode() + (this.f4075b.hashCode() * 31)) * 31)) * 31, 31, this.f4078e);
    }

    @Override // p052t0.Q
    public final n j() {
        return new P((J1.c) this.f4075b, this.f4076c, this.f4077d, this.f4078e, this.f4079f);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        P p = (P) nVar;
        p.f6959u = this.f4075b;
        p.f6960v = this.f4076c;
        N n2 = p.f6961w;
        N n3 = this.f4077d;
        if (n2 != n3) {
            p.f6961w = n3;
            AbstractC0534f.o(p);
        }
        boolean z2 = p.f6962x;
        boolean z3 = this.f4078e;
        boolean z4 = this.f4079f;
        if (z2 == z3 && p.f6963y == z4) {
            return;
        }
        p.f6962x = z3;
        p.f6963y = z4;
        p.I0();
        AbstractC0534f.o(p);
    }
}
