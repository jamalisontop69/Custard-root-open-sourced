package p051t;

import A.F;
import A.I;
import A.z;
import E1.c;
import E1.e;
import G.C0078i0;
import I0.n;
import J.C0114d;
import J.C0135n0;
import J.InterfaceC0119f0;
import J.Z;
import K1.j;
import S1.b;
import T.g;
import T.r;
import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import java.util.List;
import p033m.a0;
import p037n0.h;
import p039o.C0461q;
import p039o.InterfaceC0456n0;
import p039o.N;
import p048s.C0528a;
import p048s.q;
import p048s.s;
import p050s1.f;
import p050s1.m;
import p052t0.D;
import p053t1.l;
import p054u.C0558d;
import p054u.C0561g;
import p054u.G;
import p054u.J;
import p054u.U;
import p054u.W;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InterfaceC0456n0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final z f6616t = j.L(u.f6607i, m.f6556k);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f6617b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6620e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f6623h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J f6628m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0135n0 f6632r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0135n0 f6633s;
    public final C0528a a = new C0528a(2, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0135n0 f6618c = C0114d.M(y.a, Z.f1889j);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p044q.j f6619d = new p044q.j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0461q f6621f = new C0461q(new I(this, 27));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6622g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f6624i = new s(this, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0558d f6625j = new C0558d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f6626k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h f6627l = new h(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final F f6629n = new F(this, 27);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final G f6630o = new G();
    public final InterfaceC0119f0 p = b.C();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC0119f0 f6631q = b.C();

    public x(int i2, int i3) {
        this.f6617b = new q(i2, i3, 1);
        this.f6628m = new J(new C0078i0(i2, 4, this));
        Boolean bool = Boolean.FALSE;
        Z z2 = Z.f1892m;
        this.f6632r = C0114d.M(bool, z2);
        this.f6633s = C0114d.M(bool, z2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean a() {
        return ((Boolean) this.f6632r.getValue()).booleanValue();
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean b() {
        return this.f6621f.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p039o.InterfaceC0456n0
    public final Object c(a0 a0Var, e eVar, d dVar) {
        v vVar;
        if (dVar instanceof v) {
            vVar = (v) dVar;
            int i2 = vVar.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vVar.p = i2 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, dVar);
            }
        } else {
            vVar = new v(this, dVar);
        }
        Object obj = vVar.f6611n;
        p065x1.a aVar = p065x1.a.f7495h;
        int i3 = vVar.p;
        if (i3 != 0) {
            if (i3 == 1) {
                eVar = vVar.f6610m;
                a0Var = vVar.f6609l;
                this = vVar.f6608k;
                S0.h.R(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return m.a;
        }
        S0.h.R(obj);
        vVar.f6608k = this;
        vVar.f6609l = a0Var;
        vVar.f6610m = eVar;
        vVar.p = 1;
        if (this.f6625j.j(vVar) == aVar) {
            return aVar;
        }
        C0461q c0461q = this.f6621f;
        vVar.f6608k = null;
        vVar.f6609l = null;
        vVar.f6610m = null;
        vVar.p = 2;
        if (c0461q.c(a0Var, eVar, vVar) == aVar) {
            return aVar;
        }
        return m.a;
    }

    @Override // p039o.InterfaceC0456n0
    public final float d(float f2) {
        return this.f6621f.d(f2);
    }

    @Override // p039o.InterfaceC0456n0
    public final boolean e() {
        return ((Boolean) this.f6633s.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    public final void f(n nVar, boolean z2) {
        Object obj;
        int i2;
        o[] oVarArr;
        int i3;
        o[] oVarArr2;
        this.f6620e -= nVar.f6561d;
        this.f6618c.setValue(nVar);
        int i4 = 0;
        p pVar = nVar.a;
        this.f6633s.setValue(Boolean.valueOf(((pVar != null ? pVar.a : 0) == 0 && nVar.f6559b == 0) ? false : true));
        this.f6632r.setValue(Boolean.valueOf(nVar.f6560c));
        q qVar = this.f6617b;
        if (z2) {
            int i5 = nVar.f6559b;
            if (i5 >= 0.0f) {
                qVar.f6445c.h(i5);
                return;
            }
            qVar.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
        }
        qVar.getClass();
        if (pVar == null || (oVarArr2 = pVar.f6589b) == null) {
            obj = null;
        } else {
            o oVar = oVarArr2.length == 0 ? null : oVarArr2[0];
            if (oVar != null) {
                obj = oVar.f6572b;
            } else {
                obj = null;
            }
        }
        qVar.f6447e = obj;
        if (qVar.f6446d || nVar.f6567j > 0) {
            qVar.f6446d = true;
            int i6 = nVar.f6559b;
            if (i6 < 0.0f) {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i6 + ')').toString());
            }
            if (pVar == null || (oVarArr = pVar.f6589b) == null) {
                i2 = 0;
            } else {
                o oVar2 = oVarArr.length != 0 ? oVarArr[0] : null;
                if (oVar2 != null) {
                    i2 = oVar2.a;
                } else {
                    i2 = 0;
                }
            }
            qVar.c(i2, i6);
        }
        if (this.f6622g) {
            C0528a c0528a = this.a;
            if (c0528a.f6348b != -1) {
                List list = nVar.f6564g;
                if (!list.isEmpty()) {
                    boolean z3 = c0528a.f6349c;
                    N n2 = N.f5872h;
                    N n3 = nVar.f6568k;
                    if (z3) {
                        o oVar3 = (o) l.p0(list);
                        i3 = (n3 == n2 ? oVar3.f6587r : oVar3.f6588s) + 1;
                    } else {
                        o oVar4 = (o) l.k0(list);
                        i3 = (n3 == n2 ? oVar4.f6587r : oVar4.f6588s) - 1;
                    }
                    if (c0528a.f6348b != i3) {
                        c0528a.f6348b = -1;
                        L.d dVar = (L.d) c0528a.f6350d;
                        int i7 = dVar.f2163j;
                        if (i7 > 0) {
                            Object[] objArr = dVar.f2161h;
                            do {
                                ((p054u.I) objArr[i4]).cancel();
                                i4++;
                            } while (i4 < i7);
                        }
                        dVar.g();
                    }
                }
            }
        }
    }

    public final n g() {
        return (n) this.f6618c.getValue();
    }

    public final void h(float f2, n nVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        Object obj;
        int i6;
        if (this.f6622g) {
            C0528a c0528a = this.a;
            c0528a.getClass();
            if (!nVar.f6564g.isEmpty()) {
                boolean z2 = f2 < 0.0f;
                N n2 = N.f5872h;
                N n3 = nVar.f6568k;
                List list = nVar.f6564g;
                if (z2) {
                    o oVar = (o) l.p0(list);
                    i2 = (n3 == n2 ? oVar.f6587r : oVar.f6588s) + 1;
                    i3 = ((o) l.p0(list)).a + 1;
                } else {
                    o oVar2 = (o) l.k0(list);
                    i2 = (n3 == n2 ? oVar2.f6587r : oVar2.f6588s) - 1;
                    i3 = ((o) l.k0(list)).a - 1;
                }
                if (i3 < 0 || i3 >= nVar.f6567j) {
                    return;
                }
                int i7 = c0528a.f6348b;
                L.d dVar = (L.d) c0528a.f6350d;
                if (i2 != i7) {
                    if (c0528a.f6349c != z2 && (i6 = dVar.f2163j) > 0) {
                        Object[] objArr = dVar.f2161h;
                        int i8 = 0;
                        do {
                            ((p054u.I) objArr[i8]).cancel();
                            i8++;
                        } while (i8 < i6);
                    }
                    c0528a.f6349c = z2;
                    c0528a.f6348b = i2;
                    dVar.g();
                    F f3 = this.f6629n;
                    f3.getClass();
                    ArrayList arrayList = new ArrayList();
                    x xVar = (x) f3.f23i;
                    g gVarC = r.c();
                    c cVarF = gVarC != null ? gVarC.f() : null;
                    g gVarD = r.d(gVarC);
                    try {
                        List list2 = (List) ((n) xVar.f6618c.getValue()).f6563f.k(Integer.valueOf(i2));
                        int i9 = 0;
                        for (int size = list2.size(); i9 < size; size = size) {
                            f fVar = (f) list2.get(i9);
                            List list3 = list2;
                            J j2 = xVar.f6628m;
                            x xVar2 = xVar;
                            int iIntValue = ((Number) fVar.f6499h).intValue();
                            long j3 = ((O0.a) fVar.f6500i).a;
                            n nVar2 = j2.f6948c;
                            if (nVar2 != null) {
                                U u2 = new U(nVar2, iIntValue, j3, j2.f6947b);
                                ((W) nVar2.f1705c).a(u2);
                                obj = u2;
                            } else {
                                obj = C0561g.a;
                            }
                            arrayList.add(obj);
                            i9++;
                            list2 = list3;
                            xVar = xVar2;
                        }
                        r.f(gVarC, gVarD, cVarF);
                        dVar.d(dVar.f2163j, arrayList);
                    } catch (Throwable th) {
                        r.f(gVarC, gVarD, cVarF);
                        throw th;
                    }
                }
                if (!z2) {
                    if (nVar.f6565h - S0.h.D((o) l.k0(list), n3) >= f2 || (i4 = dVar.f2163j) <= 0) {
                        return;
                    }
                    Object[] objArr2 = dVar.f2161h;
                    int i10 = 0;
                    do {
                        ((p054u.I) objArr2[i10]).a();
                        i10++;
                    } while (i10 < i4);
                    return;
                }
                o oVar3 = (o) l.p0(list);
                if (((S0.h.D(oVar3, n3) + ((int) (n3 == n2 ? oVar3.p & 4294967295L : oVar3.p >> 32))) + nVar.f6570m) - nVar.f6566i >= (-f2) || (i5 = dVar.f2163j) <= 0) {
                    return;
                }
                Object[] objArr3 = dVar.f2161h;
                int i11 = 0;
                do {
                    ((p054u.I) objArr3[i11]).a();
                    i11++;
                } while (i11 < i5);
            }
        }
    }
}
