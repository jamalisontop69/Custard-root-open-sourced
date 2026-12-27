package C;

import C0.C0038b;
import C0.C0040d;
import C0.C0041e;
import C0.C0043g;
import J.C0114d;
import J.C0135n0;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import android.view.ActionMode;
import java.util.ArrayList;
import java.util.List;
import p006c0.C0316s;
import p055u0.C0593h;
import p055u0.C0598j0;
import p055u0.InterfaceC0588e0;
import p055u0.J0;
import p055u0.K0;
import p066y.r0;
import p066y.s0;

/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public final s0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I0.t f325b = p066y.O.f7536c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E1.c f326c = G.f281l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p066y.T f327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0135n0 f328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC0588e0 f330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J0 f331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p025j0.a f332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p000a0.p f333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0135n0 f334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0135n0 f335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f338o;
    public final C0135n0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0135n0 f339q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f340r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public I0.z f341s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public T f342t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final V f343u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A.F f344v;

    public Y(s0 s0Var) {
        this.a = s0Var;
        I0.z zVar = new I0.z((String) null, 0L, 7);
        J.Z z2 = J.Z.f1892m;
        this.f328e = C0114d.M(zVar, z2);
        this.f329f = I0.H.a;
        Boolean bool = Boolean.TRUE;
        this.f334k = C0114d.M(bool, z2);
        this.f335l = C0114d.M(bool, z2);
        this.f336m = 0L;
        this.f338o = 0L;
        this.p = C0114d.M(null, z2);
        this.f339q = C0114d.M(null, z2);
        this.f340r = -1;
        this.f341s = new I0.z((String) null, 0L, 7);
        int i2 = 1;
        this.f343u = new V(this, i2);
        this.f344v = new A.F(this, i2);
    }

    public static final void a(Y y2, p003b0.c cVar) {
        y2.f339q.setValue(cVar);
    }

    public static final void b(Y y2, p066y.G g2) {
        y2.p.setValue(g2);
    }

    public static final long c(Y y2, I0.z zVar, long j2, boolean z2, boolean z3, r rVar, boolean z4) {
        r0 r0VarD;
        C0028q c0028q;
        boolean z5;
        boolean z6;
        p025j0.a aVar;
        int i2;
        p066y.T t2 = y2.f327d;
        if (t2 == null || (r0VarD = t2.d()) == null) {
            return C0.J.f523b;
        }
        I0.t tVar = y2.f325b;
        long j3 = zVar.f1717b;
        int i3 = C0.J.f524c;
        int iA = tVar.a((int) (j3 >> 32));
        I0.t tVar2 = y2.f325b;
        long j4 = zVar.f1717b;
        long jC = H1.a.c(iA, tVar2.a((int) (j4 & 4294967295L)));
        int iB = r0VarD.b(j2, false);
        int i4 = (z3 || z2) ? iB : (int) (jC >> 32);
        int i5 = (!z3 || z2) ? iB : (int) (jC & 4294967295L);
        T t3 = y2.f342t;
        int i6 = -1;
        if (!z2 && t3 != null && (i2 = y2.f340r) != -1) {
            i6 = i2;
        }
        C0.H h2 = r0VarD.a;
        if (z2) {
            c0028q = null;
        } else {
            int i7 = (int) (jC >> 32);
            int i8 = (int) (jC & 4294967295L);
            c0028q = new C0028q(new C0027p(p031l0.c.F(h2, i7), i7, 1L), new C0027p(p031l0.c.F(h2, i8), i8, 1L), C0.J.f(jC));
        }
        T t4 = new T(z3, c0028q, new C0026o(i4, i5, i6, h2));
        if (c0028q != null && t3 != null && z3 == t3.f310b) {
            C0026o c0026o = (C0026o) t3.f312d;
            c0026o.getClass();
            if (i4 == c0026o.f407b && i5 == c0026o.f408c) {
                return j4;
            }
        }
        y2.f342t = t4;
        y2.f340r = iB;
        C0028q c0028qC = rVar.c(t4);
        long jC2 = H1.a.c(y2.f325b.b(c0028qC.a.f411b), y2.f325b.b(c0028qC.f413b.f411b));
        if (C0.J.a(jC2, j4)) {
            return j4;
        }
        boolean z7 = C0.J.f(jC2) != C0.J.f(j4) && C0.J.a(H1.a.c((int) (4294967295L & jC2), (int) (jC2 >> 32)), j4);
        boolean z8 = C0.J.b(jC2) && C0.J.b(j4);
        C0043g c0043g = zVar.a;
        if (z4 && c0043g.a.length() > 0 && !z7 && !z8 && (aVar = y2.f332i) != null) {
            ((p025j0.b) aVar).a();
        }
        y2.f326c.k(e(c0043g, jC2));
        if (!z4) {
            y2.u(!C0.J.b(jC2));
        }
        p066y.T t5 = y2.f327d;
        if (t5 != null) {
            t5.f7565q.setValue(Boolean.valueOf(z4));
        }
        p066y.T t6 = y2.f327d;
        if (t6 != null) {
            t6.f7562m.setValue(Boolean.valueOf(!C0.J.b(jC2) && p031l0.c.I(y2, true)));
        }
        p066y.T t7 = y2.f327d;
        if (t7 == null) {
            z5 = false;
        } else {
            if (C0.J.b(jC2)) {
                z5 = false;
            } else {
                z5 = false;
                if (p031l0.c.I(y2, false)) {
                    z6 = true;
                }
                t7.f7563n.setValue(Boolean.valueOf(z6));
            }
            z6 = z5;
            t7.f7563n.setValue(Boolean.valueOf(z6));
        }
        p066y.T t8 = y2.f327d;
        if (t8 != null) {
            t8.f7564o.setValue(Boolean.valueOf((C0.J.b(jC2) && p031l0.c.I(y2, true)) ? true : z5));
        }
        return jC2;
    }

    public static I0.z e(C0043g c0043g, long j2) {
        return new I0.z(c0043g, j2, (C0.J) null);
    }

    public final void d(boolean z2) {
        if (C0.J.b(l().f1717b)) {
            return;
        }
        InterfaceC0588e0 interfaceC0588e0 = this.f330g;
        if (interfaceC0588e0 != null) {
            ((C0593h) interfaceC0588e0).a(H1.a.B(l()));
        }
        if (z2) {
            int iD = C0.J.d(l().f1717b);
            this.f326c.k(e(l().a, H1.a.c(iD, iD)));
            r(p066y.H.f7523h);
        }
    }

    public final void f() {
        if (C0.J.b(l().f1717b)) {
            return;
        }
        InterfaceC0588e0 interfaceC0588e0 = this.f330g;
        if (interfaceC0588e0 != null) {
            ((C0593h) interfaceC0588e0).a(H1.a.B(l()));
        }
        C0043g c0043gE = H1.a.E(l(), l().a.a.length());
        C0043g c0043gD = H1.a.D(l(), l().a.a.length());
        C0040d c0040d = new C0040d(c0043gE);
        c0040d.b(c0043gD);
        C0043g c0043gC = c0040d.c();
        int iE = C0.J.e(l().f1717b);
        this.f326c.k(e(c0043gC, H1.a.c(iE, iE)));
        r(p066y.H.f7523h);
        s0 s0Var = this.a;
        if (s0Var != null) {
            s0Var.f7807f = true;
        }
    }

    public final void g(p003b0.c cVar) {
        if (!C0.J.b(l().f1717b)) {
            p066y.T t2 = this.f327d;
            r0 r0VarD = t2 != null ? t2.d() : null;
            int iD = (cVar == null || r0VarD == null) ? C0.J.d(l().f1717b) : this.f325b.b(r0VarD.b(cVar.a, true));
            this.f326c.k(I0.z.a(l(), null, H1.a.c(iD, iD), 5));
        }
        r((cVar == null || l().a.a.length() <= 0) ? p066y.H.f7523h : p066y.H.f7525j);
        u(false);
    }

    public final void h(boolean z2) {
        p000a0.p pVar;
        p066y.T t2 = this.f327d;
        if (t2 != null && !t2.b() && (pVar = this.f333j) != null) {
            pVar.a(p000a0.i.f3947m);
        }
        this.f341s = l();
        u(z2);
        r(p066y.H.f7524i);
    }

    public final p003b0.c i() {
        return (p003b0.c) this.f339q.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.f335l.getValue()).booleanValue();
    }

    public final long k(boolean z2) {
        r0 r0VarD;
        C0.H h2;
        long j2;
        p066y.a0 a0Var;
        p066y.T t2 = this.f327d;
        if (t2 == null || (r0VarD = t2.d()) == null || (h2 = r0VarD.a) == null) {
            return 9205357640488583168L;
        }
        p066y.T t3 = this.f327d;
        C0043g c0043g = (t3 == null || (a0Var = t3.a) == null) ? null : a0Var.a;
        if (c0043g == null) {
            return 9205357640488583168L;
        }
        if (!F1.j.a(c0043g.a, h2.a.a.a)) {
            return 9205357640488583168L;
        }
        I0.z zVarL = l();
        if (z2) {
            long j3 = zVarL.f1717b;
            int i2 = C0.J.f524c;
            j2 = j3 >> 32;
        } else {
            long j4 = zVarL.f1717b;
            int i3 = C0.J.f524c;
            j2 = j4 & 4294967295L;
        }
        int iA = this.f325b.a((int) j2);
        boolean zF = C0.J.f(l().f1717b);
        int iE = h2.e(iA);
        C0.o oVar = h2.f515b;
        if (iE >= oVar.f566f) {
            return 9205357640488583168L;
        }
        boolean z3 = h2.a(((!z2 || zF) && (z2 || !zF)) ? Math.max(iA + (-1), 0) : iA) == h2.i(iA);
        oVar.j(iA);
        int length = ((C0043g) oVar.a.f571b).a.length();
        ArrayList arrayList = oVar.f568h;
        C0.r rVar = (C0.r) arrayList.get(iA == length ? p053t1.m.Z(arrayList) : K1.j.y(arrayList, iA));
        C0038b c0038b = rVar.a;
        int iB = rVar.b(iA);
        D0.B b2 = c0038b.f532d;
        float fH = z3 ? b2.h(iB, false) : b2.i(iB, false);
        long j5 = h2.f516c;
        return S1.b.v(K1.j.s(fH, 0.0f, (int) (j5 >> 32)), K1.j.s(oVar.b(iE), 0.0f, (int) (j5 & 4294967295L)));
    }

    public final I0.z l() {
        return (I0.z) this.f328e.getValue();
    }

    public final void m() {
        J0 j2 = this.f331h;
        if ((j2 != null ? ((p055u0.U) j2).f7188d : 0) != 1 || j2 == null) {
            return;
        }
        p055u0.U u2 = (p055u0.U) j2;
        u2.f7188d = 2;
        ActionMode actionMode = u2.f7186b;
        if (actionMode != null) {
            actionMode.finish();
        }
        u2.f7186b = null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    public final void n() {
        int i2;
        byte b2 = 2;
        int i3 = 0;
        InterfaceC0588e0 interfaceC0588e0 = this.f330g;
        if (interfaceC0588e0 != null) {
            ClipData primaryClip = ((C0593h) interfaceC0588e0).a.getPrimaryClip();
            C0043g c0043g = null;
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                c0043g = null;
            } else {
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null) {
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        F1.j.e(annotationArr, "<this>");
                        int length = annotationArr.length - 1;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i4];
                                if (F1.j.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    C0598j0 c0598j0 = new C0598j0();
                                    Parcel parcelObtain = Parcel.obtain();
                                    c0598j0.a = parcelObtain;
                                    byte[] bArrDecode = Base64.decode(value, i3);
                                    parcelObtain.unmarshall(bArrDecode, i3, bArrDecode.length);
                                    parcelObtain.setDataPosition(i3);
                                    long j2 = C0316s.f4449g;
                                    long j3 = j2;
                                    long jA = O0.m.f2392c;
                                    long jA2 = jA;
                                    H0.l lVar = null;
                                    H0.j jVar = null;
                                    H0.k kVar = null;
                                    String string = null;
                                    N0.a aVar = null;
                                    N0.n nVar = null;
                                    N0.j jVar2 = null;
                                    p006c0.M m2 = null;
                                    while (true) {
                                        Parcel parcel = c0598j0.a;
                                        if (parcel.dataAvail() > 1) {
                                            byte b3 = parcel.readByte();
                                            if (b3 == 1) {
                                                if (parcel.dataAvail() >= 8) {
                                                    j2 = parcel.readLong();
                                                    int i5 = C0316s.f4450h;
                                                }
                                            } else if (b3 != b2) {
                                                int i6 = 3;
                                                if (b3 == 3) {
                                                    if (parcel.dataAvail() < 4) {
                                                        i2 = 0;
                                                        break;
                                                    } else {
                                                        lVar = new H0.l(parcel.readInt());
                                                        i3 = 0;
                                                    }
                                                } else if (b3 == 4) {
                                                    if (parcel.dataAvail() < 1) {
                                                        i2 = 0;
                                                        break;
                                                    }
                                                    byte b4 = parcel.readByte();
                                                    jVar = new H0.j((b4 != 0 && b4 == 1) ? 1 : 0);
                                                    b2 = 2;
                                                    i3 = 0;
                                                } else if (b3 != 5) {
                                                    if (b3 == 6) {
                                                        string = parcel.readString();
                                                    } else if (b3 == 7) {
                                                        if (parcel.dataAvail() < 5) {
                                                            i2 = 0;
                                                            break;
                                                        }
                                                        jA2 = c0598j0.a();
                                                    } else if (b3 != 8) {
                                                        if (b3 != 9) {
                                                            if (b3 != 10) {
                                                                if (b3 != 11) {
                                                                    i2 = 0;
                                                                    if (b3 == 12) {
                                                                        if (parcel.dataAvail() < 20) {
                                                                            break;
                                                                        }
                                                                        long j4 = parcel.readLong();
                                                                        int i7 = C0316s.f4450h;
                                                                        m2 = new p006c0.M(j4, S1.b.v(parcel.readFloat(), parcel.readFloat()), parcel.readFloat());
                                                                    }
                                                                } else if (parcel.dataAvail() >= 4) {
                                                                    int i8 = parcel.readInt();
                                                                    boolean z2 = (i8 & 2) != 0;
                                                                    boolean z3 = (i8 & 1) != 0;
                                                                    N0.j jVar3 = N0.j.f2331d;
                                                                    N0.j jVar4 = N0.j.f2330c;
                                                                    if (z2 && z3) {
                                                                        List listA0 = p053t1.m.a0(jVar3, jVar4);
                                                                        i2 = 0;
                                                                        Integer numValueOf = 0;
                                                                        int size = listA0.size();
                                                                        for (int i9 = 0; i9 < size; i9++) {
                                                                            numValueOf = Integer.valueOf(numValueOf.intValue() | ((N0.j) listA0.get(i9)).a);
                                                                        }
                                                                        jVar2 = new N0.j(numValueOf.intValue());
                                                                    } else {
                                                                        i2 = 0;
                                                                        if (z2) {
                                                                            jVar2 = jVar3;
                                                                        } else {
                                                                            if (!z3) {
                                                                                jVar4 = N0.j.f2329b;
                                                                            }
                                                                            jVar2 = jVar4;
                                                                        }
                                                                    }
                                                                }
                                                                i3 = i2;
                                                                b2 = 2;
                                                            } else if (parcel.dataAvail() >= 8) {
                                                                j3 = parcel.readLong();
                                                                int i10 = C0316s.f4450h;
                                                            }
                                                            i2 = 0;
                                                            break;
                                                        }
                                                        if (parcel.dataAvail() < 8) {
                                                            i2 = 0;
                                                            break;
                                                        }
                                                        nVar = new N0.n(parcel.readFloat(), parcel.readFloat());
                                                    } else {
                                                        if (parcel.dataAvail() < 4) {
                                                            i2 = 0;
                                                            break;
                                                        }
                                                        aVar = new N0.a(parcel.readFloat());
                                                    }
                                                    b2 = 2;
                                                    i3 = 0;
                                                } else {
                                                    if (parcel.dataAvail() < 1) {
                                                        i2 = 0;
                                                        break;
                                                    }
                                                    byte b5 = parcel.readByte();
                                                    if (b5 == 0) {
                                                        i6 = 0;
                                                    } else if (b5 == 1) {
                                                        i6 = 1;
                                                    } else if (b5 != 3) {
                                                        if (b5 == 2) {
                                                            i6 = 2;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                    }
                                                    kVar = new H0.k(i6);
                                                    b2 = 2;
                                                    i3 = 0;
                                                }
                                            } else if (parcel.dataAvail() < 5) {
                                                i2 = 0;
                                                break;
                                            } else {
                                                jA = c0598j0.a();
                                                i3 = 0;
                                            }
                                        }
                                        i2 = i3;
                                        break;
                                    }
                                    arrayList.add(new C0041e(spanStart, spanEnd, new C0.D(j2, jA, lVar, jVar, kVar, null, string, jA2, aVar, nVar, null, j3, jVar2, m2, 49152)));
                                } else {
                                    i2 = i3;
                                }
                                if (i4 == length) {
                                    break;
                                }
                                i4++;
                                i3 = i2;
                                b2 = 2;
                            }
                        }
                        c0043g = new C0043g(text.toString(), arrayList, 4);
                    } else {
                        c0043g = new C0043g(text.toString(), null, 6);
                    }
                }
            }
            if (c0043g == null) {
                return;
            }
            C0040d c0040d = new C0040d(H1.a.E(l(), l().a.a.length()));
            c0040d.b(c0043g);
            C0043g c0043gC = c0040d.c();
            C0043g c0043gD = H1.a.D(l(), l().a.a.length());
            C0040d c0040d2 = new C0040d(c0043gC);
            c0040d2.b(c0043gD);
            C0043g c0043gC2 = c0040d2.c();
            int length2 = c0043g.a.length() + C0.J.e(l().f1717b);
            this.f326c.k(e(c0043gC2, H1.a.c(length2, length2)));
            r(p066y.H.f7523h);
            s0 s0Var = this.a;
            if (s0Var != null) {
                s0Var.f7807f = true;
            }
        }
    }

    public final void o() {
        I0.z zVarE = e(l().a, H1.a.c(0, l().a.a.length()));
        this.f326c.k(zVarE);
        this.f341s = I0.z.a(this.f341s, null, zVarE.f1717b, 5);
        h(true);
    }

    public final void p(boolean z2) {
        this.f334k.setValue(Boolean.valueOf(z2));
    }

    public final void q(boolean z2) {
        this.f335l.setValue(Boolean.valueOf(z2));
    }

    public final void r(p066y.H h2) {
        p066y.T t2 = this.f327d;
        if (t2 != null) {
            if (t2.a() == h2) {
                t2 = null;
            }
            if (t2 != null) {
                t2.f7560k.setValue(h2);
            }
        }
    }

    public final void s(I0.z zVar) {
        this.f328e.setValue(zVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    public final void t() {
        X x2;
        p003b0.d dVar;
        float fE;
        p046r0.r rVarC;
        C0.H h2;
        p046r0.r rVarC2;
        C0.H h3;
        p046r0.r rVarC3;
        p046r0.r rVarC4;
        InterfaceC0588e0 interfaceC0588e0;
        if (j()) {
            p066y.T t2 = this.f327d;
            if (t2 == null || ((Boolean) t2.f7565q.getValue()).booleanValue()) {
                X x3 = !C0.J.b(l().f1717b) ? new X(this, 0) : null;
                boolean zB = C0.J.b(l().f1717b);
                C0135n0 c0135n0 = this.f334k;
                X x4 = (zB || !((Boolean) c0135n0.getValue()).booleanValue()) ? null : new X(this, 1);
                if (!((Boolean) c0135n0.getValue()).booleanValue() || (interfaceC0588e0 = this.f330g) == null) {
                    x2 = null;
                } else {
                    ClipDescription primaryClipDescription = ((C0593h) interfaceC0588e0).a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        x2 = new X(this, 2);
                    } else {
                        x2 = null;
                    }
                }
                X x5 = C0.J.c(l().f1717b) != l().a.a.length() ? new X(this, 3) : null;
                J0 j2 = this.f331h;
                if (j2 != null) {
                    p066y.T t3 = this.f327d;
                    if (t3 == null) {
                        x5 = x5;
                        dVar = p003b0.d.f4365e;
                    } else {
                        p066y.T t4 = t3.p ^ true ? t3 : null;
                        if (t4 != null) {
                            int iA = this.f325b.a((int) (l().f1717b >> 32));
                            int iA2 = this.f325b.a((int) (l().f1717b & 4294967295L));
                            p066y.T t5 = this.f327d;
                            long jM = 0;
                            long jM2 = (t5 == null || (rVarC4 = t5.c()) == null) ? 0L : rVarC4.m(k(true));
                            p066y.T t6 = this.f327d;
                            if (t6 != null && (rVarC3 = t6.c()) != null) {
                                jM = rVarC3.m(k(false));
                            }
                            p066y.T t7 = this.f327d;
                            float fE2 = 0.0f;
                            if (t7 == null || (rVarC2 = t7.c()) == null) {
                                x5 = x5;
                                fE = 0.0f;
                            } else {
                                r0 r0VarD = t4.d();
                                fE = p003b0.c.e(rVarC2.m(S1.b.v(0.0f, (r0VarD == null || (h3 = r0VarD.a) == null) ? 0.0f : h3.c(iA).f4366b)));
                            }
                            p066y.T t8 = this.f327d;
                            if (t8 != null && (rVarC = t8.c()) != null) {
                                r0 r0VarD2 = t4.d();
                                fE2 = p003b0.c.e(rVarC.m(S1.b.v(0.0f, (r0VarD2 == null || (h2 = r0VarD2.a) == null) ? 0.0f : h2.c(iA2).f4366b)));
                            }
                            dVar = new p003b0.d(Math.min(p003b0.c.d(jM2), p003b0.c.d(jM)), Math.min(fE, fE2), Math.max(p003b0.c.d(jM2), p003b0.c.d(jM)), (t4.a.f7619g.g() * 25) + Math.max(p003b0.c.e(jM2), p003b0.c.e(jM)));
                        } else {
                            x5 = x5;
                            dVar = p003b0.d.f4365e;
                        }
                    }
                    p055u0.U u2 = (p055u0.U) j2;
                    p061w0.b bVar = u2.f7187c;
                    bVar.f7474b = dVar;
                    bVar.f7475c = x3;
                    bVar.f7477e = x4;
                    bVar.f7476d = x2;
                    bVar.f7478f = x5;
                    ActionMode actionMode = u2.f7186b;
                    if (actionMode != null) {
                        actionMode.invalidate();
                    } else {
                        u2.f7188d = 1;
                        u2.f7186b = K0.a.b(u2.a, new p061w0.a(bVar), 1);
                    }
                }
            }
        }
    }

    public final void u(boolean z2) {
        p066y.T t2 = this.f327d;
        if (t2 != null) {
            t2.f7561l.setValue(Boolean.valueOf(z2));
        }
        if (z2) {
            t();
        } else {
            m();
        }
    }
}
