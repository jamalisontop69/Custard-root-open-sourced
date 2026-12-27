package J;

/* JADX INFO: loaded from: classes.dex */
public final class G extends T.x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f1781h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p021i.v f1784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1786g;

    public G() {
        p021i.v vVar = p021i.C.a;
        F1.j.c(vVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f1784e = vVar;
        this.f1785f = f1781h;
    }

    @Override // T.x
    public final void a(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        G g2 = (G) xVar;
        this.f1784e = g2.f1784e;
        this.f1785f = g2.f1785f;
        this.f1786g = g2.f1786g;
    }

    @Override // T.x
    public final T.x b() {
        return new G();
    }

    public final boolean c(I i2, T.g gVar) {
        boolean z2;
        boolean z3;
        Object obj = T.n.f2890b;
        synchronized (obj) {
            z2 = true;
            z3 = (this.f1782c == gVar.d() && this.f1783d == gVar.h()) ? false : true;
        }
        if (this.f1785f == f1781h || (z3 && this.f1786g != d(i2, gVar))) {
            z2 = false;
        }
        if (z2 && z3) {
            synchronized (obj) {
                this.f1782c = gVar.d();
                this.f1783d = gVar.h();
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[DONT_INVERT, PHI: r10
  0x00a3: PHI (r10v2 int) = (r10v1 int), (r10v4 int) binds: [B:18:0x0040, B:38:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[LOOP:1: B:17:0x0033->B:42:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a1 A[EDGE_INSN: B:69:0x00a1->B:40:0x00a1 BREAK  A[LOOP:1: B:17:0x0033->B:42:0x00a5], SYNTHETIC] */
    public final int d(I i2, T.g gVar) {
        p021i.v vVar;
        int i3;
        int i4;
        T.x xVarJ;
        synchronized (T.n.f2890b) {
            vVar = this.f1784e;
        }
        char c2 = 7;
        if (vVar.f4953e == 0) {
            return 7;
        }
        L.d dVarC = C0114d.C();
        int i5 = dVarC.f2163j;
        int i6 = 1;
        int i7 = 0;
        if (i5 > 0) {
            Object[] objArr = dVarC.f2161h;
            int i8 = 0;
            do {
                ((C0138p) objArr[i8]).b();
                i8++;
            } while (i8 < i5);
        }
        try {
            Object[] objArr2 = vVar.f4950b;
            int[] iArr = vVar.f4951c;
            long[] jArr = vVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i9 = 0;
                while (true) {
                    long j2 = jArr[i9];
                    if ((((~j2) << c2) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i9 != length) {
                            break;
                            break;
                        }
                        i9++;
                        c2 = 7;
                        i6 = 1;
                    } else {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j2 & 255) < 128) {
                                int i13 = (i9 << 3) + i12;
                                T.v vVar2 = (T.v) objArr2[i13];
                                if (iArr[i13] == i6) {
                                    if (vVar2 instanceof I) {
                                        I i14 = (I) vVar2;
                                        xVarJ = i14.g((G) T.n.j(i14.f1797k, gVar), gVar, false, i14.f1795i);
                                    } else {
                                        xVarJ = T.n.j(vVar2.a(), gVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(xVarJ)) * 31) + xVarJ.a;
                                }
                                i4 = 8;
                            } else {
                                i4 = i10;
                            }
                            j2 >>= i4;
                            i12++;
                            i10 = i4;
                            i6 = 1;
                        }
                        if (i11 != i10) {
                            break;
                        }
                        if (i9 != length) {
                            break;
                        }
                        i9++;
                        c2 = 7;
                        i6 = 1;
                    }
                }
                i3 = iIdentityHashCode;
            } else {
                i3 = 7;
            }
            int i15 = dVarC.f2163j;
            if (i15 <= 0) {
                return i3;
            }
            Object[] objArr3 = dVarC.f2161h;
            do {
                ((C0138p) objArr3[i7]).a();
                i7++;
            } while (i7 < i15);
            return i3;
        } catch (Throwable th) {
            int i16 = dVarC.f2163j;
            if (i16 > 0) {
                Object[] objArr4 = dVarC.f2161h;
                do {
                    ((C0138p) objArr4[i7]).a();
                    i7++;
                } while (i7 < i16);
            }
            throw th;
        }
    }
}
