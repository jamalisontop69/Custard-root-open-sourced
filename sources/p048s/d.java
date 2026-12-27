package p048s;

import A.z;
import A0.b;
import K1.j;
import p033m.a0;
import p039o.N;
import p046r0.I;
import p050s1.m;
import p054u.L;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements L {
    public final /* synthetic */ x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6361b = true;

    public d(x xVar) {
        this.a = xVar;
    }

    @Override // p054u.L
    public final int a() {
        long jD;
        x xVar = this.a;
        if (xVar.g().f6425n == N.f5872h) {
            I i2 = xVar.g().f6427q;
            jD = j.d(i2.d(), i2.e()) & 4294967295L;
        } else {
            I i3 = xVar.g().f6427q;
            jD = j.d(i3.d(), i3.e()) >> 32;
        }
        return (int) jD;
    }

    @Override // p054u.L
    public final float b() {
        x xVar = this.a;
        return (xVar.f6467d.f6444b.g() * 500) + xVar.f6467d.f6445c.g();
    }

    @Override // p054u.L
    public final int c() {
        x xVar = this.a;
        return (-xVar.g().f6422k) + xVar.g().f6426o;
    }

    @Override // p054u.L
    public final b d() {
        return this.f6361b ? new b(-1, 1) : new b(1, -1);
    }

    @Override // p054u.L
    public final float e() {
        x xVar = this.a;
        int iG = xVar.f6467d.f6444b.g();
        int iG2 = xVar.f6467d.f6445c.g();
        return xVar.a() ? (iG * 500) + iG2 + 100 : (iG * 500) + iG2;
    }

    @Override // p054u.L
    public final Object f(int i2, p062w1.d dVar) {
        z zVar = x.f6464x;
        x xVar = this.a;
        xVar.getClass();
        Object objC = xVar.c(a0.f5448h, new u(xVar, i2, 0, null), dVar);
        a aVar = a.f7495h;
        m mVar = m.a;
        if (objC != aVar) {
            objC = mVar;
        }
        return objC == aVar ? objC : mVar;
    }
}
