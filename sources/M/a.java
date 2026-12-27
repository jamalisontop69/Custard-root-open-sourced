package M;

import K1.j;
import java.util.List;
import p053t1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f2192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2194j;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b bVar, int i2, int i3) {
        this.f2192h = bVar;
        this.f2193i = i2;
        j.o(i2, i3, ((p053t1.b) bVar).a());
        this.f2194j = i3 - i2;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f2194j;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        j.l(i2, this.f2194j);
        return this.f2192h.get(this.f2193i + i2);
    }

    @Override // p053t1.e, java.util.List
    public final List subList(int i2, int i3) {
        j.o(i2, i3, this.f2194j);
        int i4 = this.f2193i;
        return new a(this.f2192h, i2 + i4, i4 + i3);
    }
}
