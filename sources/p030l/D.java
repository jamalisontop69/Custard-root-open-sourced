package p030l;

import p001a1.b;

/* JADX INFO: loaded from: classes.dex */
public interface D extends InterfaceC0385m {
    @Override // p030l.InterfaceC0385m
    default q0 a(o0 o0Var) {
        return new b(this);
    }

    float b(long j2, float f2, float f3, float f4);

    float c(long j2, float f2, float f3, float f4);

    default float d(float f2, float f3, float f4) {
        return c(e(f2, f3, f4), f2, f3, f4);
    }

    long e(float f2, float f3, float f4);
}
