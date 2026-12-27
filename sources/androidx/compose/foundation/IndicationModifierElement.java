package androidx.compose.foundation;

import V.n;
import p033m.U;
import p033m.V;
import p044q.j;
import p052t0.InterfaceC0540l;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f4005c;

    public IndicationModifierElement(j jVar, V v2) {
        this.f4004b = jVar;
        this.f4005c = v2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return F1.j.a(this.f4004b, indicationModifierElement.f4004b) && F1.j.a(this.f4005c, indicationModifierElement.f4005c);
    }

    public final int hashCode() {
        return this.f4005c.hashCode() + (this.f4004b.hashCode() * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        InterfaceC0540l interfaceC0540lB = this.f4005c.b(this.f4004b);
        U u2 = new U();
        u2.f5424w = interfaceC0540lB;
        u2.I0(interfaceC0540lB);
        return u2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        U u2 = (U) nVar;
        InterfaceC0540l interfaceC0540lB = this.f4005c.b(this.f4004b);
        u2.J0(u2.f5424w);
        u2.f5424w = interfaceC0540lB;
        u2.I0(interfaceC0540lB);
    }
}
