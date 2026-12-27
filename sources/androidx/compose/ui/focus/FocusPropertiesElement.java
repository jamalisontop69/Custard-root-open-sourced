package androidx.compose.ui.focus;

import F1.j;
import V.n;
import p000a0.m;
import p000a0.o;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f4165b;

    public FocusPropertiesElement(m mVar) {
        this.f4165b = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && j.a(this.f4165b, ((FocusPropertiesElement) obj).f4165b);
    }

    public final int hashCode() {
        return this.f4165b.hashCode();
    }

    @Override // p052t0.Q
    public final n j() {
        o oVar = new o();
        oVar.f3962u = this.f4165b;
        return oVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((o) nVar).f3962u = this.f4165b;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f4165b + ')';
    }
}
