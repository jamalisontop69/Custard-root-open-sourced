package p030l;

import E1.a;
import J.C0114d;
import J.C0135n0;
import J.Z;

/* JADX INFO: renamed from: l.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0384l {
    public final o0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f5271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f5272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC0390s f5273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f5274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0135n0 f5276i;

    public C0384l(Object obj, o0 o0Var, AbstractC0390s abstractC0390s, long j2, Object obj2, long j3, a aVar) {
        this.a = o0Var;
        this.f5269b = obj2;
        this.f5270c = j3;
        this.f5271d = aVar;
        Z z2 = Z.f1892m;
        this.f5272e = C0114d.M(obj, z2);
        this.f5273f = AbstractC0377e.g(abstractC0390s);
        this.f5274g = j2;
        this.f5275h = Long.MIN_VALUE;
        this.f5276i = C0114d.M(Boolean.TRUE, z2);
    }

    public final void a() {
        this.f5276i.setValue(Boolean.FALSE);
        this.f5271d.b();
    }
}
