package p023i1;

import H0.a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f4982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4984d;

    public c() {
        if (a.f1426j == null) {
            a.f1426j = new a(20, false);
        }
    }

    public final int a(int i2) {
        if (i2 < this.f4984d) {
            return this.f4982b.getShort(this.f4983c + i2);
        }
        return 0;
    }
}
