package F;

import C.T;
import M1.InterfaceC0190y;
import java.util.ArrayList;
import p006c0.C0316s;
import p030l.AbstractC0377e;
import p030l.C0376d;
import p030l.n0;

/* JADX INFO: loaded from: classes.dex */
public final class F {
    public boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f680c = AbstractC0377e.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f681d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f682e;

    public F(E1.a aVar, boolean z2) {
        this.a = z2;
        this.f679b = aVar;
    }

    public void a(p010e0.d dVar, float f2, long j2) {
        float fFloatValue = ((Number) ((C0376d) this.f680c).d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = C0316s.b(fFloatValue, j2);
            if (!this.a) {
                dVar.S(jB, f2, (120 & 4) != 0 ? dVar.P() : 0L, 1.0f, p010e0.g.a, null, 3);
                return;
            }
            float fD = p003b0.f.d(dVar.c());
            float fB = p003b0.f.b(dVar.c());
            I0.n nVarB = dVar.B();
            long jH = nVarB.h();
            nVarB.d().k();
            try {
                ((I0.n) ((A.F) nVarB.a).f23i).d().p(0.0f, 0.0f, fD, fB, 1);
                dVar.S(jB, f2, (120 & 4) != 0 ? dVar.P() : 0L, 1.0f, p010e0.g.a, null, 3);
            } finally {
                nVarB.d().c();
                nVarB.p(jH);
            }
        }
    }

    public void b(p044q.i iVar, InterfaceC0190y interfaceC0190y) {
        float f2;
        boolean z2 = iVar instanceof p044q.g;
        ArrayList arrayList = (ArrayList) this.f681d;
        if (z2) {
            arrayList.add(iVar);
        } else if (iVar instanceof p044q.h) {
            arrayList.remove(((p044q.h) iVar).a);
        } else if (iVar instanceof p044q.d) {
            arrayList.add(iVar);
        } else if (iVar instanceof p044q.e) {
            arrayList.remove(((p044q.e) iVar).a);
        } else if (iVar instanceof p044q.b) {
            arrayList.add(iVar);
        } else if (iVar instanceof p044q.c) {
            arrayList.remove(((p044q.c) iVar).a);
        } else if (!(iVar instanceof p044q.a)) {
            return;
        } else {
            arrayList.remove(((p044q.a) iVar).a);
        }
        p044q.i iVar2 = (p044q.i) p053t1.l.q0(arrayList);
        if (F1.j.a((p044q.i) this.f682e, iVar2)) {
            return;
        }
        if (iVar2 != null) {
            C0060h c0060h = (C0060h) ((E1.a) this.f679b).b();
            if (z2) {
                f2 = c0060h.f709c;
            } else if (iVar instanceof p044q.d) {
                f2 = c0060h.f708b;
            } else {
                f2 = iVar instanceof p044q.b ? c0060h.a : 0.0f;
            }
            n0 n0Var = w.a;
            boolean z3 = iVar2 instanceof p044q.g;
            n0 n0Var2 = w.a;
            if (!z3 && ((iVar2 instanceof p044q.d) || (iVar2 instanceof p044q.b))) {
                n0Var2 = new n0(45, p030l.B.f5101b, 2);
            }
            M1.A.p(interfaceC0190y, null, null, new D(this, f2, n0Var2, null), 3);
        } else {
            p044q.i iVar3 = (p044q.i) this.f682e;
            n0 n0Var3 = w.a;
            boolean z4 = iVar3 instanceof p044q.g;
            n0 n0Var4 = w.a;
            if (!z4 && !(iVar3 instanceof p044q.d) && (iVar3 instanceof p044q.b)) {
                n0Var4 = new n0(150, p030l.B.f5101b, 2);
            }
            M1.A.p(interfaceC0190y, null, null, new E(this, n0Var4, null), 3);
        }
        this.f682e = iVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int c(A.z zVar, p037n0.x xVar, boolean z2) {
        int i2;
        byte b2;
        I0.n nVar;
        int i3;
        p052t0.r rVar = (p052t0.r) this.f682e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            T tY = ((A.F) this.f681d).y(zVar, xVar);
            p021i.m mVar = (p021i.m) tY.f311c;
            int iC = mVar.c();
            while (true) {
                if (i2 >= iC) {
                    b2 = true;
                    break;
                }
                p037n0.s sVar = (p037n0.s) mVar.d(i2);
                i2 = (sVar.f5718d || sVar.f5722h) ? 0 : i2 + 1;
                b2 = false;
                break;
            }
            int iC2 = mVar.c();
            int i4 = 0;
            while (true) {
                nVar = (I0.n) this.f680c;
                if (i4 >= iC2) {
                    break;
                }
                p037n0.s sVar2 = (p037n0.s) mVar.d(i4);
                if (b2 != false || p037n0.q.a(sVar2)) {
                    ((p052t0.D) this.f679b).x(sVar2.f5717c, (p052t0.r) this.f682e, p037n0.q.e(sVar2.f5723i, 1), true);
                    if (!rVar.isEmpty()) {
                        nVar.a(sVar2.a, rVar, p037n0.q.a(sVar2));
                        rVar.clear();
                    }
                }
                i4++;
            }
            ((p037n0.h) nVar.f1704b).d();
            boolean zB = nVar.b(tY, z2);
            if (!tY.f310b) {
                int iC3 = mVar.c();
                for (int i5 = 0; i5 < iC3; i5++) {
                    p037n0.s sVar3 = (p037n0.s) mVar.d(i5);
                    if ((!p003b0.c.b(p037n0.q.h(sVar3, true), 0L)) && sVar3.b()) {
                        i3 = 2;
                        int i6 = (zB ? 1 : 0) | i3;
                        this.a = false;
                        return i6;
                    }
                }
            }
            i3 = 0;
            int i7 = (zB ? 1 : 0) | i3;
            this.a = false;
            return i7;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public void d() {
        if (this.a) {
            return;
        }
        p021i.m mVar = (p021i.m) ((A.F) this.f681d).f23i;
        int i2 = mVar.f4918k;
        Object[] objArr = mVar.f4917j;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            objArr[i4] = null;
        }
        mVar.f4918k = 0;
        mVar.f4915h = false;
        I0.n nVar = (I0.n) this.f680c;
        L.d dVar = ((p037n0.h) nVar.f1704b).a;
        int i5 = dVar.f2163j;
        if (i5 > 0) {
            Object[] objArr2 = dVar.f2161h;
            do {
                ((p037n0.g) objArr2[i3]).f();
                i3++;
            } while (i3 < i5);
        }
        ((p037n0.h) nVar.f1704b).a.g();
    }
}
