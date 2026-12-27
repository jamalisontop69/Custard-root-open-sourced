package p039o;

import O0.o;
import S0.h;
import p034m0.a;
import p062w1.d;

/* JADX INFO: renamed from: o.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0434c0 implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0469u0 f5954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5955i;

    public C0434c0(C0469u0 c0469u0, boolean z2) {
        this.f5954h = c0469u0;
        this.f5955i = z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p034m0.a
    public final Object g0(long j2, long j3, d dVar) {
        C0432b0 c0432b0;
        long jD;
        if (dVar instanceof C0432b0) {
            c0432b0 = (C0432b0) dVar;
            int i2 = c0432b0.f5951n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0432b0.f5951n = i2 - Integer.MIN_VALUE;
            } else {
                c0432b0 = new C0432b0(this, dVar);
            }
        } else {
            c0432b0 = new C0432b0(this, dVar);
        }
        Object objB = c0432b0.f5949l;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = c0432b0.f5951n;
        if (i3 == 0) {
            h.R(objB);
            if (this.f5955i) {
                c0432b0.f5948k = j3;
                c0432b0.f5951n = 1;
                objB = this.f5954h.b(j3, c0432b0);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                jD = 0;
            }
            return new o(jD);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j3 = c0432b0.f5948k;
        h.R(objB);
        jD = o.d(j3, ((o) objB).a);
        return new o(jD);
    }

    @Override // p034m0.a
    public final long m0(long j2, long j3, int i2) {
        if (!this.f5955i) {
            return 0L;
        }
        C0469u0 c0469u0 = this.f5954h;
        if (c0469u0.a.b()) {
            return 0L;
        }
        return c0469u0.g(c0469u0.c(c0469u0.a.d(c0469u0.c(c0469u0.f(j3)))));
    }
}
