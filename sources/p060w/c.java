package p060w;

import A0.f;
import A0.i;
import A0.p;
import A0.s;
import A0.t;
import J1.d;
import p005c.a;
import p033m.C0419w;
import p044q.j;
import p052t0.Y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends C0419w {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f7471O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public E1.c f7472P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Y f7473Q;

    public c(boolean z2, j jVar, boolean z3, f fVar, E1.c cVar) {
        super(jVar, null, z3, null, fVar, new a(2, cVar, z2));
        this.f7471O = z2;
        this.f7472P = cVar;
        this.f7473Q = new Y(this, 4);
    }

    @Override // p033m.C0419w
    public final void L0(i iVar) {
        B0.a aVar = this.f7471O ? B0.a.f258h : B0.a.f259i;
        d[] dVarArr = s.a;
        t tVar = p.f151B;
        d dVar = s.a[22];
        tVar.a(iVar, aVar);
    }
}
