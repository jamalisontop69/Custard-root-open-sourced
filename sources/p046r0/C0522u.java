package p046r0;

import E1.f;
import O0.a;
import V.n;
import p052t0.InterfaceC0550w;

/* JADX INFO: renamed from: r0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0522u extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f6315u;

    @Override // p052t0.InterfaceC0550w
    public final I d(J j2, G g2, long j3) {
        return (I) this.f6315u.g(j2, g2, new a(j3));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f6315u + ')';
    }
}
