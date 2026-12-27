package p051t;

import A0.b;
import K1.j;
import p033m.a0;
import p039o.N;
import p046r0.I;
import p050s1.m;
import p054u.L;
import p062w1.d;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class z implements L {
    public final /* synthetic */ x a;

    public z(x xVar) {
        this.a = xVar;
    }

    @Override // p054u.L
    public final int a() {
        long jD;
        x xVar = this.a;
        if (xVar.g().f6568k == N.f5872h) {
            I i2 = xVar.g().f6571n;
            jD = j.d(i2.d(), i2.e()) & 4294967295L;
        } else {
            I i3 = xVar.g().f6571n;
            jD = j.d(i3.d(), i3.e()) >> 32;
        }
        return (int) jD;
    }

    @Override // p054u.L
    public final float b() {
        x xVar = this.a;
        return (xVar.f6617b.f6444b.g() * 500) + xVar.f6617b.f6445c.g();
    }

    @Override // p054u.L
    public final int c() {
        x xVar = this.a;
        return (-xVar.g().f6565h) + xVar.g().f6569l;
    }

    @Override // p054u.L
    public final b d() {
        return new b(-1, -1);
    }

    @Override // p054u.L
    public final float e() {
        x xVar = this.a;
        int iG = xVar.f6617b.f6444b.g();
        int iG2 = xVar.f6617b.f6445c.g();
        return xVar.a() ? (iG * 500) + iG2 + 100 : (iG * 500) + iG2;
    }

    @Override // p054u.L
    public final Object f(int i2, d dVar) {
        A.z zVar = x.f6616t;
        x xVar = this.a;
        xVar.getClass();
        Object objC = xVar.c(a0.f5448h, new w(xVar, i2, 0, null), dVar);
        a aVar = a.f7495h;
        m mVar = m.a;
        if (objC != aVar) {
            objC = mVar;
        }
        return objC == aVar ? objC : mVar;
    }
}
