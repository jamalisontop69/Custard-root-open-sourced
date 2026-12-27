package androidx.compose.foundation;

import A0.f;
import V.n;
import p033m.C0419w;
import p033m.V;
import p044q.j;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f3997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f3998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f4001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E1.a f4002g;

    public ClickableElement(j jVar, V v2, boolean z2, String str, f fVar, E1.a aVar) {
        this.f3997b = jVar;
        this.f3998c = v2;
        this.f3999d = z2;
        this.f4000e = str;
        this.f4001f = fVar;
        this.f4002g = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return F1.j.a(this.f3997b, clickableElement.f3997b) && F1.j.a(this.f3998c, clickableElement.f3998c) && this.f3999d == clickableElement.f3999d && F1.j.a(this.f4000e, clickableElement.f4000e) && F1.j.a(this.f4001f, clickableElement.f4001f) && this.f4002g == clickableElement.f4002g;
    }

    public final int hashCode() {
        j jVar = this.f3997b;
        int iHashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        V v2 = this.f3998c;
        int iD = B.j.d((iHashCode + (v2 != null ? v2.hashCode() : 0)) * 31, 31, this.f3999d);
        String str = this.f4000e;
        int iHashCode2 = (iD + (str != null ? str.hashCode() : 0)) * 31;
        f fVar = this.f4001f;
        return this.f4002g.hashCode() + ((iHashCode2 + (fVar != null ? Integer.hashCode(fVar.a) : 0)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new C0419w(this.f3997b, this.f3998c, this.f3999d, this.f4000e, this.f4001f, this.f4002g);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        ((C0419w) nVar).O0(this.f3997b, this.f3998c, this.f3999d, this.f4000e, this.f4001f, this.f4002g);
    }
}
