package androidx.compose.ui.semantics;

import E1.c;
import F1.j;
import V.m;
import V.n;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends Q implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4215c;

    public AppendedSemanticsElement(c cVar, boolean z2) {
        this.f4214b = z2;
        this.f4215c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f4214b == appendedSemanticsElement.f4214b && j.a(this.f4215c, appendedSemanticsElement.f4215c);
    }

    public final int hashCode() {
        return this.f4215c.hashCode() + (Boolean.hashCode(this.f4214b) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        A0.c cVar = new A0.c();
        cVar.f92u = this.f4214b;
        cVar.f93v = false;
        cVar.f94w = this.f4215c;
        return cVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        A0.c cVar = (A0.c) nVar;
        cVar.f92u = this.f4214b;
        cVar.f94w = this.f4215c;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f4214b + ", properties=" + this.f4215c + ')';
    }
}
