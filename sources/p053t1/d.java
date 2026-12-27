package p053t1;

import F1.j;
import S1.b;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f6901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6903j;

    public d(e eVar, int i2, int i3) {
        j.e(eVar, "list");
        this.f6901h = eVar;
        this.f6902i = i2;
        b.B(i2, i3, eVar.a());
        this.f6903j = i3 - i2;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f6903j;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.f6903j;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", i3));
        }
        return this.f6901h.get(this.f6902i + i2);
    }
}
