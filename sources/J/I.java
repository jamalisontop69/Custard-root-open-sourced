package J;

/* JADX INFO: loaded from: classes.dex */
public final class I extends T.w implements W0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E1.a f1795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Q0 f1796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G f1797k = new G();

    public I(E1.a aVar, Q0 q0) {
        this.f1795i = aVar;
        this.f1796j = q0;
    }

    @Override // T.v
    public final T.x a() {
        return this.f1797k;
    }

    @Override // T.v
    public final void b(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f1797k = (G) xVar;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x00a0 A[EDGE_INSN: B:119:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x004b->B:33:0x009b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009b A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x009b, LOOP_END, TryCatch #3 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x005e, B:22:0x0069, B:24:0x0073, B:26:0x0089, B:29:0x0090, B:33:0x009b, B:34:0x00a0), top: B:114:0x0025 }] */
    public final G g(G g2, T.g gVar, boolean z2, E1.a aVar) {
        int i2;
        G g3;
        Q0 q0;
        int i3;
        int i4 = 0;
        if (!g2.c(this, gVar)) {
            p021i.v vVar = new p021i.v();
            I0.n nVar = R0.a;
            R.b bVar = (R.b) nVar.c();
            if (bVar == null) {
                i2 = 0;
                bVar = new R.b(0);
                nVar.l(bVar);
            } else {
                i2 = 0;
            }
            R.b bVar2 = bVar;
            int i5 = bVar2.a;
            L.d dVarC = C0114d.C();
            int i6 = dVarC.f2163j;
            if (i6 > 0) {
                Object[] objArr = dVarC.f2161h;
                int i7 = i2;
                do {
                    ((C0138p) objArr[i7]).b();
                    i7++;
                } while (i7 < i6);
            }
            try {
                bVar2.a = i5 + 1;
                Object objE = T.r.e(new H(this, bVar2, vVar, i5, 0), aVar);
                bVar2.a = i5;
                int i8 = dVarC.f2163j;
                if (i8 > 0) {
                    Object[] objArr2 = dVarC.f2161h;
                    do {
                        ((C0138p) objArr2[i2]).a();
                        i2++;
                    } while (i2 < i8);
                }
                Object obj = T.n.f2890b;
                synchronized (obj) {
                    try {
                        T.g gVarK = T.n.k();
                        Object obj2 = g2.f1785f;
                        if (obj2 == G.f1781h || (q0 = this.f1796j) == null || !q0.a(objE, obj2)) {
                            G g4 = this.f1797k;
                            synchronized (obj) {
                                T.x xVarM = T.n.m(g4, this);
                                xVarM.a(g4);
                                xVarM.a = gVarK.d();
                                g3 = (G) xVarM;
                                g3.f1784e = vVar;
                                g3.f1786g = g3.d(this, gVarK);
                                g3.f1785f = objE;
                            }
                            return g3;
                        }
                        g2.f1784e = vVar;
                        g2.f1786g = g2.d(this, gVarK);
                        g3 = g2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                R.b bVar3 = (R.b) R0.a.c();
                if (bVar3 != null && bVar3.a == 0) {
                    T.n.k().m();
                    synchronized (obj) {
                        T.g gVarK2 = T.n.k();
                        g3.f1782c = gVarK2.d();
                        g3.f1783d = gVarK2.h();
                    }
                }
                return g3;
            } catch (Throwable th2) {
                int i9 = dVarC.f2163j;
                if (i9 > 0) {
                    Object[] objArr3 = dVarC.f2161h;
                    do {
                        ((C0138p) objArr3[i2]).a();
                        i2++;
                    } while (i2 < i9);
                }
                throw th2;
            }
        }
        if (z2) {
            L.d dVarC2 = C0114d.C();
            int i10 = dVarC2.f2163j;
            if (i10 > 0) {
                Object[] objArr4 = dVarC2.f2161h;
                int i11 = 0;
                do {
                    ((C0138p) objArr4[i11]).b();
                    i11++;
                } while (i11 < i10);
            }
            try {
                p021i.v vVar2 = g2.f1784e;
                I0.n nVar2 = R0.a;
                R.b bVar4 = (R.b) nVar2.c();
                if (bVar4 == null) {
                    bVar4 = new R.b(0);
                    nVar2.l(bVar4);
                }
                int i12 = bVar4.a;
                Object[] objArr5 = vVar2.f4950b;
                int[] iArr = vVar2.f4951c;
                long[] jArr = vVar2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j2 = jArr[i13];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                            i4 = 0;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            while (i4 < i15) {
                                if ((j2 & 255) < 128) {
                                    int i16 = (i13 << 3) + i4;
                                    T.v vVar3 = (T.v) objArr5[i16];
                                    bVar4.a = i12 + iArr[i16];
                                    E1.c cVarF = gVar.f();
                                    if (cVarF != null) {
                                        cVarF.k(vVar3);
                                    }
                                    i3 = 8;
                                } else {
                                    i3 = i14;
                                }
                                j2 >>= i3;
                                i4++;
                                i14 = i3;
                            }
                            if (i15 != i14) {
                                break;
                            }
                            if (i13 != length) {
                                break;
                            }
                            i13++;
                            i4 = 0;
                        }
                    }
                }
                bVar4.a = i12;
                int i17 = dVarC2.f2163j;
                if (i17 > 0) {
                    Object[] objArr6 = dVarC2.f2161h;
                    int i18 = 0;
                    do {
                        ((C0138p) objArr6[i18]).a();
                        i18++;
                    } while (i18 < i17);
                }
            } catch (Throwable th3) {
                int i19 = dVarC2.f2163j;
                if (i19 > 0) {
                    Object[] objArr7 = dVarC2.f2161h;
                    int i20 = 0;
                    do {
                        ((C0138p) objArr7[i20]).a();
                        i20++;
                    } while (i20 < i19);
                }
                throw th3;
            }
        }
        return g2;
    }

    @Override // J.W0
    public final Object getValue() {
        E1.c cVarF = T.n.k().f();
        if (cVarF != null) {
            cVarF.k(this);
        }
        T.g gVarK = T.n.k();
        return g((G) T.n.j(this.f1797k, gVarK), gVarK, true, this.f1795i).f1785f;
    }

    public final G h() {
        T.g gVarK = T.n.k();
        return g((G) T.n.j(this.f1797k, gVarK), gVarK, false, this.f1795i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        G g2 = (G) T.n.i(this.f1797k);
        sb.append(g2.c(this, T.n.k()) ? String.valueOf(g2.f1785f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
