package p037n0;

import A.I;
import E1.e;
import J.Y;
import L.d;
import M1.A;
import M1.C0173g;
import M1.EnumC0191z;
import M1.InterfaceC0172f;
import M1.p0;
import O0.b;
import V.n;
import java.util.ArrayList;
import java.util.List;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.k0;
import p056u1.c;
import p062w1.k;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class F extends n implements b, k0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public i f5678C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f5679u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f5680v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object[] f5681w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f5682x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p0 f5683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i f5684z = z.a;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final d f5676A = new d(new D[16]);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final d f5677B = new d(new D[16]);
    public long D = 0;

    public F(Object obj, Object obj2, Object[] objArr, e eVar) {
        this.f5679u = obj;
        this.f5680v = obj2;
        this.f5681w = objArr;
        this.f5682x = eVar;
    }

    @Override // V.n
    public final void B0() {
        K0();
    }

    @Override // O0.b
    public final float E() {
        return AbstractC0534f.t(this).f6667y.E();
    }

    public final Object I0(e eVar, p062w1.d dVar) {
        C0173g c0173g = new C0173g(1, c.e(dVar));
        c0173g.s();
        D d2 = new D(this, c0173g);
        synchronized (this.f5676A) {
            this.f5676A.b(d2);
            new k(a.f7495h, c.e(c.d(eVar, d2, d2))).d(m.a);
        }
        c0173g.u(new I(d2, 23));
        return c0173g.q();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void J0(i iVar, j jVar) {
        d dVar;
        int i2;
        Object[] objArr;
        int i3;
        D d2;
        InterfaceC0172f interfaceC0172f;
        InterfaceC0172f interfaceC0172f2;
        synchronized (this.f5676A) {
            d dVar2 = this.f5677B;
            dVar2.c(dVar2.f2163j, this.f5676A);
        }
        try {
            int iOrdinal = jVar.ordinal();
            if (iOrdinal == 0) {
                dVar = this.f5677B;
                i2 = dVar.f2163j;
                if (i2 > 0) {
                    objArr = dVar.f2161h;
                    i3 = 0;
                    do {
                        d2 = (D) objArr[i3];
                        if (jVar == d2.f5672k && (interfaceC0172f = d2.f5671j) != null) {
                            d2.f5671j = null;
                            interfaceC0172f.d(iVar);
                        }
                        i3++;
                    } while (i3 < i2);
                }
            } else if (iOrdinal == 1) {
                d dVar3 = this.f5677B;
                int i4 = dVar3.f2163j;
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    Object[] objArr2 = dVar3.f2161h;
                    do {
                        D d3 = (D) objArr2[i5];
                        if (jVar == d3.f5672k && (interfaceC0172f2 = d3.f5671j) != null) {
                            d3.f5671j = null;
                            interfaceC0172f2.d(iVar);
                        }
                        i5--;
                    } while (i5 >= 0);
                }
            } else if (iOrdinal == 2) {
                dVar = this.f5677B;
                i2 = dVar.f2163j;
                if (i2 > 0) {
                    objArr = dVar.f2161h;
                    i3 = 0;
                    do {
                        d2 = (D) objArr[i3];
                        if (jVar == d2.f5672k) {
                            d2.f5671j = null;
                            interfaceC0172f.d(iVar);
                        }
                        i3++;
                    } while (i3 < i2);
                }
            }
        } finally {
            this.f5677B.g();
        }
    }

    public final void K0() {
        p0 p0Var = this.f5683y;
        if (p0Var != null) {
            p0Var.G(new Y("Pointer input was reset", 5));
            this.f5683y = null;
        }
    }

    @Override // O0.b
    public final float g() {
        return AbstractC0534f.t(this).f6667y.g();
    }

    @Override // p052t0.k0
    public final void i0(i iVar, j jVar, long j2) {
        this.D = j2;
        if (jVar == j.f5706h) {
            this.f5684z = iVar;
        }
        if (this.f5683y == null) {
            this.f5683y = A.p(w0(), null, EnumC0191z.f2288k, new E(this, null), 1);
        }
        J0(iVar, jVar);
        List list = iVar.a;
        int size = list.size();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z2 = true;
                break;
            } else if (!q.c((s) list.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (!(!z2)) {
            iVar = null;
        }
        this.f5678C = iVar;
    }

    @Override // p052t0.k0
    public final void q0() {
        K0();
    }

    @Override // p052t0.k0
    public final void s() {
        K0();
    }

    @Override // p052t0.k0
    public final void t() {
        i iVar = this.f5678C;
        if (iVar == null) {
            return;
        }
        List list = iVar.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!(!((s) list.get(i2)).f5718d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    s sVar = (s) list.get(i3);
                    long j2 = sVar.a;
                    boolean z2 = sVar.f5718d;
                    long j3 = sVar.f5716b;
                    long j4 = sVar.f5717c;
                    arrayList.add(new s(j2, j3, j4, false, sVar.f5719e, j3, j4, z2, z2, 1, 0L));
                }
                i iVar2 = new i(arrayList, null);
                this.f5684z = iVar2;
                J0(iVar2, j.f5706h);
                J0(iVar2, j.f5707i);
                J0(iVar2, j.f5708j);
                this.f5678C = null;
                return;
            }
        }
    }
}
