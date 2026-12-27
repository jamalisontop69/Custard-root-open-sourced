package p052t0;

import A.z;
import F1.j;
import L.d;
import p046r0.C0516n;
import p046r0.H;
import p046r0.P;

/* JADX INFO: renamed from: t0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0546s extends N {
    @Override // p052t0.N
    public final void F0() {
        I i2 = this.f6749s.f6803s.E.f6740s;
        j.b(i2);
        i2.w0();
    }

    @Override // p046r0.G
    public final int R(int i2) {
        z zVarS = this.f6749s.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.g((Z) d2.D.f1998d, d2.m(), i2);
    }

    @Override // p046r0.G
    public final int V(int i2) {
        z zVarS = this.f6749s.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.f((Z) d2.D.f1998d, d2.m(), i2);
    }

    @Override // p046r0.G
    public final P e(long j2) {
        g0(j2);
        Z z2 = this.f6749s;
        d dVarW = z2.f6803s.w();
        int i2 = dVarW.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVarW.f2161h;
            int i3 = 0;
            do {
                I i4 = ((D) objArr[i3]).E.f6740s;
                j.b(i4);
                i4.p = 3;
                i3++;
            } while (i3 < i2);
        }
        D d2 = z2.f6803s;
        N.E0(this, d2.f6665w.d(this, d2.m(), j2));
        return this;
    }

    @Override // p046r0.G
    public final int f(int i2) {
        z zVarS = this.f6749s.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.a((Z) d2.D.f1998d, d2.m(), i2);
    }

    @Override // p052t0.M
    public final int i0(C0516n c0516n) {
        I i2 = this.f6749s.f6803s.E.f6740s;
        j.b(i2);
        K k2 = i2.E;
        int i3 = k2.f6725c;
        E e2 = i2.f6696x;
        if (i3 == 2) {
            e2.f6673f = true;
            if (e2.f6669b) {
                k2.f6730h = true;
                k2.f6731i = true;
            }
        } else {
            e2.f6674g = true;
        }
        N n2 = i2.F().f6875T;
        if (n2 != null) {
            n2.f6746o = true;
        }
        i2.t();
        N n3 = i2.F().f6875T;
        if (n3 != null) {
            n3.f6746o = false;
        }
        Integer num = (Integer) e2.f6676i.get(c0516n);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f6754x.put(c0516n, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // p046r0.G
    public final int s(int i2) {
        z zVarS = this.f6749s.f6803s.s();
        H hS = zVarS.s();
        D d2 = (D) zVarS.f88i;
        return hS.c((Z) d2.D.f1998d, d2.m(), i2);
    }
}
