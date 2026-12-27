package G;

import p006c0.InterfaceC0317t;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0539k;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC0541m implements InterfaceC0539k, p052t0.b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public F.y f856A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p044q.j f857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f858x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f859y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final InterfaceC0317t f860z;

    public D(p044q.j jVar, boolean z2, float f2, B b2) {
        this.f857w = jVar;
        this.f858x = z2;
        this.f859y = f2;
        this.f860z = b2;
    }

    @Override // V.n
    public final void A0() {
        AbstractC0534f.q(this, new C(this, 1));
    }

    @Override // p052t0.b0
    public final void c0() {
        AbstractC0534f.q(this, new C(this, 1));
    }
}
