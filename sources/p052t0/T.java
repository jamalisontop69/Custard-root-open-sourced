package p052t0;

import F1.j;
import J.C0149v;
import L.d;
import V.a;
import V.m;
import V.n;

/* JADX INFO: loaded from: classes.dex */
public final class T {
    public n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f6766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f6767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0149v f6769f;

    public T(C0149v c0149v, n nVar, int i2, d dVar, d dVar2, boolean z2) {
        this.f6769f = c0149v;
        this.a = nVar;
        this.f6765b = i2;
        this.f6766c = dVar;
        this.f6767d = dVar2;
        this.f6768e = z2;
    }

    public final boolean a(int i2, int i3) {
        d dVar = this.f6766c;
        int i4 = this.f6765b;
        m mVar = (m) dVar.f2161h[i2 + i4];
        m mVar2 = (m) this.f6767d.f2161h[i4 + i3];
        U u2 = V.a;
        return j.a(mVar, mVar2) || a.a(mVar, mVar2);
    }
}
