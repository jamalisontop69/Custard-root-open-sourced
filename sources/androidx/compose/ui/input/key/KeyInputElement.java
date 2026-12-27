package androidx.compose.ui.input.key;

import E1.c;
import F1.j;
import V.n;
import p031l0.e;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4194c;

    public KeyInputElement(c cVar, c cVar2) {
        this.f4193b = cVar;
        this.f4194c = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return j.a(this.f4193b, keyInputElement.f4193b) && j.a(this.f4194c, keyInputElement.f4194c);
    }

    public final int hashCode() {
        c cVar = this.f4193b;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.f4194c;
        return iHashCode + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @Override // p052t0.Q
    public final n j() {
        e eVar = new e();
        eVar.f5372u = this.f4193b;
        eVar.f5373v = this.f4194c;
        return eVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        e eVar = (e) nVar;
        eVar.f5372u = this.f4193b;
        eVar.f5373v = this.f4194c;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f4193b + ", onPreKeyEvent=" + this.f4194c + ')';
    }
}
