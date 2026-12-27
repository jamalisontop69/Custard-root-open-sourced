package p054u;

import B.j;

/* JADX INFO: renamed from: u.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0562h {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6998c;

    public C0562h(int i2, int i3, r rVar) {
        this.a = i2;
        this.f6997b = i3;
        this.f6998c = rVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(j.f("startIndex should be >= 0, but was ", i2).toString());
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException(j.f("size should be >0, but was ", i3).toString());
        }
    }
}
