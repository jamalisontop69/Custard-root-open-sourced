package androidx.compose.foundation.text.input.internal;

import A.B;
import A.C0007h;
import C.Y;
import F1.j;
import V.n;
import p052t0.Q;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0007h f4117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f4118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f4119d;

    public LegacyAdaptingPlatformTextInputModifier(C0007h c0007h, T t2, Y y2) {
        this.f4117b = c0007h;
        this.f4118c = t2;
        this.f4119d = y2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return j.a(this.f4117b, legacyAdaptingPlatformTextInputModifier.f4117b) && j.a(this.f4118c, legacyAdaptingPlatformTextInputModifier.f4118c) && j.a(this.f4119d, legacyAdaptingPlatformTextInputModifier.f4119d);
    }

    public final int hashCode() {
        return this.f4119d.hashCode() + ((this.f4118c.hashCode() + (this.f4117b.hashCode() * 31)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new B(this.f4117b, this.f4118c, this.f4119d);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        B b2 = (B) nVar;
        if (b2.f3055t) {
            b2.f3u.b();
            b2.f3u.k(b2);
        }
        C0007h c0007h = this.f4117b;
        b2.f3u = c0007h;
        if (b2.f3055t) {
            if (c0007h.a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
            }
            c0007h.a = b2;
        }
        b2.f4v = this.f4118c;
        b2.f5w = this.f4119d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f4117b + ", legacyTextFieldState=" + this.f4118c + ", textFieldSelectionManager=" + this.f4119d + ')';
    }
}
