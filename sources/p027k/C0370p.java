package p027k;

import J.C0114d;
import J.C0135n0;
import J.Z;
import O0.j;
import V.c;
import p021i.E;
import p021i.y;
import p030l.f0;
import p030l.k0;

/* JADX INFO: renamed from: k.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0370p implements f0 {
    public final k0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f5075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f5076c = C0114d.M(new j(0), Z.f1892m);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f5077d;

    public C0370p(k0 k0Var, c cVar) {
        this.a = k0Var;
        this.f5075b = cVar;
        long[] jArr = E.a;
        this.f5077d = new y();
    }

    @Override // p030l.f0
    public final Object a() {
        return this.a.f().a();
    }

    @Override // p030l.f0
    public final Object c() {
        return this.a.f().c();
    }
}
