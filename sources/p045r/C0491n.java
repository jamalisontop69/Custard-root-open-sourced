package p045r;

import O0.a;
import java.util.List;
import p046r0.H;
import p046r0.I;
import p046r0.J;
import p053t1.u;

/* JADX INFO: renamed from: r.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0491n implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0491n f6219b = new C0491n(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0491n f6220c = new C0491n(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C0491n(int i2) {
        this.a = i2;
    }

    @Override // p046r0.H
    public final I d(J j2, List list, long j3) {
        switch (this.a) {
            case 0:
                return j2.x(a.j(j3), a.i(j3), u.f6912h, C0490m.f6215j);
            default:
                return j2.x(a.f(j3) ? a.h(j3) : 0, a.e(j3) ? a.g(j3) : 0, u.f6912h, C0490m.f6217l);
        }
    }
}
