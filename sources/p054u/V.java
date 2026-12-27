package p054u;

import p021i.D;
import p021i.x;

/* JADX INFO: loaded from: classes.dex */
public final class V {
    public final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f6979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6981d;

    public V() {
        int i2 = D.a;
        this.a = new x(6);
        this.f6979b = new x(6);
    }

    public static final long a(V v2, long j2, long j3) {
        v2.getClass();
        if (j3 == 0) {
            return j2;
        }
        long j4 = 4;
        return (j2 / j4) + ((j3 / j4) * ((long) 3));
    }
}
