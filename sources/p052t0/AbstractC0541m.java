package p052t0;

import F1.j;
import J.C0149v;
import S1.b;
import V.n;
import p021i.v;

/* JADX INFO: renamed from: t0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0541m extends n {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f6853u = a0.f(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public n f6854v;

    @Override // V.n
    public final void D0() {
        super.D0();
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.D0();
        }
    }

    @Override // V.n
    public final void E0() {
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.E0();
        }
        super.E0();
    }

    @Override // V.n
    public final void F0() {
        super.F0();
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.F0();
        }
    }

    @Override // V.n
    public final void G0(n nVar) {
        this.f3044h = nVar;
        for (n nVar2 = this.f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
            nVar2.G0(nVar);
        }
    }

    @Override // V.n
    public final void H0(Z z2) {
        this.f3051o = z2;
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.H0(z2);
        }
    }

    public final void I0(InterfaceC0540l interfaceC0540l) {
        n nVar = ((n) interfaceC0540l).f3044h;
        if (nVar != interfaceC0540l) {
            n nVar2 = interfaceC0540l instanceof n ? (n) interfaceC0540l : null;
            n nVar3 = nVar2 != null ? nVar2.f3048l : null;
            if (nVar != this.f3044h || !j.a(nVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node".toString());
            }
            return;
        }
        if (!(!nVar.f3055t)) {
            b.Y("Cannot delegate to an already attached node");
            throw null;
        }
        nVar.G0(this.f3044h);
        int i2 = this.f3046j;
        int iG = a0.g(nVar);
        nVar.f3046j = iG;
        int i3 = this.f3046j;
        int i4 = iG & 2;
        if (i4 != 0 && (i3 & 2) != 0 && !(this instanceof InterfaceC0550w)) {
            b.Y("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + nVar);
            throw null;
        }
        nVar.f3049m = this.f6854v;
        this.f6854v = nVar;
        nVar.f3048l = this;
        K0(iG | i3, false);
        if (this.f3055t) {
            if (i4 == 0 || (i2 & 2) != 0) {
                H0(this.f3051o);
            } else {
                C0149v c0149v = AbstractC0534f.t(this).D;
                this.f3044h.H0(null);
                c0149v.k();
            }
            nVar.y0();
            nVar.E0();
            a0.a(nVar);
        }
    }

    public final void J0(InterfaceC0540l interfaceC0540l) {
        n nVar = null;
        for (n nVar2 = this.f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
            if (nVar2 == interfaceC0540l) {
                boolean z2 = nVar2.f3055t;
                if (z2) {
                    v vVar = a0.a;
                    if (!z2) {
                        b.Y("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    a0.b(nVar2, -1, 2);
                    nVar2.F0();
                    nVar2.z0();
                }
                nVar2.G0(nVar2);
                nVar2.f3047k = 0;
                if (nVar == null) {
                    this.f6854v = nVar2.f3049m;
                } else {
                    nVar.f3049m = nVar2.f3049m;
                }
                nVar2.f3049m = null;
                nVar2.f3048l = null;
                int i2 = this.f3046j;
                int iG = a0.g(this);
                K0(iG, true);
                if (this.f3055t && (i2 & 2) != 0 && (iG & 2) == 0) {
                    C0149v c0149v = AbstractC0534f.t(this).D;
                    this.f3044h.H0(null);
                    c0149v.k();
                    return;
                }
                return;
            }
            nVar = nVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC0540l).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [V.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void K0(int i2, boolean z2) {
        n nVar;
        int i3 = this.f3046j;
        this.f3046j = i2;
        if (i3 != i2) {
            n nVar2 = this.f3044h;
            if (nVar2 == this) {
                this.f3047k = i2;
            }
            boolean z3 = this.f3055t;
            ?? r2 = this;
            if (z3) {
                while (r2 != 0) {
                    i2 |= r2.f3046j;
                    r2.f3046j = i2;
                    if (r2 == nVar2) {
                        break;
                    } else {
                        r2 = r2.f3048l;
                    }
                }
                if (z2 && r2 == nVar2) {
                    i2 = a0.g(nVar2);
                    nVar2.f3046j = i2;
                }
                int i4 = i2 | ((r2 == 0 || (nVar = r2.f3049m) == null) ? 0 : nVar.f3047k);
                for (?? r3 = r2; r3 != 0; r3 = r3.f3048l) {
                    i4 |= r3.f3046j;
                    r3.f3047k = i4;
                }
            }
        }
    }

    @Override // V.n
    public final void y0() {
        super.y0();
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.H0(this.f3051o);
            if (!nVar.f3055t) {
                nVar.y0();
            }
        }
    }

    @Override // V.n
    public final void z0() {
        for (n nVar = this.f6854v; nVar != null; nVar = nVar.f3049m) {
            nVar.z0();
        }
        super.z0();
    }
}
