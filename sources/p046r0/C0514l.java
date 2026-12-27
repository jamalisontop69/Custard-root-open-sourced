package p046r0;

import O0.a;

/* JADX INFO: renamed from: r0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0514l implements G {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G f6305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6307k;

    public /* synthetic */ C0514l(G g2, int i2, int i3, int i4) {
        this.f6304h = i4;
        this.f6305i = g2;
        this.f6306j = i2;
        this.f6307k = i3;
    }

    @Override // p046r0.G
    public final Object N() {
        switch (this.f6304h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f6305i.N();
    }

    @Override // p046r0.G
    public final int R(int i2) {
        switch (this.f6304h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f6305i.R(i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        switch (this.f6304h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f6305i.V(i2);
    }

    @Override // p046r0.G
    public final P e(long j2) {
        switch (this.f6304h) {
            case 0:
                int i2 = this.f6307k;
                int i3 = this.f6306j;
                G g2 = this.f6305i;
                if (i2 == 1) {
                    return new C0515m(i3 == 2 ? g2.R(a.g(j2)) : g2.s(a.g(j2)), a.c(j2) ? a.g(j2) : 32767, 0);
                }
                return new C0515m(a.d(j2) ? a.h(j2) : 32767, i3 == 2 ? g2.f(a.h(j2)) : g2.V(a.h(j2)), 0);
            case 1:
                int i4 = this.f6307k;
                int i5 = this.f6306j;
                G g3 = this.f6305i;
                if (i4 == 1) {
                    return new C0515m(i5 == 2 ? g3.R(a.g(j2)) : g3.s(a.g(j2)), a.c(j2) ? a.g(j2) : 32767, 1);
                }
                return new C0515m(a.d(j2) ? a.h(j2) : 32767, i5 == 2 ? g3.f(a.h(j2)) : g3.V(a.h(j2)), 1);
            default:
                int i6 = this.f6307k;
                int i7 = this.f6306j;
                G g4 = this.f6305i;
                if (i6 == 1) {
                    return new C0515m(i7 == 2 ? g4.R(a.g(j2)) : g4.s(a.g(j2)), a.c(j2) ? a.g(j2) : 32767, 2);
                }
                return new C0515m(a.d(j2) ? a.h(j2) : 32767, i7 == 2 ? g4.f(a.h(j2)) : g4.V(a.h(j2)), 2);
        }
    }

    @Override // p046r0.G
    public final int f(int i2) {
        switch (this.f6304h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f6305i.f(i2);
    }

    @Override // p046r0.G
    public final int s(int i2) {
        switch (this.f6304h) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f6305i.s(i2);
    }
}
