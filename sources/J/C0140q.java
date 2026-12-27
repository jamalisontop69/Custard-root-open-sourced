package J;

import C.C0023l;
import K.C0159a;
import K.C0160b;
import java.util.List;
import java.util.NoSuchElementException;
import p006c0.InterfaceC0315q;
import p033m.C0412o;
import p039o.C0443h;
import p039o.C0449k;
import p039o.InterfaceC0435d;
import p055u0.AbstractC0579a;
import p055u0.ViewOnAttachStateChangeListenerC0624x;

/* JADX INFO: renamed from: J.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140q extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1945l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0140q(r rVar, C0159a c0159a, I0 i2, AbstractC0115d0 abstractC0115d0) {
        super(0);
        this.f1942i = 0;
        this.f1943j = rVar;
        this.f1944k = c0159a;
        this.f1945l = i2;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // E1.a
    public final Object b() {
        p003b0.d dVarJ0;
        int i2 = 0;
        p050s1.m mVar = p050s1.m.a;
        Object obj = this.f1943j;
        Object obj2 = this.f1944k;
        Object obj3 = this.f1945l;
        switch (this.f1942i) {
            case 0:
                r rVar = (r) obj;
                C0160b c0160b = rVar.f1960L;
                C0159a c0159a = (C0159a) obj2;
                I0 i3 = (I0) obj3;
                C0159a c0159a2 = c0160b.f2064b;
                try {
                    c0160b.f2064b = c0159a;
                    I0 i4 = rVar.f1954F;
                    int[] iArr = rVar.f1977n;
                    A.F f2 = rVar.f1983u;
                    rVar.f1977n = null;
                    rVar.f1983u = null;
                    try {
                        rVar.f1954F = i3;
                        boolean z2 = c0160b.f2067e;
                        try {
                            c0160b.f2067e = false;
                            throw null;
                        } catch (Throwable th) {
                            c0160b.f2067e = z2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        rVar.f1954F = i4;
                        rVar.f1977n = iArr;
                        rVar.f1983u = f2;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c0160b.f2064b = c0159a2;
                    throw th3;
                }
            case 1:
                p052t0.F f3 = (p052t0.F) obj3;
                ((F1.u) obj).f805h = ((C0412o) obj2).f5532x.c(f3.f6678h.c(), f3.getLayoutDirection(), f3);
                return mVar;
            case 2:
                C0449k c0449k = (C0449k) obj;
                p037n0.h hVar = c0449k.f5998y;
                while (hVar.a.l()) {
                    L.d dVar = hVar.a;
                    if (dVar.k()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    p003b0.d dVar2 = (p003b0.d) ((C0443h) dVar.f2161h[dVar.f2163j - 1]).a.b();
                    if (!(dVar2 == null ? true : c0449k.K0(dVar2, c0449k.f5993C))) {
                        if (c0449k.f5992B) {
                            dVarJ0 = c0449k.J0();
                            if (dVarJ0 == null && c0449k.K0(dVarJ0, c0449k.f5993C)) {
                                c0449k.f5992B = false;
                            }
                        }
                        ((p039o.X0) obj2).f5939e = C0449k.I0(c0449k, (InterfaceC0435d) obj3);
                        return mVar;
                    }
                    ((C0443h) dVar.n(dVar.f2163j - 1)).f5973b.d(mVar);
                }
                if (c0449k.f5992B) {
                    dVarJ0 = c0449k.J0();
                    if (dVarJ0 == null && c0449k.K0(dVarJ0, c0449k.f5993C)) {
                        c0449k.f5992B = false;
                    }
                }
                ((p039o.X0) obj2).f5939e = C0449k.I0(c0449k, (InterfaceC0435d) obj3);
                return mVar;
            case 3:
                p048s.h hVar2 = (p048s.h) ((W0) obj).getValue();
                p048s.x xVar = (p048s.x) obj2;
                return new p048s.j(xVar, hVar2, (p048s.c) obj3, new C0023l((I1.d) xVar.f6467d.f6448f.getValue(), hVar2));
            case 4:
                p052t0.I i5 = (p052t0.I) obj;
                p052t0.K k2 = i5.E;
                k2.f6732j = 0;
                L.d dVarW = k2.a.w();
                int i6 = dVarW.f2163j;
                if (i6 > 0) {
                    Object[] objArr = dVarW.f2161h;
                    int i7 = 0;
                    do {
                        p052t0.I i8 = ((p052t0.D) objArr[i7]).E.f6740s;
                        F1.j.b(i8);
                        i8.f6687n = i8.f6688o;
                        i8.f6688o = Integer.MAX_VALUE;
                        if (i8.p == 2) {
                            i8.p = 3;
                        }
                        i7++;
                    } while (i7 < i6);
                }
                p052t0.K k3 = i5.E;
                L.d dVarW2 = k3.a.w();
                int i9 = dVarW2.f2163j;
                if (i9 > 0) {
                    Object[] objArr2 = dVarW2.f2161h;
                    int i10 = 0;
                    do {
                        p052t0.I i11 = ((p052t0.D) objArr2[i10]).E.f6740s;
                        F1.j.b(i11);
                        i11.f6696x.f6671d = false;
                        i10++;
                    } while (i10 < i9);
                }
                p052t0.N n2 = i5.F().f6875T;
                p052t0.K k4 = (p052t0.K) obj3;
                if (n2 != null) {
                    boolean z3 = n2.f6746o;
                    List listO = k4.a.o();
                    int size = listO.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        p052t0.N nO0 = ((p052t0.Z) ((p052t0.D) listO.get(i12)).D.f1998d).O0();
                        if (nO0 != null) {
                            nO0.f6746o = z3;
                        }
                    }
                }
                ((p052t0.N) obj2).z0().c();
                if (i5.F().f6875T != null) {
                    List listO2 = k4.a.o();
                    int size2 = listO2.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        p052t0.N nO1 = ((p052t0.Z) ((p052t0.D) listO2.get(i13)).D.f1998d).O0();
                        if (nO1 != null) {
                            nO1.f6746o = false;
                        }
                    }
                }
                p052t0.D d2 = k3.a;
                L.d dVarW3 = d2.w();
                int i14 = dVarW3.f2163j;
                if (i14 > 0) {
                    Object[] objArr3 = dVarW3.f2161h;
                    int i15 = 0;
                    do {
                        p052t0.I i16 = ((p052t0.D) objArr3[i15]).E.f6740s;
                        F1.j.b(i16);
                        int i17 = i16.f6687n;
                        int i18 = i16.f6688o;
                        if (i17 != i18 && i18 == Integer.MAX_VALUE) {
                            i16.k0();
                        }
                        i15++;
                    } while (i15 < i14);
                }
                L.d dVarW4 = d2.w();
                int i19 = dVarW4.f2163j;
                if (i19 > 0) {
                    Object[] objArr4 = dVarW4.f2161h;
                    do {
                        p052t0.I i20 = ((p052t0.D) objArr4[i2]).E.f6740s;
                        F1.j.b(i20);
                        p052t0.E e2 = i20.f6696x;
                        e2.f6672e = e2.f6671d;
                        i2++;
                    } while (i2 < i19);
                }
                return mVar;
            case 5:
                p006c0.K k5 = p052t0.Z.f6787N;
                ((p052t0.Z) obj).K0((InterfaceC0315q) obj2, (p013f0.b) obj3);
                return mVar;
            case 6:
                AbstractC0579a abstractC0579a = (AbstractC0579a) obj;
                abstractC0579a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0624x) obj2);
                C.r rVar2 = (C.r) obj3;
                F1.j.e(rVar2, "listener");
                S0.h.z(abstractC0579a).a.remove(rVar2);
                return mVar;
            default:
                p057v.i iVar = (p057v.i) obj;
                p003b0.d dVarI0 = p057v.i.I0(iVar, (p052t0.Z) ((p046r0.r) obj2), (E1.a) obj3);
                if (dVarI0 == null) {
                    return null;
                }
                C0449k c0449k2 = iVar.f7466u;
                if (!O0.j.a(c0449k2.f5993C, 0L)) {
                    return dVarI0.i(c0449k2.M0(dVarI0, c0449k2.f5993C) ^ (-9223372034707292160L));
                }
                throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0140q(Object obj, Object obj2, Object obj3, int i2) {
        super(0);
        this.f1942i = i2;
        this.f1943j = obj;
        this.f1944k = obj2;
        this.f1945l = obj3;
    }
}
