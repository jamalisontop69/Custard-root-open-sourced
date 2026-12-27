package p039o;

import O0.b;
import S0.h;
import U1.d;
import p050s1.m;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f5889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f5892k = new d(false);

    public Q(b bVar) {
        this.f5889h = bVar;
    }

    @Override // O0.b
    public final float E() {
        return this.f5889h.E();
    }

    @Override // O0.b
    public final long H(float f2) {
        return this.f5889h.H(f2);
    }

    @Override // O0.b
    public final float W(int i2) {
        return this.f5889h.W(i2);
    }

    @Override // O0.b
    public final float Z(long j2) {
        return this.f5889h.Z(j2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p062w1.d dVar) {
        O o2;
        if (dVar instanceof O) {
            o2 = (O) dVar;
            int i2 = o2.f5882n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o2.f5882n = i2 - Integer.MIN_VALUE;
            } else {
                o2 = new O(this, dVar);
            }
        } else {
            o2 = new O(this, dVar);
        }
        Object obj = o2.f5880l;
        a aVar = a.f7495h;
        int i3 = o2.f5882n;
        if (i3 == 0) {
            h.R(obj);
            o2.f5879k = this;
            o2.f5882n = 1;
            if (this.f5892k.c(null, o2) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = o2.f5879k;
            h.R(obj);
        }
        this.f5890i = false;
        this.f5891j = false;
        return m.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(p062w1.d dVar) {
        P p;
        if (dVar instanceof P) {
            p = (P) dVar;
            int i2 = p.f5887n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p.f5887n = i2 - Integer.MIN_VALUE;
            } else {
                p = new P(this, dVar);
            }
        } else {
            p = new P(this, dVar);
        }
        Object obj = p.f5885l;
        a aVar = a.f7495h;
        int i3 = p.f5887n;
        if (i3 == 0) {
            h.R(obj);
            if (!this.f5890i && !this.f5891j) {
                p.f5884k = this;
                p.f5887n = 1;
                if (this.f5892k.c(null, p) == aVar) {
                    return aVar;
                }
            }
            return Boolean.valueOf(this.f5890i);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = p.f5884k;
        h.R(obj);
        this.f5892k.d(null);
        return Boolean.valueOf(this.f5890i);
    }

    @Override // O0.b
    public final float b0(float f2) {
        return this.f5889h.b0(f2);
    }

    @Override // O0.b
    public final long f0(long j2) {
        return this.f5889h.f0(j2);
    }

    @Override // O0.b
    public final float g() {
        return this.f5889h.g();
    }

    @Override // O0.b
    public final float j(long j2) {
        return this.f5889h.j(j2);
    }

    @Override // O0.b
    public final long l0(float f2) {
        return this.f5889h.l0(f2);
    }

    @Override // O0.b
    public final long o0(long j2) {
        return this.f5889h.o0(j2);
    }

    @Override // O0.b
    public final int q(float f2) {
        return this.f5889h.q(f2);
    }

    @Override // O0.b
    public final float t0(float f2) {
        return this.f5889h.t0(f2);
    }
}
