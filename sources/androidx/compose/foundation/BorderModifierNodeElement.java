package androidx.compose.foundation;

import F1.j;
import V.n;
import p006c0.AbstractC0313o;
import p006c0.N;
import p033m.C0415s;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0313o f3995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f3996d;

    public BorderModifierNodeElement(float f2, AbstractC0313o abstractC0313o, N n2) {
        this.f3994b = f2;
        this.f3995c = abstractC0313o;
        this.f3996d = n2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return O0.e.a(this.f3994b, borderModifierNodeElement.f3994b) && j.a(this.f3995c, borderModifierNodeElement.f3995c) && j.a(this.f3996d, borderModifierNodeElement.f3996d);
    }

    public final int hashCode() {
        return this.f3996d.hashCode() + ((this.f3995c.hashCode() + (Float.hashCode(this.f3994b) * 31)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new C0415s(this.f3994b, this.f3995c, this.f3996d);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        C0415s c0415s = (C0415s) nVar;
        float f2 = c0415s.f5556x;
        float f3 = this.f3994b;
        boolean zA = O0.e.a(f2, f3);
        Z.b bVar = c0415s.f5554A;
        if (!zA) {
            c0415s.f5556x = f3;
            bVar.I0();
        }
        AbstractC0313o abstractC0313o = c0415s.f5557y;
        AbstractC0313o abstractC0313o2 = this.f3995c;
        if (!j.a(abstractC0313o, abstractC0313o2)) {
            c0415s.f5557y = abstractC0313o2;
            bVar.I0();
        }
        N n2 = c0415s.f5558z;
        N n3 = this.f3996d;
        if (j.a(n2, n3)) {
            return;
        }
        c0415s.f5558z = n3;
        bVar.I0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) O0.e.b(this.f3994b)) + ", brush=" + this.f3995c + ", shape=" + this.f3996d + ')';
    }
}
