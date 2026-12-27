package p066y;

import C0.C0043g;
import C0.K;
import C0.q;
import H0.e;
import K1.j;
import O0.b;
import O0.k;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public final C0043g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f7614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f7619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f7620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f7621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f7622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f7623k;

    public a0(C0043g c0043g, K k2, int i2, int i3, boolean z2, int i4, b bVar, e eVar, List list) {
        this.a = c0043g;
        this.f7614b = k2;
        this.f7615c = i2;
        this.f7616d = i3;
        this.f7617e = z2;
        this.f7618f = i4;
        this.f7619g = bVar;
        this.f7620h = eVar;
        this.f7621i = list;
        if (i2 <= 0) {
            throw new IllegalArgumentException("no maxLines".toString());
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("no minLines".toString());
        }
        if (i3 > i2) {
            throw new IllegalArgumentException("minLines greater than maxLines".toString());
        }
    }

    public final void a(k kVar) {
        q qVar = this.f7622j;
        if (qVar == null || kVar != this.f7623k || qVar.b()) {
            this.f7623k = kVar;
            qVar = new q(this.a, j.Q(this.f7614b, kVar), this.f7621i, this.f7619g, this.f7620h);
        }
        this.f7622j = qVar;
    }
}
