package p055u0;

import K1.j;

/* JADX INFO: loaded from: classes.dex */
public interface M0 {
    long a();

    float b();

    default float c() {
        return 2.0f;
    }

    default long d() {
        float f2 = 48;
        return j.b(f2, f2);
    }

    default float e() {
        return 16.0f;
    }

    default float f() {
        return Float.MAX_VALUE;
    }

    long g();
}
