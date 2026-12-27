package T;

import A.F;
import J.C0114d;
import J.C0138p;
import J.G;
import J.I;
import java.util.HashMap;
import p052t0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final E1.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p021i.v f2905c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2912j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2906d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f2907e = new F(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p021i.y f2908f = new p021i.y();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p021i.B f2909g = new p021i.B();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final L.d f2910h = new L.d(new I[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0138p f2911i = new C0138p(this, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F f2913k = new F(8);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f2914l = new HashMap();

    public s(E1.c cVar) {
        this.a = cVar;
    }

    public final void a(Object obj, E1.c cVar, E1.a aVar) {
        long[] jArr;
        int i2;
        Object obj2 = this.f2904b;
        p021i.v vVar = this.f2905c;
        int i3 = this.f2906d;
        this.f2904b = obj;
        this.f2905c = (p021i.v) this.f2908f.e(obj);
        if (this.f2906d == -1) {
            this.f2906d = n.k().d();
        }
        C0138p c0138p = this.f2911i;
        L.d dVarC = C0114d.C();
        try {
            dVarC.b(c0138p);
            r.e(cVar, aVar);
            dVarC.n(dVarC.f2163j - 1);
            Object obj3 = this.f2904b;
            F1.j.b(obj3);
            int i4 = this.f2906d;
            p021i.v vVar2 = this.f2905c;
            if (vVar2 != null) {
                long[] jArr2 = vVar2.a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr2[i5];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j2 & 255) < 128) {
                                    int i9 = (i5 << 3) + i8;
                                    Object obj4 = vVar2.f4950b[i9];
                                    boolean z2 = vVar2.f4951c[i9] != i4;
                                    if (z2) {
                                        d(obj3, obj4);
                                    }
                                    if (z2) {
                                        vVar2.e(i9);
                                    }
                                    i2 = 8;
                                } else {
                                    i2 = i6;
                                }
                                j2 >>= i2;
                                i8++;
                                i6 = i2;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i7 != i6) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i5 == length) {
                            break;
                        }
                        i5++;
                        jArr2 = jArr;
                    }
                }
            }
            this.f2904b = obj2;
            this.f2905c = vVar;
            this.f2906d = i3;
        } catch (Throwable th) {
            dVarC.n(dVarC.f2163j - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18511. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean b(java.util.Set r46) {
        /*
            Method dump skipped, instruction units count: 1851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: T.s.b(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i2, Object obj2, p021i.v vVar) {
        int i3;
        if (this.f2912j > 0) {
            return;
        }
        int iB = vVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i3 = -1;
        } else {
            i3 = vVar.f4951c[iB];
        }
        vVar.f4950b[iB] = obj;
        vVar.f4951c[iB] = i2;
        if ((obj instanceof I) && i3 != i2) {
            G gH = ((I) obj).h();
            this.f2914l.put(obj, gH.f1785f);
            p021i.v vVar2 = gH.f1784e;
            F f2 = this.f2913k;
            f2.A(obj);
            Object[] objArr = vVar2.f4950b;
            long[] jArr = vVar2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j2 & 255) < 128) {
                                v vVar3 = (v) objArr[(i4 << 3) + i6];
                                if (vVar3 instanceof w) {
                                    ((w) vVar3).f(2);
                                }
                                f2.q(vVar3, obj);
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (i3 == -1) {
            if (obj instanceof w) {
                ((w) obj).f(2);
            }
            this.f2907e.q(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        F f2 = this.f2907e;
        f2.z(obj2, obj);
        if (!(obj2 instanceof I) || ((p021i.y) f2.f23i).b(obj2)) {
            return;
        }
        this.f2913k.A(obj2);
        this.f2914l.remove(obj2);
    }

    public final void e() {
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        long j2;
        int i4;
        char c2;
        long j3;
        int i5;
        long[] jArr3;
        p021i.y yVar = this.f2908f;
        long[] jArr4 = yVar.a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j4 = jArr4[i6];
            char c3 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                int i9 = 0;
                while (i9 < i8) {
                    if ((j4 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = yVar.f4961b[i10];
                        p021i.v vVar = (p021i.v) yVar.f4962c[i10];
                        F1.j.c(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        Boolean boolValueOf = Boolean.valueOf(!((g0) obj).k());
                        if (boolValueOf.booleanValue()) {
                            Object[] objArr = vVar.f4950b;
                            int[] iArr = vVar.f4951c;
                            long[] jArr5 = vVar.a;
                            int length2 = jArr5.length - 2;
                            jArr2 = jArr4;
                            i3 = i6;
                            j2 = j4;
                            if (length2 >= 0) {
                                int i11 = 0;
                                while (true) {
                                    long j6 = jArr5[i11];
                                    i4 = i8;
                                    c2 = 7;
                                    j3 = -9187201950435737472L;
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j6 & 255) < 128) {
                                                int i14 = (i11 << 3) + i13;
                                                Object obj2 = objArr[i14];
                                                int i15 = iArr[i14];
                                                d(obj, obj2);
                                            }
                                            j6 >>= 8;
                                            i13++;
                                            jArr5 = jArr5;
                                        }
                                        jArr3 = jArr5;
                                        if (i12 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr5;
                                    }
                                    if (i11 == length2) {
                                        break;
                                    }
                                    i11++;
                                    i8 = i4;
                                    jArr5 = jArr3;
                                }
                            } else {
                                i4 = i8;
                                j3 = -9187201950435737472L;
                                c2 = 7;
                            }
                        } else {
                            jArr2 = jArr4;
                            i3 = i6;
                            j2 = j4;
                            i4 = i8;
                            c2 = c3;
                            j3 = j5;
                        }
                        if (boolValueOf.booleanValue()) {
                            yVar.h(i10);
                        }
                        i5 = 8;
                    } else {
                        jArr2 = jArr4;
                        i3 = i6;
                        j2 = j4;
                        i4 = i8;
                        c2 = c3;
                        j3 = j5;
                        i5 = i7;
                    }
                    j4 = j2 >> i5;
                    i9++;
                    i7 = i5;
                    j5 = j3;
                    c3 = c2;
                    jArr4 = jArr2;
                    i6 = i3;
                    i8 = i4;
                }
                jArr = jArr4;
                int i16 = i6;
                if (i8 != i7) {
                    return;
                } else {
                    i2 = i16;
                }
            } else {
                jArr = jArr4;
                i2 = i6;
            }
            if (i2 == length) {
                return;
            }
            i6 = i2 + 1;
            jArr4 = jArr;
        }
    }
}
