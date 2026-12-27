package p046r0;

import E1.c;
import java.util.Map;
import p052t0.M;

/* JADX INFO: renamed from: r0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0506d implements I {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f6295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f6296e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f6297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ J f6298g;

    public /* synthetic */ C0506d(int i2, int i3, Map map, c cVar, J j2, int i4) {
        this.a = i4;
        this.f6297f = cVar;
        this.f6298g = j2;
        this.f6293b = i2;
        this.f6294c = i3;
        this.f6295d = map;
    }

    @Override // p046r0.I
    public final Map a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6295d;
    }

    @Override // p046r0.I
    public final c b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6296e;
    }

    @Override // p046r0.I
    public final void c() {
        switch (this.a) {
            case 0:
                this.f6297f.k(((C0507e) this.f6298g).f6299h.p);
                break;
            default:
                this.f6297f.k(((M) this.f6298g).p);
                break;
        }
    }

    @Override // p046r0.I
    public final int d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6293b;
    }

    @Override // p046r0.I
    public final int e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6294c;
    }
}
