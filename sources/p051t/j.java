package p051t;

import O0.a;
import O0.k;
import java.util.List;
import p054u.B;
import p054u.D;

/* JADX INFO: loaded from: classes.dex */
public final class j implements D {
    public final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f6532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f6534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f6535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6536f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f6537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f6540j;

    public j(g gVar, B b2, int i2, x xVar, boolean z2, int i3, int i4, long j2) {
        this.f6534d = b2;
        this.f6535e = xVar;
        this.f6537g = z2;
        this.f6538h = i3;
        this.f6539i = i4;
        this.f6540j = j2;
        this.a = gVar;
        this.f6532b = b2;
        this.f6533c = i2;
    }

    public final o a(int i2, long j2, int i3, int i4, int i5) {
        int i6;
        g gVar = this.a;
        Object objB = gVar.b(i2);
        Object objZ = gVar.f6519b.z(i2);
        List listA = this.f6532b.a(j2, i2);
        if (a.f(j2)) {
            i6 = a.j(j2);
        } else {
            if (!a.e(j2)) {
                throw new IllegalArgumentException("does not have fixed height".toString());
            }
            i6 = a.i(j2);
        }
        int i7 = i6;
        k layoutDirection = this.f6534d.f6933i.getLayoutDirection();
        androidx.compose.foundation.lazy.layout.a aVar = this.f6535e.f6626k;
        return new o(i2, objB, this.f6536f, i7, i5, this.f6537g, layoutDirection, this.f6538h, this.f6539i, listA, this.f6540j, objZ, aVar, j2, i3, i4);
    }
}
