package p054u;

import M1.C0183q;
import O0.k;
import p037n0.h;
import p039o.N;
import p046r0.AbstractC0510h;
import p046r0.V;
import p049s0.e;
import p049s0.g;

/* JADX INFO: renamed from: u.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0570p implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0568n f7029g = new C0568n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0571q f7030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f7031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f7033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N f7034f;

    public C0570p(InterfaceC0571q interfaceC0571q, h hVar, boolean z2, k kVar, N n2) {
        this.f7030b = interfaceC0571q;
        this.f7031c = hVar;
        this.f7032d = z2;
        this.f7033e = kVar;
        this.f7034f = n2;
    }

    @Override // p049s0.e
    public final g getKey() {
        return AbstractC0510h.a;
    }

    @Override // p049s0.e
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean j(C0567m c0567m, int i2) {
        boolean z2;
        boolean zF = V.f(i2, 5) ? true : V.f(i2, 6);
        N n2 = this.f7034f;
        if (!zF) {
            if (!(V.f(i2, 3) ? true : V.f(i2, 4))) {
                if (!(V.f(i2, 1) ? true : V.f(i2, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                }
            } else if (n2 == N.f5872h) {
                z2 = true;
            }
            z2 = false;
        } else if (n2 == N.f5873i) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        if (k(i2)) {
            if (c0567m.f7026b < this.f7030b.a() - 1) {
                return true;
            }
        } else if (c0567m.a > 0) {
            return true;
        }
        return false;
    }

    public final boolean k(int i2) {
        if (!V.f(i2, 1)) {
            if (V.f(i2, 2)) {
                return true;
            }
            boolean zF = V.f(i2, 5);
            boolean z2 = this.f7032d;
            if (!zF) {
                if (!V.f(i2, 6)) {
                    boolean zF2 = V.f(i2, 3);
                    k kVar = this.f7033e;
                    if (zF2) {
                        int iOrdinal = kVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new C0183q();
                            }
                            if (!z2) {
                                return true;
                            }
                        }
                    } else {
                        if (!V.f(i2, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int iOrdinal2 = kVar.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new C0183q();
                            }
                        } else if (!z2) {
                            return true;
                        }
                    }
                } else if (!z2) {
                    return true;
                }
            }
            return z2;
        }
        return false;
    }
}
