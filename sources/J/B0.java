package J;

import T.C0208b;
import android.os.Trace;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D0 f1736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p021i.B f1737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p021i.B f1738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f1739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f1740m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p021i.B f1741n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f1742o;
    public final /* synthetic */ p021i.B p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Set f1743q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(D0 d2, p021i.B b2, p021i.B b3, List list, List list2, p021i.B b4, List list3, p021i.B b5, Set set) {
        super(1);
        this.f1736i = d2;
        this.f1737j = b2;
        this.f1738k = b3;
        this.f1739l = list;
        this.f1740m = list2;
        this.f1741n = b4;
        this.f1742o = list3;
        this.p = b5;
        this.f1743q = set;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x0185  */
    /* JADX WARN: Code duplicated, block: B:113:0x0191 A[Catch: all -> 0x01b7, Exception -> 0x01b9, TryCatch #10 {Exception -> 0x01b9, blocks: (B:108:0x017c, B:111:0x0186, B:113:0x0191, B:115:0x019f, B:117:0x01a7), top: B:239:0x017c, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x019f A[Catch: all -> 0x01b7, Exception -> 0x01b9, TryCatch #10 {Exception -> 0x01b9, blocks: (B:108:0x017c, B:111:0x0186, B:113:0x0191, B:115:0x019f, B:117:0x01a7), top: B:239:0x017c, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a7 A[Catch: all -> 0x01b7, Exception -> 0x01b9, TRY_LEAVE, TryCatch #10 {Exception -> 0x01b9, blocks: (B:108:0x017c, B:111:0x0186, B:113:0x0191, B:115:0x019f, B:117:0x01a7), top: B:239:0x017c, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cd A[LOOP:2: B:111:0x0186->B:130:0x01cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x01e9 A[Catch: all -> 0x00db, TryCatch #12 {all -> 0x00db, blocks: (B:29:0x0067, B:30:0x006c, B:40:0x008a, B:41:0x008b, B:42:0x0091, B:44:0x0099, B:47:0x00a5, B:61:0x00d7, B:70:0x00f4, B:102:0x016b, B:99:0x015b, B:106:0x0176, B:131:0x01d0, B:137:0x01e9, B:138:0x01eb, B:140:0x01ef, B:141:0x01f0, B:144:0x0204, B:145:0x0205, B:135:0x01e5, B:136:0x01e8, B:134:0x01e0, B:103:0x0170, B:104:0x0173, B:68:0x00f0, B:69:0x00f3, B:66:0x00e8, B:208:0x02f7, B:162:0x0234, B:164:0x023d, B:190:0x02a7, B:192:0x02ad, B:193:0x02b0, B:195:0x02b7, B:196:0x02c2, B:198:0x02c8, B:199:0x02d5, B:204:0x02df, B:166:0x0245, B:167:0x0247, B:189:0x02a6, B:205:0x02eb, B:206:0x02ec, B:212:0x02ff, B:213:0x0302, B:214:0x0303, B:215:0x0304, B:50:0x00ad, B:52:0x00b4, B:57:0x00c4, B:59:0x00cb, B:65:0x00de, B:73:0x0102, B:76:0x010e, B:84:0x0134, B:101:0x015f, B:139:0x01ec, B:31:0x006d, B:33:0x0073, B:34:0x0076, B:39:0x0085, B:168:0x0248, B:170:0x0253, B:172:0x025f, B:174:0x0265, B:177:0x026c, B:178:0x026f, B:180:0x0277, B:182:0x0283, B:184:0x0289, B:187:0x0299, B:186:0x0291, B:188:0x029d, B:108:0x017c, B:111:0x0186, B:113:0x0191, B:115:0x019f, B:117:0x01a7, B:133:0x01d4, B:146:0x0206, B:148:0x020d, B:150:0x0215, B:152:0x021b, B:157:0x0226, B:207:0x02ed), top: B:242:0x0067, inners: #0, #1, #3, #4, #5, #9, #11, #17 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01d0 A[EDGE_INSN: B:257:0x01d0->B:131:0x01d0 BREAK  A[LOOP:2: B:111:0x0186->B:130:0x01cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01d0 A[EDGE_INSN: B:258:0x01d0->B:131:0x01d0 BREAK  A[LOOP:2: B:111:0x0186->B:130:0x01cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x015b A[EDGE_INSN: B:260:0x015b->B:99:0x015b BREAK  A[LOOP:4: B:76:0x010e->B:95:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x015b A[EDGE_INSN: B:261:0x015b->B:99:0x015b BREAK  A[LOOP:4: B:76:0x010e->B:95:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:79:0x011b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0129  */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    /* JADX WARN: Code duplicated, block: B:94:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0150 A[LOOP:4: B:76:0x010e->B:95:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x0159  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    @Override // E1.c
    public final Object k(Object obj) {
        boolean zV;
        p021i.B b2;
        p021i.B b3;
        Object[] objArr;
        long[] jArr;
        int length;
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        Object[] objArr2;
        long[] jArr2;
        int length2;
        int i5;
        long j4;
        int i6;
        long j5;
        int i7;
        boolean z2;
        long jLongValue = ((Number) obj).longValue();
        D0 d2 = this.f1736i;
        synchronized (d2.f1756b) {
            zV = d2.v();
        }
        boolean z3 = false;
        if (zV) {
            D0 d3 = this.f1736i;
            Trace.beginSection("Recomposer:animation");
            try {
                d3.a.c(jLongValue);
                synchronized (T.n.f2890b) {
                    p021i.B b4 = ((C0208b) T.n.f2897i.get()).f2857h;
                    z2 = b4 != null && b4.h();
                }
                if (z2) {
                    T.n.a();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        D0 d4 = this.f1736i;
        p021i.B b5 = this.f1737j;
        p021i.B b6 = this.f1738k;
        ?? r2 = this.f1739l;
        List list = this.f1740m;
        p021i.B b7 = this.f1741n;
        ?? r14 = this.f1742o;
        p021i.B b8 = this.p;
        Set set = this.f1743q;
        Trace.beginSection("Recomposer:recompose");
        try {
            D0.r(d4);
            synchronized (d4.f1756b) {
                try {
                    L.d dVar = d4.f1762h;
                    int i8 = dVar.f2163j;
                    if (i8 > 0) {
                        Object[] objArr3 = dVar.f2161h;
                        int i9 = 0;
                        do {
                            r2.add((C0151w) objArr3[i9]);
                            i9++;
                        } while (i9 < i8);
                    }
                    d4.f1762h.g();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b5.b();
            b6.b();
            try {
                while (true) {
                    if (!(!r2.isEmpty()) && !(!list.isEmpty())) {
                        break;
                    }
                    boolean z4 = z3;
                    p021i.B b9 = b5;
                    try {
                        try {
                            int size = r2.size();
                            for (?? r7 = z4; r7 < size; r7++) {
                                C0151w c0151w = (C0151w) r2.get(r7);
                                b2 = b9;
                                try {
                                    C0151w c0151wQ = D0.q(d4, c0151w, b2);
                                    if (c0151wQ != null) {
                                        r14.add(c0151wQ);
                                    }
                                    b6.a(c0151w);
                                    b9 = b2;
                                } catch (Exception e2) {
                                    e = e2;
                                    D0.C(d4, e, true, 2);
                                    C0.q(d4, r2, list, r14, b7, b8, b2, b6);
                                    r2.clear();
                                    Trace.endSection();
                                    return p050s1.m.a;
                                }
                            }
                            b5 = b9;
                            r2.clear();
                            if (b5.h() || d4.f1762h.l()) {
                                synchronized (d4.f1756b) {
                                    try {
                                        ?? X2 = d4.x();
                                        int size2 = X2.size();
                                        for (?? r10 = z4; r10 < size2; r10++) {
                                            C0151w c0151w2 = (C0151w) X2.get(r10);
                                            if (!b6.c(c0151w2) && c0151w2.v(set)) {
                                                r2.add(c0151w2);
                                            }
                                        }
                                        L.d dVar2 = d4.f1762h;
                                        int i10 = dVar2.f2163j;
                                        boolean z5 = z4;
                                        ?? r11 = z5;
                                        ?? r12 = z5;
                                        while (r12 < i10) {
                                            C0151w c0151w3 = (C0151w) dVar2.f2161h[r12];
                                            if (!b6.c(c0151w3) && !r2.contains(c0151w3)) {
                                                r2.add(c0151w3);
                                                r11++;
                                            } else if (r11 > 0) {
                                                Object[] objArr4 = dVar2.f2161h;
                                                objArr4[r12 - r11] = objArr4[r12];
                                            }
                                            r12++;
                                            r11 = r11;
                                        }
                                        ?? r13 = i10 - r11;
                                        p053t1.k.a0(dVar2.f2161h, r13, i10);
                                        dVar2.f2163j = r13;
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                            }
                            if (r2.isEmpty()) {
                                try {
                                    C0.s(list, d4);
                                    while (!list.isEmpty()) {
                                        List listA = d4.A(list, b5);
                                        b7.getClass();
                                        for (Object obj2 : listA) {
                                            b7.f4886b[b7.d(obj2)] = obj2;
                                        }
                                        C0.s(list, d4);
                                    }
                                } catch (Exception e3) {
                                    D0.C(d4, e3, true, 2);
                                    C0.q(d4, r2, list, r14, b7, b8, b5, b6);
                                }
                            }
                            z3 = false;
                        } catch (Throwable th4) {
                            r2.clear();
                            throw th4;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        b2 = b9;
                    }
                    Trace.endSection();
                    return p050s1.m.a;
                }
                if (!r14.isEmpty()) {
                    try {
                        int size3 = r14.size();
                        for (?? r5 = z3; r5 < size3; r5++) {
                            b8.a((C0151w) r14.get(r5));
                        }
                        int size4 = r14.size();
                        for (?? r6 = z3; r6 < size4; r6++) {
                            ((C0151w) r14.get(r6)).f();
                        }
                        r14.clear();
                        try {
                            if (b7.h()) {
                                try {
                                    b8.i(b7);
                                    objArr = b7.f4886b;
                                    jArr = b7.a;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i2 = 0;
                                        while (true) {
                                            j2 = jArr[i2];
                                            b3 = b5;
                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                if (i2 != length) {
                                                    break;
                                                    break;
                                                }
                                                i2++;
                                                b5 = b3;
                                            } else {
                                                i3 = 8 - ((~(i2 - length)) >>> 31);
                                                j3 = j2;
                                                for (i4 = 0; i4 < i3; i4++) {
                                                    if ((j3 & 255) < 128) {
                                                        try {
                                                            ((C0151w) objArr[(i2 << 3) + i4]).h();
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            D0.C(d4, e, false, 6);
                                                            C0.q(d4, r2, list, r14, b7, b8, b3, b6);
                                                            b7.b();
                                                            Trace.endSection();
                                                            return p050s1.m.a;
                                                        }
                                                    }
                                                    j3 >>= 8;
                                                }
                                                if (i3 == 8) {
                                                    break;
                                                }
                                                if (i2 != length) {
                                                    break;
                                                }
                                                i2++;
                                                b5 = b3;
                                            }
                                        }
                                    } else {
                                        b3 = b5;
                                    }
                                    b7.b();
                                } catch (Exception e6) {
                                    e = e6;
                                    b3 = b5;
                                }
                            } else {
                                b3 = b5;
                            }
                            if (b8.h()) {
                                try {
                                    try {
                                        objArr2 = b8.f4886b;
                                        jArr2 = b8.a;
                                        length2 = jArr2.length - 2;
                                        if (length2 >= 0) {
                                            i5 = 0;
                                            while (true) {
                                                j4 = jArr2[i5];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    i6 = 8 - ((~(i5 - length2)) >>> 31);
                                                    j5 = j4;
                                                    for (i7 = 0; i7 < i6; i7++) {
                                                        if ((j5 & 255) < 128) {
                                                            ((C0151w) objArr2[(i5 << 3) + i7]).i();
                                                        }
                                                        j5 >>= 8;
                                                    }
                                                    if (i6 == 8) {
                                                        break;
                                                    }
                                                }
                                                if (i5 != length2) {
                                                    break;
                                                }
                                                i5++;
                                            }
                                        }
                                        b8.b();
                                        synchronized (d4.f1756b) {
                                            d4.u();
                                        }
                                        T.n.k().m();
                                        b6.b();
                                        b3.b();
                                        d4.f1768n = null;
                                    } catch (Exception e7) {
                                        D0.C(d4, e7, false, 6);
                                        C0.q(d4, r2, list, r14, b7, b8, b3, b6);
                                        b8.b();
                                    }
                                } catch (Throwable th5) {
                                    b8.b();
                                    throw th5;
                                }
                            } else {
                                synchronized (d4.f1756b) {
                                    d4.u();
                                    T.n.k().m();
                                    b6.b();
                                    b3.b();
                                    d4.f1768n = null;
                                }
                            }
                        } catch (Throwable th6) {
                            b7.b();
                            throw th6;
                        }
                    } catch (Exception e8) {
                        D0.C(d4, e8, z3, 6);
                        C0.q(d4, r2, list, r14, b7, b8, b5, b6);
                        r14.clear();
                    }
                } else {
                    if (b7.h()) {
                        b8.i(b7);
                        objArr = b7.f4886b;
                        jArr = b7.a;
                        length = jArr.length - 2;
                        if (length >= 0) {
                            i2 = 0;
                            while (true) {
                                j2 = jArr[i2];
                                b3 = b5;
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                    b5 = b3;
                                } else {
                                    i3 = 8 - ((~(i2 - length)) >>> 31);
                                    j3 = j2;
                                    while (i4 < i3) {
                                        if ((j3 & 255) < 128) {
                                            ((C0151w) objArr[(i2 << 3) + i4]).h();
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i3 == 8) {
                                        break;
                                        break;
                                    }
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                    b5 = b3;
                                }
                            }
                        } else {
                            b3 = b5;
                        }
                        b7.b();
                    } else {
                        b3 = b5;
                    }
                    if (b8.h()) {
                        objArr2 = b8.f4886b;
                        jArr2 = b8.a;
                        length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            i5 = 0;
                            while (true) {
                                j4 = jArr2[i5];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    i6 = 8 - ((~(i5 - length2)) >>> 31);
                                    j5 = j4;
                                    while (i7 < i6) {
                                        if ((j5 & 255) < 128) {
                                            ((C0151w) objArr2[(i5 << 3) + i7]).i();
                                        }
                                        j5 >>= 8;
                                    }
                                    if (i6 == 8) {
                                        break;
                                        break;
                                    }
                                }
                                if (i5 != length2) {
                                    break;
                                    break;
                                }
                                i5++;
                            }
                        }
                        b8.b();
                        synchronized (d4.f1756b) {
                            d4.u();
                            T.n.k().m();
                            b6.b();
                            b3.b();
                            d4.f1768n = null;
                        }
                    } else {
                        synchronized (d4.f1756b) {
                            d4.u();
                            T.n.k().m();
                            b6.b();
                            b3.b();
                            d4.f1768n = null;
                        }
                    }
                }
                Trace.endSection();
                return p050s1.m.a;
            } catch (Throwable th7) {
                r14.clear();
                throw th7;
            }
        } catch (Throwable th8) {
            Trace.endSection();
            throw th8;
        }
    }
}
