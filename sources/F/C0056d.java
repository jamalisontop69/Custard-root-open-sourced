package F;

import M1.C0179m;
import p006c0.C0316s;
import p030l.C0376d;
import p052t0.AbstractC0534f;

/* JADX INFO: renamed from: F.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056d extends y {
    public final p021i.y E;

    public C0056d(p044q.j jVar, boolean z2, float f2, G.B b2, G.C c2) {
        super(jVar, z2, f2, b2, c2);
        this.E = new p021i.y();
    }

    @Override // V.n
    public final void B0() {
        this.E.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[LOOP:0: B:5:0x0012->B:27:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[EDGE_INSN: B:35:0x0077->B:28:0x0077 BREAK  A[LOOP:0: B:5:0x0012->B:27:0x0074], SYNTHETIC] */
    @Override // F.y
    public final void I0(p044q.l lVar, long j2, float f2) {
        int i2;
        Object objG0;
        p021i.y yVar = this.E;
        Object[] objArr = yVar.f4961b;
        Object[] objArr2 = yVar.f4962c;
        long[] jArr = yVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j3) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = objArr[i7];
                            p pVar = (p) objArr2[i7];
                            pVar.f736k.setValue(Boolean.TRUE);
                            p050s1.m mVar = p050s1.m.a;
                            do {
                                C0179m c0179m = pVar.f734i;
                                objG0 = c0179m.g0(c0179m.R(), mVar);
                                if (objG0 == M1.A.f2200d || objG0 == M1.A.f2201e) {
                                    break;
                                }
                            } while (objG0 == M1.A.f2202f);
                            i2 = 8;
                        } else {
                            i2 = i4;
                        }
                        j3 >>= i2;
                        i6++;
                        i4 = i2;
                    }
                    if (i5 != i4) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        boolean z2 = this.f760v;
        p pVar2 = new p(z2 ? new p003b0.c(lVar.a) : null, f2, z2);
        yVar.i(lVar, pVar2);
        M1.A.p(w0(), null, null, new C0055c(pVar2, this, lVar, null), 3);
        AbstractC0534f.m(this);
    }

    @Override // F.y
    public final void J0(p010e0.d dVar) {
        float f2;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i2;
        C0056d c0056d = this;
        float f3 = ((C0060h) c0056d.f763y.b()).f710d;
        if (f3 == 0.0f) {
            return;
        }
        p021i.y yVar = c0056d.E;
        Object[] objArr5 = yVar.f4961b;
        Object[] objArr6 = yVar.f4962c;
        long[] jArr3 = yVar.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j2 = jArr3[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((255 & j2) < 128) {
                        int i7 = (i3 << 3) + i6;
                        Object obj = objArr5[i7];
                        p pVar = (p) objArr6[i7];
                        long jB = C0316s.b(f3, c0056d.f762x.a());
                        if (pVar.f729d == null) {
                            long jC = dVar.c();
                            float f4 = q.a;
                            pVar.f729d = Float.valueOf(Math.max(p003b0.f.d(jC), p003b0.f.b(jC)) * 0.3f);
                        }
                        if (pVar.a == null) {
                            pVar.a = new p003b0.c(dVar.P());
                        }
                        if (pVar.f730e == null) {
                            pVar.f730e = new p003b0.c(S1.b.v(p003b0.f.d(dVar.c()) / 2.0f, p003b0.f.b(dVar.c()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) pVar.f736k.getValue()).booleanValue() || ((Boolean) pVar.f735j.getValue()).booleanValue()) ? ((Number) pVar.f731f.d()).floatValue() : 1.0f;
                        Float f5 = pVar.f729d;
                        F1.j.b(f5);
                        jArr2 = jArr3;
                        float fK = H1.a.K(f5.floatValue(), pVar.f727b, ((Number) pVar.f732g.d()).floatValue());
                        p003b0.c cVar = pVar.a;
                        F1.j.b(cVar);
                        float fD = p003b0.c.d(cVar.a);
                        p003b0.c cVar2 = pVar.f730e;
                        F1.j.b(cVar2);
                        objArr3 = objArr5;
                        float fD2 = p003b0.c.d(cVar2.a);
                        C0376d c0376d = pVar.f733h;
                        objArr4 = objArr6;
                        float fK2 = H1.a.K(fD, fD2, ((Number) c0376d.d()).floatValue());
                        p003b0.c cVar3 = pVar.a;
                        F1.j.b(cVar3);
                        i2 = length;
                        float fE = p003b0.c.e(cVar3.a);
                        p003b0.c cVar4 = pVar.f730e;
                        F1.j.b(cVar4);
                        long jV = S1.b.v(fK2, H1.a.K(fE, p003b0.c.e(cVar4.a), ((Number) c0376d.d()).floatValue()));
                        long jB2 = C0316s.b(C0316s.d(jB) * fFloatValue, jB);
                        if (pVar.f728c) {
                            float fD3 = p003b0.f.d(dVar.c());
                            float fB = p003b0.f.b(dVar.c());
                            I0.n nVarB = dVar.B();
                            long jH = nVarB.h();
                            nVarB.d().k();
                            try {
                                ((I0.n) ((A.F) nVarB.a).f23i).d().p(0.0f, 0.0f, fD3, fB, 1);
                                dVar.S(jB2, fK, (120 & 4) != 0 ? dVar.P() : jV, 1.0f, p010e0.g.a, null, 3);
                                nVarB.d().c();
                                nVarB.p(jH);
                            } catch (Throwable th) {
                                nVarB.d().c();
                                nVarB.p(jH);
                                throw th;
                            }
                        } else {
                            dVar.S(jB2, fK, (120 & 4) != 0 ? dVar.P() : jV, 1.0f, p010e0.g.a, null, 3);
                        }
                    } else {
                        f3 = f3;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i2 = length;
                    }
                    j2 >>= 8;
                    i6++;
                    f3 = f3;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i2;
                    objArr6 = objArr4;
                    i4 = 8;
                    c0056d = this;
                }
                f2 = f3;
                jArr = jArr3;
                objArr2 = objArr6;
                int i8 = length;
                int i9 = i4;
                objArr = objArr5;
                if (i5 != i9) {
                    return;
                } else {
                    length = i8;
                }
            } else {
                f2 = f3;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            c0056d = this;
            f3 = f2;
            objArr5 = objArr;
            jArr3 = jArr;
            objArr6 = objArr2;
        }
    }

    @Override // F.y
    public final void L0(p044q.l lVar) {
        Object objG0;
        p pVar = (p) this.E.e(lVar);
        if (pVar != null) {
            pVar.f736k.setValue(Boolean.TRUE);
            p050s1.m mVar = p050s1.m.a;
            do {
                C0179m c0179m = pVar.f734i;
                objG0 = c0179m.g0(c0179m.R(), mVar);
                if (objG0 == M1.A.f2200d || objG0 == M1.A.f2201e) {
                    return;
                }
            } while (objG0 == M1.A.f2202f);
        }
    }
}
