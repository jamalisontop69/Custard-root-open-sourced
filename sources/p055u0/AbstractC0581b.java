package p055u0;

import F1.j;

/* JADX INFO: renamed from: u0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0581b {
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f7223b = new int[2];

    public abstract int[] a(int i2);

    public final int[] b(int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            return null;
        }
        int[] iArr = this.f7223b;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public final String c() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        j.h("text");
        throw null;
    }

    public abstract int[] d(int i2);
}
