package androidx.compose.ui.input.pointer;

import F1.j;
import F1.u;
import V.n;
import p037n0.C0423a;
import p037n0.l;
import p037n0.m;
import p037n0.o;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p066y.O;

/* JADX INFO: loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f4197b = O.f7535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4198c;

    public PointerHoverIconModifierElement(boolean z2) {
        this.f4198c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return j.a(this.f4197b, pointerHoverIconModifierElement.f4197b) && this.f4198c == pointerHoverIconModifierElement.f4198c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4198c) + (((C0423a) this.f4197b).f5685b * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        boolean z2 = this.f4198c;
        C0423a c0423a = O.f7535b;
        m mVar = new m();
        mVar.f5712u = c0423a;
        mVar.f5713v = z2;
        return mVar;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        m mVar = (m) nVar;
        o oVar = mVar.f5712u;
        o oVar2 = this.f4197b;
        if (!j.a(oVar, oVar2)) {
            mVar.f5712u = oVar2;
            if (mVar.f5714w) {
                mVar.J0();
            }
        }
        boolean z2 = mVar.f5713v;
        boolean z3 = this.f4198c;
        if (z2 != z3) {
            mVar.f5713v = z3;
            if (z3) {
                if (mVar.f5714w) {
                    mVar.I0();
                    return;
                }
                return;
            }
            boolean z4 = mVar.f5714w;
            if (z4 && z4) {
                if (!z3) {
                    u uVar = new u();
                    AbstractC0534f.x(mVar, new l(uVar, 1));
                    m mVar2 = (m) uVar.f805h;
                    if (mVar2 != null) {
                        mVar = mVar2;
                    }
                }
                mVar.I0();
            }
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f4197b + ", overrideDescendants=" + this.f4198c + ')';
    }
}
