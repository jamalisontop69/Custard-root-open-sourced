package T;

import J.C0114d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p021i.G;

/* JADX INFO: loaded from: classes.dex */
public class c extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2853n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E1.c f2854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E1.c f2855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p021i.B f2857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f2858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f2859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f2860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2862m;

    public c(int i2, l lVar, E1.c cVar, E1.c cVar2) {
        super(i2, lVar);
        this.f2854e = cVar;
        this.f2855f = cVar2;
        this.f2859j = l.f2882l;
        this.f2860k = f2853n;
        this.f2861l = 1;
    }

    public void A(p021i.B b2) {
        this.f2857h = b2;
    }

    public c B(E1.c cVar, E1.c cVar2) {
        d dVar;
        if (!(!this.f2869c)) {
            C0114d.U("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f2862m && this.f2870d < 0) {
            C0114d.V("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = n.f2890b;
        synchronized (obj) {
            int i2 = n.f2892d;
            n.f2892d = i2 + 1;
            n.f2891c = n.f2891c.e(i2);
            l lVarE = e();
            r(lVarE.e(i2));
            dVar = new d(i2, n.e(lVarE, d() + 1, i2), n.l(cVar, f(), true), n.b(cVar2, i()), this);
        }
        if (!this.f2862m && !this.f2869c) {
            int iD = d();
            synchronized (obj) {
                int i3 = n.f2892d;
                n.f2892d = i3 + 1;
                q(i3);
                n.f2891c = n.f2891c.e(d());
            }
            r(n.e(e(), iD + 1, d()));
        }
        return dVar;
    }

    @Override // T.g
    public final void b() {
        n.f2891c = n.f2891c.b(d()).a(this.f2859j);
    }

    @Override // T.g
    public void c() {
        if (this.f2869c) {
            return;
        }
        this.f2869c = true;
        synchronized (n.f2890b) {
            int i2 = this.f2870d;
            if (i2 >= 0) {
                n.u(i2);
                this.f2870d = -1;
            }
        }
        l();
    }

    @Override // T.g
    public boolean g() {
        return false;
    }

    @Override // T.g
    public int h() {
        return this.f2856g;
    }

    @Override // T.g
    public E1.c i() {
        return this.f2855f;
    }

    @Override // T.g
    public void k() {
        this.f2861l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081 A[LOOP:0: B:19:0x0032->B:36:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[EDGE_INSN: B:44:0x008a->B:39:0x008a BREAK  A[LOOP:0: B:19:0x0032->B:36:0x0081], SYNTHETIC] */
    @Override // T.g
    public void l() {
        int i2 = this.f2861l;
        if (!(i2 > 0)) {
            C0114d.U("no pending nested snapshots");
            throw null;
        }
        int i3 = i2 - 1;
        this.f2861l = i3;
        if (i3 != 0 || this.f2862m) {
            return;
        }
        p021i.B bW = w();
        if (bW != null) {
            if (!(true ^ this.f2862m)) {
                C0114d.V("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = bW.f4886b;
            long[] jArr = bW.a;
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
                            if ((255 & j2) < 128) {
                                for (x xVarA = ((v) objArr[(i4 << 3) + i6]).a(); xVarA != null; xVarA = xVarA.f2930b) {
                                    int i7 = xVarA.a;
                                    if (i7 == iD || p053t1.l.i0(this.f2859j, Integer.valueOf(i7))) {
                                        xVarA.a = 0;
                                    }
                                }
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
        a();
    }

    @Override // T.g
    public void m() {
        if (this.f2862m || this.f2869c) {
            return;
        }
        u();
    }

    @Override // T.g
    public void n(v vVar) {
        p021i.B bW = w();
        if (bW == null) {
            int i2 = G.a;
            bW = new p021i.B();
            A(bW);
        }
        bW.a(vVar);
    }

    @Override // T.g
    public final void o() {
        int length = this.f2860k.length;
        for (int i2 = 0; i2 < length; i2++) {
            n.u(this.f2860k[i2]);
        }
        int i3 = this.f2870d;
        if (i3 >= 0) {
            n.u(i3);
            this.f2870d = -1;
        }
    }

    @Override // T.g
    public void s(int i2) {
        this.f2856g = i2;
    }

    @Override // T.g
    public g t(E1.c cVar) {
        e eVar;
        if (!(!this.f2869c)) {
            C0114d.U("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f2862m && this.f2870d < 0) {
            C0114d.V("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = n.f2890b;
        synchronized (obj) {
            int i2 = n.f2892d;
            n.f2892d = i2 + 1;
            n.f2891c = n.f2891c.e(i2);
            eVar = new e(i2, n.e(e(), iD + 1, i2), n.l(cVar, f(), true), this);
        }
        if (!this.f2862m && !this.f2869c) {
            int iD2 = d();
            synchronized (obj) {
                int i3 = n.f2892d;
                n.f2892d = i3 + 1;
                q(i3);
                n.f2891c = n.f2891c.e(d());
            }
            r(n.e(e(), iD2 + 1, d()));
        }
        return eVar;
    }

    public final void u() {
        z(d());
        if (this.f2862m || this.f2869c) {
            return;
        }
        int iD = d();
        synchronized (n.f2890b) {
            int i2 = n.f2892d;
            n.f2892d = i2 + 1;
            q(i2);
            n.f2891c = n.f2891c.e(d());
        }
        r(n.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 A[Catch: all -> 0x0115, LOOP:2: B:48:0x00eb->B:60:0x0120, LOOP_END, TryCatch #0 {all -> 0x0115, blocks: (B:43:0x00cf, B:45:0x00e1, B:48:0x00eb, B:50:0x00f7, B:52:0x0101, B:54:0x0109, B:57:0x0118, B:60:0x0120, B:62:0x0128, B:65:0x0132, B:67:0x013c, B:69:0x0146, B:71:0x014e, B:72:0x0159, B:78:0x0166, B:79:0x0169, B:81:0x016d, B:83:0x0174, B:84:0x0180), top: B:92:0x00cf }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0126 A[EDGE_INSN: B:98:0x0126->B:61:0x0126 BREAK  A[LOOP:2: B:48:0x00eb->B:60:0x0120], SYNTHETIC] */
    public r v() {
        HashMap mapC;
        p021i.B b2;
        p021i.B bW = w();
        if (bW != null) {
            AtomicReference atomicReference = n.f2897i;
            mapC = n.c((c) atomicReference.get(), this, n.f2891c.b(((C0208b) atomicReference.get()).f2868b));
        } else {
            mapC = null;
        }
        List list = p053t1.t.f6911h;
        synchronized (n.f2890b) {
            try {
                n.d(this);
                if (bW == null || bW.f4888d == 0) {
                    b();
                    C0208b c0208b = (C0208b) n.f2897i.get();
                    n.v(c0208b, m.f2888k);
                    b2 = c0208b.f2857h;
                    if (b2 == null || !b2.h()) {
                        b2 = null;
                    } else {
                        list = n.f2895g;
                    }
                } else {
                    C0208b c0208b2 = (C0208b) n.f2897i.get();
                    r rVarY = y(n.f2892d, mapC, n.f2891c.b(c0208b2.f2868b));
                    if (!rVarY.equals(i.f2871b)) {
                        return rVarY;
                    }
                    b();
                    n.v(c0208b2, m.f2888k);
                    b2 = c0208b2.f2857h;
                    A(null);
                    c0208b2.f2857h = null;
                    list = n.f2895g;
                }
                this.f2862m = true;
                if (b2 != null) {
                    L.f fVar = new L.f(b2);
                    if (true ^ b2.g()) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((E1.e) list.get(i2)).i(fVar, this);
                        }
                    }
                }
                if (bW != null && bW.h()) {
                    L.f fVar2 = new L.f(bW);
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((E1.e) list.get(i3)).i(fVar2, this);
                    }
                }
                synchronized (n.f2890b) {
                    try {
                        o();
                        n.g();
                        if (b2 != null) {
                            Object[] objArr = b2.f4886b;
                            long[] jArr = b2.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i4 = 0;
                                while (true) {
                                    long j2 = jArr[i4];
                                    long[] jArr2 = jArr;
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i4 != length) {
                                            break;
                                            break;
                                        }
                                        i4++;
                                        jArr = jArr2;
                                    } else {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((j2 & 255) < 128) {
                                                n.q((v) objArr[(i4 << 3) + i6]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i5 != 8) {
                                            break;
                                        }
                                        if (i4 != length) {
                                            break;
                                        }
                                        i4++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                        }
                        if (bW != null) {
                            Object[] objArr2 = bW.f4886b;
                            long[] jArr3 = bW.a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                while (true) {
                                    long j3 = jArr3[i7];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                        for (int i9 = 0; i9 < i8; i9++) {
                                            if ((j3 & 255) < 128) {
                                                n.q((v) objArr2[(i7 << 3) + i9]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i8 != 8) {
                                            break;
                                        }
                                    }
                                    if (i7 == length2) {
                                        break;
                                    }
                                    i7++;
                                }
                            }
                        }
                        ArrayList arrayList = this.f2858i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i10 = 0; i10 < size3; i10++) {
                                n.q((v) arrayList.get(i10));
                            }
                        }
                        this.f2858i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return i.f2871b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p021i.B w() {
        return this.f2857h;
    }

    @Override // T.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public E1.c f() {
        return this.f2854e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[LOOP:3: B:75:0x017a->B:76:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final r y(int i2, HashMap map, l lVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListS0;
        ArrayList arrayList3;
        int size;
        int i3;
        ArrayList arrayList4;
        int size2;
        int i4;
        v vVar;
        x xVar;
        l lVar2;
        Object[] objArr;
        long[] jArr;
        l lVar3;
        int i5;
        x xVarS;
        x xVarD;
        l lVarD = e().e(d()).d(this.f2859j);
        p021i.B bW = w();
        F1.j.b(bW);
        Object[] objArr2 = bW.f4886b;
        long[] jArr2 = bW.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            arrayList3 = null;
            arrayListS0 = null;
            while (true) {
                long j2 = jArr2[i6];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j2 & 255) < 128) {
                            v vVar2 = (v) objArr2[(i6 << 3) + i9];
                            x xVarA = vVar2.a();
                            x xVarS2 = n.s(xVarA, i2, lVar);
                            if (xVarS2 == null || (xVarS = n.s(xVarA, d(), lVarD)) == null) {
                                lVar3 = lVarD;
                            } else {
                                lVar3 = lVarD;
                                if (xVarS.a != 1 && !xVarS2.equals(xVarS)) {
                                    x xVarS3 = n.s(xVarA, d(), e());
                                    if (xVarS3 == null) {
                                        n.r();
                                        throw null;
                                    }
                                    if (map == null || (xVarD = (x) map.get(xVarS2)) == null) {
                                        xVarD = vVar2.d(xVarS, xVarS2, xVarS3);
                                    }
                                    if (xVarD == null) {
                                        return new h();
                                    }
                                    if (!xVarD.equals(xVarS3)) {
                                        if (xVarD.equals(xVarS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new p050s1.f(vVar2, xVarS2.b()));
                                            if (arrayListS0 == null) {
                                                arrayListS0 = new ArrayList();
                                            }
                                            arrayListS0.add(vVar2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!xVarD.equals(xVarS) ? new p050s1.f(vVar2, xVarD) : new p050s1.f(vVar2, xVarS.b()));
                                        }
                                    }
                                }
                            }
                            i5 = 8;
                        } else {
                            lVar3 = lVarD;
                            i5 = i7;
                        }
                        j2 >>= i5;
                        i9++;
                        i7 = i5;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        lVarD = lVar3;
                    }
                    lVar2 = lVarD;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    lVar2 = lVarD;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i6 != length) {
                    i6++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    lVarD = lVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListS0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i4 = 0; i4 < size2; i4++) {
                    p050s1.f fVar = (p050s1.f) arrayList3.get(i4);
                    vVar = (v) fVar.f6499h;
                    xVar = (x) fVar.f6500i;
                    xVar.a = d();
                    synchronized (n.f2890b) {
                        xVar.f2930b = vVar.a();
                        vVar.b(xVar);
                    }
                }
            }
            if (arrayListS0 != null) {
                size = arrayListS0.size();
                for (i3 = 0; i3 < size; i3++) {
                    bW.j((v) arrayListS0.get(i3));
                }
                arrayList4 = this.f2858i;
                if (arrayList4 != null) {
                    arrayListS0 = p053t1.l.s0(arrayList4, arrayListS0);
                }
                this.f2858i = arrayListS0;
            }
            return i.f2871b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListS0 = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i4 < size2) {
                p050s1.f fVar2 = (p050s1.f) arrayList3.get(i4);
                vVar = (v) fVar2.f6499h;
                xVar = (x) fVar2.f6500i;
                xVar.a = d();
                synchronized (n.f2890b) {
                    xVar.f2930b = vVar.a();
                    vVar.b(xVar);
                }
            }
        }
        if (arrayListS0 != null) {
            size = arrayListS0.size();
            while (i3 < size) {
                bW.j((v) arrayListS0.get(i3));
            }
            arrayList4 = this.f2858i;
            if (arrayList4 != null) {
                arrayListS0 = p053t1.l.s0(arrayList4, arrayListS0);
            }
            this.f2858i = arrayListS0;
        }
        return i.f2871b;
    }

    public final void z(int i2) {
        synchronized (n.f2890b) {
            this.f2859j = this.f2859j.e(i2);
        }
    }
}
