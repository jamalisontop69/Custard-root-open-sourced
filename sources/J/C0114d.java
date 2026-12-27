package J;

import K.C0159a;
import M1.C0187v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: J.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114d {
    public static final C0123h0 a = new C0123h0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0123h0 f1901b = new C0123h0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0123h0 f1902c = new C0123h0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0123h0 f1903d = new C0123h0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0123h0 f1904e = new C0123h0("reference");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final D0.q f1905f = new D0.q(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f1906g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final L f1907h = new L();

    public static final long A() {
        return Thread.currentThread().getId();
    }

    public static final void B(L0 l2, C0149v c0149v) {
        int i2;
        int iC;
        int iO;
        int i3 = l2.f1842t;
        int i4 = l2.f1843u;
        while (i3 < i4) {
            Object objY = l2.y(i3);
            if (objY instanceof InterfaceC0128k) {
                c0149v.h((InterfaceC0128k) objY, l2.o() - l2.H(l2.f1825b, l2.p(i3)), -1, -1);
            }
            int iH = l2.H(l2.f1825b, l2.p(i3));
            int i5 = i3 + 1;
            int iF = l2.f(l2.f1825b, l2.p(i5));
            int i6 = iH;
            while (i6 < iF) {
                int i7 = i6 - iH;
                Object obj = l2.f1826c[l2.g(i6)];
                boolean z2 = obj instanceof F0;
                Z z3 = C0132m.a;
                if (z2) {
                    F0 f2 = (F0) obj;
                    E0 e2 = f2.a;
                    if (e2 instanceof C0134n) {
                        i2 = i4;
                    } else {
                        int iG = l2.g(l2.I(i3, i7));
                        Object[] objArr = l2.f1826c;
                        i2 = i4;
                        Object obj2 = objArr[iG];
                        objArr[iG] = z3;
                        if (obj != obj2) {
                            w("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = l2.o() - i7;
                        C0112c c0112c = f2.f1780b;
                        if (c0112c == null || !c0112c.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = l2.c(c0112c);
                            iO = l2.o() - l2.f(l2.f1825b, l2.p(l2.q(iC) + iC));
                        }
                        c0149v.h(e2, iO2, iC, iO);
                    }
                } else {
                    i2 = i4;
                    if (obj instanceof C0152w0) {
                        int iG2 = l2.g(l2.I(i3, i7));
                        Object[] objArr2 = l2.f1826c;
                        Object obj3 = objArr2[iG2];
                        objArr2[iG2] = z3;
                        if (obj != obj3) {
                            w("Slot table is out of sync");
                            throw null;
                        }
                        ((C0152w0) obj).d();
                    } else {
                        continue;
                    }
                }
                i6++;
                i4 = i2;
            }
            i3 = i5;
        }
    }

    public static final L.d C() {
        I0.n nVar = R0.f1859b;
        L.d dVar = (L.d) nVar.c();
        if (dVar != null) {
            return dVar;
        }
        L.d dVar2 = new L.d(new C0138p[0]);
        nVar.l(dVar2);
        return dVar2;
    }

    public static final I D(E1.a aVar) {
        I0.n nVar = R0.a;
        return new I(aVar, null);
    }

    public static final I E(E1.a aVar, Q0 q0) {
        I0.n nVar = R0.a;
        return new I(aVar, q0);
    }

    public static final int F(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iF = F1.j.f(((S) list.get(i4)).f1860b, i2);
            if (iF < 0) {
                i3 = i4 + 1;
            } else {
                if (iF <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final InterfaceC0109a0 G(p062w1.i iVar) {
        InterfaceC0109a0 interfaceC0109a0 = (InterfaceC0109a0) iVar.n(Z.f1888i);
        if (interfaceC0109a0 != null) {
            return interfaceC0109a0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static final void H() {
        throw new IllegalStateException("Invalid applier".toString());
    }

    public static final void I(r rVar, E1.e eVar) {
        F1.j.c(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        F1.x.d(2, eVar);
        eVar.i(rVar, 1);
    }

    public static List J(L0 l2, int i2, L0 l3, boolean z2, boolean z3, boolean z4) {
        List list;
        boolean zD;
        int i3;
        int iQ = l2.q(i2);
        int i4 = i2 + iQ;
        int iF = l2.f(l2.f1825b, l2.p(i2));
        int iF2 = l2.f(l2.f1825b, l2.p(i4));
        int i5 = iF2 - iF;
        boolean z5 = i2 >= 0 && (l2.f1825b[(l2.p(i2) * 5) + 1] & 201326592) != 0;
        l3.s(iQ);
        l3.t(i5, l3.f1842t);
        if (l2.f1830g < i4) {
            l2.w(i4);
        }
        if (l2.f1834k < iF2) {
            l2.x(iF2, i4);
        }
        int[] iArr = l3.f1825b;
        int i6 = l3.f1842t;
        int i7 = i6 * 5;
        p053t1.k.V(l2.f1825b, iArr, i7, i2 * 5, i4 * 5);
        Object[] objArr = l3.f1826c;
        int i8 = l3.f1832i;
        p053t1.k.W(l2.f1826c, objArr, i8, iF, iF2);
        int i9 = l3.f1844v;
        iArr[i7 + 2] = i9;
        int i10 = i6 - i2;
        int i11 = i6 + iQ;
        int iF3 = i8 - l3.f(iArr, i6);
        int i12 = l3.f1836m;
        int i13 = l3.f1835l;
        int length = objArr.length;
        boolean z6 = z5;
        int i14 = i12;
        int i15 = i6;
        while (i15 < i11) {
            if (i15 != i6) {
                int i16 = (i15 * 5) + 2;
                iArr[i16] = iArr[i16] + i10;
            }
            int i17 = i11;
            iArr[(i15 * 5) + 4] = L0.h(l3.f(iArr, i15) + iF3, i14 < i15 ? 0 : l3.f1834k, i13, length);
            if (i15 == i14) {
                i14++;
            }
            i15++;
            i6 = i6;
            i11 = i17;
        }
        int i18 = i6;
        int i19 = i11;
        l3.f1836m = i14;
        int iN = n(l2.f1827d, i2, l2.n());
        int iN2 = n(l2.f1827d, i4, l2.n());
        if (iN < iN2) {
            ArrayList arrayList = l2.f1827d;
            ArrayList arrayList2 = new ArrayList(iN2 - iN);
            for (int i20 = iN; i20 < iN2; i20++) {
                C0112c c0112c = (C0112c) arrayList.get(i20);
                c0112c.a += i10;
                arrayList2.add(c0112c);
            }
            l3.f1827d.addAll(n(l3.f1827d, l3.f1842t, l3.n()), arrayList2);
            arrayList.subList(iN, iN2).clear();
            list = arrayList2;
        } else {
            list = p053t1.t.f6911h;
        }
        if (!list.isEmpty()) {
            HashMap map = l2.f1828e;
            HashMap map2 = l3.f1828e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i21 = 0; i21 < size; i21++) {
                }
            }
        }
        int i22 = l3.f1844v;
        l3.J(i9);
        int iZ = l2.z(l2.f1825b, i2);
        if (!z4) {
            i3 = 1;
            zD = false;
        } else if (z2) {
            boolean z7 = iZ >= 0;
            if (z7) {
                l2.K();
                l2.a(iZ - l2.f1842t);
                l2.K();
            }
            l2.a(i2 - l2.f1842t);
            boolean zC = l2.C();
            if (z7) {
                l2.G();
                l2.i();
                l2.G();
                l2.i();
            }
            zD = zC;
            i3 = 1;
        } else {
            zD = l2.D(i2, iQ);
            i3 = 1;
            l2.E(iF, i5, i2 - 1);
        }
        if (!(!zD)) {
            w("Unexpectedly removed anchors");
            throw null;
        }
        l3.f1838o += m(iArr, i18) ? i3 : o(iArr, i18);
        if (z3) {
            l3.f1842t = i19;
            l3.f1832i = i8 + i5;
        }
        if (z6) {
            l3.P(i9);
        }
        return list;
    }

    public static final C0127j0 K(float f2) {
        int i2 = AbstractC0110b.f1898b;
        return new C0127j0(f2);
    }

    public static final C0129k0 L(int i2) {
        int i3 = AbstractC0110b.f1898b;
        return new C0129k0(i2);
    }

    public static final C0135n0 M(Object obj, Q0 q0) {
        int i2 = AbstractC0110b.f1898b;
        return new C0135n0(obj, q0);
    }

    public static final Object N(InterfaceC0142r0 interfaceC0142r0, AbstractC0146t0 abstractC0146t0) {
        F1.j.c(abstractC0146t0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        R.d dVar = (R.d) interfaceC0142r0;
        Object objB = dVar.get(abstractC0146t0);
        if (objB == null) {
            objB = abstractC0146t0.b();
        }
        return ((Z0) objB).a(dVar);
    }

    public static final C0136o O(r rVar) {
        rVar.S(206, f1904e);
        if (rVar.f1963O) {
            L0.u(rVar.f1956H);
        }
        Object objC = rVar.C();
        C0134n c0134n = objC instanceof C0134n ? (C0134n) objC : null;
        if (c0134n == null) {
            int i2 = rVar.f1964P;
            boolean z2 = rVar.p;
            boolean z3 = rVar.f1952B;
            C0151w c0151w = rVar.f1970g;
            if (!(c0151w instanceof C0151w)) {
                c0151w = null;
            }
            c0134n = new C0134n(new C0136o(rVar, i2, z2, z3, c0151w != null ? c0151w.f2025y : null));
            rVar.f0(c0134n);
        }
        InterfaceC0142r0 interfaceC0142r0N = rVar.n();
        C0136o c0136o = c0134n.f1924h;
        c0136o.f1931f.setValue(interfaceC0142r0N);
        rVar.r(false);
        return c0136o;
    }

    public static final InterfaceC0119f0 P(Object obj, r rVar) {
        Object objK = rVar.K();
        if (objK == C0132m.a) {
            objK = M(obj, Z.f1892m);
            rVar.e0(objK);
        }
        InterfaceC0119f0 interfaceC0119f0 = (InterfaceC0119f0) objK;
        interfaceC0119f0.setValue(obj);
        return interfaceC0119f0;
    }

    public static final void Q(L0 l2, C0149v c0149v) {
        int iO;
        int[] iArr = l2.f1825b;
        int i2 = l2.f1842t;
        int iF = l2.f(iArr, l2.p(l2.q(i2) + i2));
        for (int iF2 = l2.f(l2.f1825b, l2.p(l2.f1842t)); iF2 < iF; iF2++) {
            Object obj = l2.f1826c[l2.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC0128k) {
                int iO2 = l2.o() - iF2;
                InterfaceC0128k interfaceC0128k = (InterfaceC0128k) obj;
                p021i.B b2 = (p021i.B) c0149v.f2001g;
                if (b2 == null) {
                    int i3 = p021i.G.a;
                    b2 = new p021i.B();
                    c0149v.f2001g = b2;
                }
                b2.f4886b[b2.d(interfaceC0128k)] = interfaceC0128k;
                c0149v.h(interfaceC0128k, iO2, -1, -1);
            }
            if (obj instanceof F0) {
                int iO3 = l2.o() - iF2;
                F0 f2 = (F0) obj;
                C0112c c0112c = f2.f1780b;
                if (c0112c == null || !c0112c.a()) {
                    iO = -1;
                } else {
                    iC = l2.c(c0112c);
                    iO = l2.o() - l2.f(l2.f1825b, l2.p(l2.q(iC) + iC));
                }
                c0149v.h(f2.a, iO3, iC, iO);
            }
            if (obj instanceof C0152w0) {
                ((C0152w0) obj).d();
            }
        }
        l2.C();
    }

    public static final void R(boolean z2) {
        if (z2) {
            return;
        }
        w("Check failed");
        throw null;
    }

    public static final int S(ArrayList arrayList, int i2, int i3) {
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int i6 = ((C0112c) arrayList.get(i5)).a;
            if (i6 < 0) {
                i6 += i3;
            }
            int iF = F1.j.f(i6, i2);
            if (iF < 0) {
                i4 = i5 + 1;
            } else {
                if (iF <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void T(E1.e eVar, r rVar, Object obj) {
        if (rVar.f1963O || !F1.j.a(rVar.K(), obj)) {
            rVar.e0(obj);
            rVar.c(obj, eVar);
        }
    }

    public static final void U(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void V(String str) {
        throw new IllegalStateException(str);
    }

    public static final int W(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & (-920350135)) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }

    public static final R.d X(C0148u0[] c0148u0Arr, InterfaceC0142r0 interfaceC0142r0, InterfaceC0142r0 interfaceC0142r1) {
        R.c cVar = new R.c(R.d.f2603k);
        for (C0148u0 c0148u0 : c0148u0Arr) {
            AbstractC0146t0 abstractC0146t0 = c0148u0.a;
            F1.j.c(abstractC0146t0, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            if (c0148u0.f1995f || !((R.d) interfaceC0142r0).containsKey(abstractC0146t0)) {
                cVar.put(abstractC0146t0, abstractC0146t0.c(c0148u0, (Z0) ((R.d) interfaceC0142r1).get(abstractC0146t0)));
            }
        }
        return cVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(C0148u0 c0148u0, E1.e eVar, r rVar, int i2) {
        Z0 z2;
        InterfaceC0142r0 dVar;
        boolean z3;
        InterfaceC0142r0 interfaceC0142r0;
        C0152w0 c0152w0T;
        InterfaceC0142r0 interfaceC0142r1;
        R.d dVar2;
        O.m mVarU;
        InterfaceC0142r0 dVar3;
        rVar.W(-1350970552);
        InterfaceC0142r0 interfaceC0142r0N = rVar.n();
        rVar.S(201, f1901b);
        Object objK = rVar.K();
        if (F1.j.a(objK, C0132m.a)) {
            z2 = null;
        } else {
            F1.j.c(objK, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            z2 = (Z0) objK;
        }
        AbstractC0146t0 abstractC0146t0 = c0148u0.a;
        F1.j.c(abstractC0146t0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objC = abstractC0146t0.c(c0148u0, z2);
        boolean z4 = !objC.equals(z2);
        if (z4) {
            rVar.e0(objC);
        }
        if (!rVar.f1963O) {
            I0 i3 = rVar.f1954F;
            Object objB = i3.b(i3.f1798b, i3.f1803g);
            F1.j.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0142r0 interfaceC0142r2 = (InterfaceC0142r0) objB;
            if ((!rVar.A() || z4) && (c0148u0.f1995f || !((R.d) interfaceC0142r0N).containsKey(abstractC0146t0))) {
                R.d dVar4 = (R.d) interfaceC0142r0N;
                dVar4.getClass();
                O.m mVarU2 = dVar4.f2351h.u(abstractC0146t0.hashCode(), 0, abstractC0146t0, objC);
                dVar = dVar4;
                if (mVarU2 != null) {
                    dVar = new R.d((O.n) mVarU2.f2368b, dVar4.f2352i + mVarU2.a);
                }
            } else {
                dVar = interfaceC0142r2;
            }
            interfaceC0142r1 = dVar;
            if (rVar.f1986x || interfaceC0142r2 != dVar) {
                z3 = true;
                interfaceC0142r0 = dVar;
            }
            if (z3 && !rVar.f1963O) {
                rVar.I(interfaceC0142r0);
            }
            boolean z5 = rVar.f1984v;
            Q q2 = rVar.f1985w;
            q2.b(z5 ? 1 : 0);
            rVar.f1984v = z3;
            rVar.f1958J = interfaceC0142r0;
            rVar.Q(202, 0, f1902c, interfaceC0142r0);
            eVar.i(rVar, Integer.valueOf((i2 >> 3) & 14));
            rVar.r(false);
            rVar.r(false);
            rVar.f1984v = q2.a() != 0;
            rVar.f1958J = null;
            c0152w0T = rVar.t();
            if (c0152w0T != null) {
                c0152w0T.f2029d = new G.E0(i2, 2, c0148u0, eVar);
            }
        }
        if (c0148u0.f1995f) {
            dVar2 = (R.d) interfaceC0142r0N;
            dVar2.getClass();
            mVarU = dVar2.f2351h.u(abstractC0146t0.hashCode(), 0, abstractC0146t0, objC);
            dVar3 = dVar2;
            if (mVarU != null) {
                dVar3 = new R.d((O.n) mVarU.f2368b, dVar2.f2352i + mVarU.a);
            }
        } else {
            boolean zContainsKey = ((R.d) interfaceC0142r0N).containsKey(abstractC0146t0);
            dVar3 = interfaceC0142r0N;
            if (!zContainsKey) {
                dVar2 = (R.d) interfaceC0142r0N;
                dVar2.getClass();
                mVarU = dVar2.f2351h.u(abstractC0146t0.hashCode(), 0, abstractC0146t0, objC);
                dVar3 = dVar2;
                if (mVarU != null) {
                    dVar3 = new R.d((O.n) mVarU.f2368b, dVar2.f2352i + mVarU.a);
                }
            }
        }
        rVar.f1957I = true;
        interfaceC0142r1 = dVar3;
        z3 = false;
        interfaceC0142r0 = interfaceC0142r1;
        if (z3) {
            rVar.I(interfaceC0142r0);
        }
        boolean z6 = rVar.f1984v;
        Q q4 = rVar.f1985w;
        q4.b(z6 ? 1 : 0);
        rVar.f1984v = z3;
        rVar.f1958J = interfaceC0142r0;
        rVar.Q(202, 0, f1902c, interfaceC0142r0);
        eVar.i(rVar, Integer.valueOf((i2 >> 3) & 14));
        rVar.r(false);
        rVar.r(false);
        rVar.f1984v = q4.a() != 0;
        rVar.f1958J = null;
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new G.E0(i2, 2, c0148u0, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(C0148u0[] c0148u0Arr, E1.e eVar, r rVar, int i2) {
        InterfaceC0142r0 interfaceC0142r0D0;
        boolean z2;
        C0152w0 c0152w0T;
        rVar.W(-1390796515);
        InterfaceC0142r0 interfaceC0142r0N = rVar.n();
        rVar.S(201, f1901b);
        if (rVar.f1963O) {
            interfaceC0142r0D0 = rVar.d0(interfaceC0142r0N, X(c0148u0Arr, interfaceC0142r0N, R.d.f2603k));
            rVar.f1957I = true;
        } else {
            I0 i3 = rVar.f1954F;
            Object objG = i3.g(i3.f1803g, 0);
            F1.j.c(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0142r0 interfaceC0142r0 = (InterfaceC0142r0) objG;
            I0 i4 = rVar.f1954F;
            Object objG2 = i4.g(i4.f1803g, 1);
            F1.j.c(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0142r0 interfaceC0142r1 = (InterfaceC0142r0) objG2;
            R.d dVarX = X(c0148u0Arr, interfaceC0142r0N, interfaceC0142r1);
            if (!rVar.A() || rVar.f1986x || !interfaceC0142r1.equals(dVarX)) {
                interfaceC0142r0D0 = rVar.d0(interfaceC0142r0N, dVarX);
                if (rVar.f1986x || !F1.j.a(interfaceC0142r0D0, interfaceC0142r0)) {
                    z2 = true;
                }
                if (z2 && !rVar.f1963O) {
                    rVar.I(interfaceC0142r0D0);
                }
                boolean z3 = rVar.f1984v;
                Q q2 = rVar.f1985w;
                q2.b(z3 ? 1 : 0);
                rVar.f1984v = z2;
                rVar.f1958J = interfaceC0142r0D0;
                rVar.Q(202, 0, f1902c, interfaceC0142r0D0);
                eVar.i(rVar, Integer.valueOf((i2 >> 3) & 14));
                rVar.r(false);
                rVar.r(false);
                rVar.f1984v = q2.a() != 0;
                rVar.f1958J = null;
                c0152w0T = rVar.t();
                if (c0152w0T != null) {
                    c0152w0T.f2029d = new G.E0(i2, 1, c0148u0Arr, eVar);
                }
            }
            rVar.f1974k = rVar.f1954F.l() + rVar.f1974k;
            interfaceC0142r0D0 = interfaceC0142r0;
        }
        z2 = false;
        if (z2) {
            rVar.I(interfaceC0142r0D0);
        }
        boolean z4 = rVar.f1984v;
        Q q4 = rVar.f1985w;
        q4.b(z4 ? 1 : 0);
        rVar.f1984v = z2;
        rVar.f1958J = interfaceC0142r0D0;
        rVar.Q(202, 0, f1902c, interfaceC0142r0D0);
        eVar.i(rVar, Integer.valueOf((i2 >> 3) & 14));
        rVar.r(false);
        rVar.r(false);
        rVar.f1984v = q4.a() != 0;
        rVar.f1958J = null;
        c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new G.E0(i2, 1, c0148u0Arr, eVar);
        }
    }

    public static final void c(Object obj, E1.c cVar, r rVar) {
        boolean zG = rVar.g(obj);
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            objK = new J(cVar);
            rVar.e0(objK);
        }
    }

    public static final void d(Object obj, Object obj2, E1.c cVar, r rVar) {
        boolean zG = rVar.g(obj) | rVar.g(obj2);
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            objK = new J(cVar);
            rVar.e0(objK);
        }
    }

    public static final void e(E1.e eVar, r rVar, Object obj) {
        p062w1.i iVarH = rVar.f1965b.h();
        boolean zG = rVar.g(obj);
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            objK = new W(iVarH, eVar);
            rVar.e0(objK);
        }
    }

    public static final void f(Object obj, Object obj2, E1.e eVar, r rVar) {
        p062w1.i iVarH = rVar.f1965b.h();
        boolean zG = rVar.g(obj) | rVar.g(obj2);
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            objK = new W(iVarH, eVar);
            rVar.e0(objK);
        }
    }

    public static final void g(E1.a aVar, r rVar) {
        C0159a c0159a = rVar.f1960L.f2064b;
        c0159a.getClass();
        K.z zVar = K.z.f2103c;
        K.H h2 = c0159a.f2063i;
        h2.Z(zVar);
        p031l0.c.Q(h2, 0, aVar);
        int i2 = h2.f2062o;
        int i3 = zVar.a;
        int iS = K.H.S(h2, i3);
        int i4 = zVar.f2055b;
        if (i2 == iS && h2.p == K.H.S(h2, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (((1 << i6) & h2.f2062o) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(zVar.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sbK = B.j.k(string, "StringBuilder().apply(builderAction).toString()");
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (((1 << i8) & h2.p) != 0) {
                if (i5 > 0) {
                    sbK.append(", ");
                }
                sbK.append(zVar.c(i8));
                i7++;
            }
        }
        String string2 = sbK.toString();
        F1.j.d(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(zVar);
        sb2.append(". Not all arguments were provided. Missing ");
        B.j.p(sb2, i5, " int arguments (", string, ") and ");
        B.j.r(sb2, i7, " object arguments (", string2, ").");
        throw null;
    }

    public static final boolean h(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 67108864) != 0;
    }

    public static final int i(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 4];
    }

    public static final int j(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 3];
    }

    public static final boolean k(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean l(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean m(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 1073741824) != 0;
    }

    public static final int n(ArrayList arrayList, int i2, int i3) {
        int iS = S(arrayList, i2, i3);
        return iS >= 0 ? iS : -(iS + 1);
    }

    public static final int o(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 1] & 67108863;
    }

    public static final int p(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 2];
    }

    public static final void q(List list, int i2, int i3) {
        int iF = F(i2, list);
        if (iF < 0) {
            iF = -(iF + 1);
        }
        while (iF < list.size() && ((S) list.get(iF)).f1860b < i3) {
            list.remove(iF);
        }
    }

    public static final int r(int[] iArr, int i2) {
        int i3 = i2 * 5;
        return y(iArr[i3 + 1] >> 28) + iArr[i3 + 4];
    }

    public static final void s(int[] iArr, int i2, int i3) {
        R(i3 >= 0);
        iArr[(i2 * 5) + 3] = i3;
    }

    public static final void t(int[] iArr, int i2, int i3) {
        R(i3 >= 0 && i3 < 67108863);
        int i4 = (i2 * 5) + 1;
        iArr[i4] = i3 | (iArr[i4] & (-67108864));
    }

    public static void u(L0 l2, List list, C0151w c0151w) {
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                int iC = l2.c((C0112c) list.get(i2));
                int iH = l2.H(l2.f1825b, l2.p(iC));
                Object obj = iH < l2.f(l2.f1825b, l2.p(iC + 1)) ? l2.f1826c[l2.g(iH)] : C0132m.a;
                C0152w0 c0152w0 = obj instanceof C0152w0 ? (C0152w0) obj : null;
                if (c0152w0 != null) {
                    c0152w0.f2027b = c0151w;
                }
            }
        }
    }

    public static final void v(I0 i2, ArrayList arrayList, int i3) {
        int[] iArr = i2.f1798b;
        if (m(iArr, i3)) {
            arrayList.add(i2.i(i3));
            return;
        }
        int iJ = j(iArr, i3) + i3;
        for (int i4 = i3 + 1; i4 < iJ; i4 += iArr[(i4 * 5) + 3]) {
            v(i2, arrayList, i4);
        }
    }

    public static final void w(String str) {
        throw new C0130l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void x(String str) {
        throw new C0130l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final int y(int i2) {
        switch (i2) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final R1.d z(r rVar) {
        p062w1.j jVar = p062w1.j.f7487h;
        C0187v c0187v = C0187v.f2280i;
        p062w1.i iVarH = rVar.f1965b.h();
        return M1.A.a(iVarH.j(new M1.b0((M1.Y) iVarH.n(c0187v))).j(jVar));
    }
}
