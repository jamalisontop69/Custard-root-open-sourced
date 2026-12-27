package p046r0;

import E1.c;
import java.util.Map;
import p052t0.C0547t;
import p052t0.N;

/* JADX INFO: renamed from: r0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0525x implements I {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f6324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f6325d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0526y f6326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f6327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f6328g;

    public C0525x(int i2, int i3, Map map, C0526y c0526y, D d2, c cVar) {
        this.a = i2;
        this.f6323b = i3;
        this.f6324c = map;
        this.f6326e = c0526y;
        this.f6327f = d2;
        this.f6328g = cVar;
    }

    @Override // p046r0.I
    public final Map a() {
        return this.f6324c;
    }

    @Override // p046r0.I
    public final c b() {
        return this.f6325d;
    }

    @Override // p046r0.I
    public final void c() {
        N n2;
        boolean zY = this.f6326e.Y();
        c cVar = this.f6328g;
        D d2 = this.f6327f;
        if (!zY || (n2 = ((C0547t) d2.f6251h.D.f1997c).f6875T) == null) {
            cVar.k(((C0547t) d2.f6251h.D.f1997c).p);
        } else {
            cVar.k(n2.p);
        }
    }

    @Override // p046r0.I
    public final int d() {
        return this.a;
    }

    @Override // p046r0.I
    public final int e() {
        return this.f6323b;
    }
}
