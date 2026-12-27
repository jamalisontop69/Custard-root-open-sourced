package C0;

import J.C0114d;
import J.C0140q;
import J.D0;
import J.EnumC0154x0;
import M1.C0187v;
import M1.InterfaceC0172f;
import M1.Y;
import android.graphics.RectF;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p006c0.InterfaceC0315q;
import p039o.C0450k0;
import p039o.C0454m0;
import p052t0.C0533e;
import p052t0.Z;
import p052t0.h0;
import p055u0.AbstractC0579a;
import p055u0.C0618u;
import p066y.b0;

/* JADX INFO: renamed from: C0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0037a extends F1.k implements E1.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f529j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0037a(Object obj, int i2) {
        super(2);
        this.f528i = i2;
        this.f529j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d1  */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x01d1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2;
        int i3;
        Object objS0;
        long j2 = 255;
        long j3 = -9187201950435737472L;
        InterfaceC0172f interfaceC0172fU = null;
        Y y2 = null;
        boolean z2 = false;
        switch (this.f528i) {
            case 0:
                return Boolean.valueOf(((C.r) this.f529j).d(p006c0.I.D((RectF) obj), p006c0.I.D((RectF) obj2)));
            case 1:
                J.r rVar = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !rVar.A()) {
                    throw null;
                }
                rVar.P();
                return p050s1.m.a;
            case 2:
                Set set = (Set) obj;
                D0 d2 = (D0) this.f529j;
                synchronized (d2.f1756b) {
                    try {
                        if (((EnumC0154x0) d2.f1771r.getValue()).compareTo(EnumC0154x0.f2038l) >= 0) {
                            p021i.B b2 = d2.f1761g;
                            if (set instanceof L.f) {
                                p021i.B b3 = ((L.f) set).f2173h;
                                Object[] objArr = b3.f4886b;
                                long[] jArr = b3.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr[i4];
                                        if ((((~j4) << 7) & j4 & j3) != j3) {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((j4 & 255) < 128) {
                                                    Object obj3 = objArr[(i4 << 3) + i6];
                                                    if (!(obj3 instanceof T.w) || ((T.w) obj3).e(1)) {
                                                        b2.a(obj3);
                                                    }
                                                }
                                                j4 >>= 8;
                                            }
                                            i2 = 1;
                                            if (i5 == 8) {
                                            }
                                        } else {
                                            i2 = 1;
                                        }
                                        if (i4 != length) {
                                            i4 += i2;
                                            j3 = -9187201950435737472L;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof T.w) || ((T.w) obj4).e(1)) {
                                        b2.a(obj4);
                                    }
                                }
                            }
                            interfaceC0172fU = d2.u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (interfaceC0172fU != null) {
                    interfaceC0172fU.d(p050s1.m.a);
                }
                return p050s1.m.a;
            case 3:
                Set set2 = (Set) obj;
                if (set2 instanceof L.f) {
                    p021i.B b4 = ((L.f) set2).f2173h;
                    Object[] objArr2 = b4.f4886b;
                    long[] jArr2 = b4.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j5 = jArr2[i7];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                int i9 = 0;
                                while (true) {
                                    if (i9 < i8) {
                                        if ((j5 & j2) < 128) {
                                            Object obj5 = objArr2[(i7 << 3) + i9];
                                            if (!(obj5 instanceof T.w) || ((T.w) obj5).e(4)) {
                                            }
                                        }
                                        j5 >>= 8;
                                        i9++;
                                        j2 = 255;
                                    } else {
                                        i3 = 1;
                                        if (i8 == 8) {
                                        }
                                    }
                                }
                            } else {
                                i3 = 1;
                            }
                            if (i7 != length2) {
                                i7 += i3;
                                j2 = 255;
                            }
                        }
                        ((O1.g) this.f529j).y(set2);
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj6 : set3) {
                            if (!(obj6 instanceof T.w) || ((T.w) obj6).e(4)) {
                                ((O1.g) this.f529j).y(set2);
                            }
                        }
                    }
                }
                return p050s1.m.a;
            case 4:
                int iIntValue = ((Number) obj).intValue();
                p062w1.g gVar = (p062w1.g) obj2;
                p062w1.h key = gVar.getKey();
                p062w1.g gVarN = ((Q1.t) this.f529j).f2582l.n(key);
                if (key != C0187v.f2280i) {
                    return Integer.valueOf(gVar != gVarN ? Integer.MIN_VALUE : iIntValue + 1);
                }
                Y y3 = (Y) gVarN;
                for (Y parent = (Y) gVar; parent != null; parent = parent.getParent()) {
                    if (parent == y3 || !(parent instanceof R1.q)) {
                        y2 = parent;
                        if (y2 == y3) {
                            if (y3 != null) {
                                iIntValue++;
                            }
                            return Integer.valueOf(iIntValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + y2 + ", expected child of " + y3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (y2 == y3) {
                    if (y3 != null) {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + y2 + ", expected child of " + y3 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            case 5:
                Set set4 = (Set) obj;
                while (true) {
                    T.t tVar = (T.t) this.f529j;
                    AtomicReference atomicReference = tVar.f2915b;
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        objS0 = set4;
                    } else if (obj7 instanceof Set) {
                        objS0 = p053t1.m.a0(obj7, set4);
                    } else {
                        if (!(obj7 instanceof List)) {
                            C0114d.x("Unexpected notification");
                            throw null;
                        }
                        objS0 = p053t1.l.s0((Collection) obj7, S1.a.F(set4));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj7, objS0)) {
                            if (T.t.a(tVar)) {
                                tVar.a.k(new A.y(tVar, 16));
                            }
                            return p050s1.m.a;
                        }
                    } while (atomicReference.get() == obj7);
                }
                break;
            case 6:
                V.o oVar = (V.o) obj;
                V.o oVarC = (V.m) obj2;
                if (oVarC instanceof V.j) {
                    E1.f fVar = ((V.j) oVarC).f3041f;
                    F1.j.c(fVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    F1.x.d(3, fVar);
                    V.l lVar = V.l.f3043b;
                    J.r rVar2 = (J.r) this.f529j;
                    oVarC = V.a.c(rVar2, (V.o) fVar.g(lVar, rVar2, 0));
                }
                return oVar.g(oVarC);
            case 7:
                p027k.x xVar = (p027k.x) obj;
                p027k.x xVar2 = (p027k.x) obj2;
                p027k.x xVar3 = p027k.x.f5090j;
                if (xVar == xVar3 && xVar2 == xVar3 && !((p027k.I) this.f529j).a.f5025c) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 8:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                C0454m0 c0454m0 = (C0454m0) this.f529j;
                M1.A.p(c0454m0.w0(), null, null, new C0450k0(c0454m0, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 9:
                return new O0.h(((V.c) this.f529j).a(0L, ((O0.j) obj).a, (O0.k) obj2));
            case 10:
                ((Number) obj2).intValue();
                return new p051t.b(((p051t.b) ((E1.c) this.f529j).k((p051t.s) obj)).a);
            case 11:
                InterfaceC0315q interfaceC0315q = (InterfaceC0315q) obj;
                p013f0.b bVar = (p013f0.b) obj2;
                Z z3 = (Z) this.f529j;
                if (z3.f6803s.F()) {
                    h0 snapshotObserver = ((C0618u) p052t0.G.a(z3.f6803s)).getSnapshotObserver();
                    p006c0.K k2 = Z.f6787N;
                    snapshotObserver.a(z3, C0533e.f6821l, new C0140q(z3, interfaceC0315q, bVar, 5));
                    z3.f6800K = false;
                } else {
                    z3.f6800K = true;
                }
                return p050s1.m.a;
            case 12:
                J.r rVar3 = (J.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.A()) {
                    rVar3.P();
                } else {
                    ((AbstractC0579a) this.f529j).a(0, rVar3);
                }
                return p050s1.m.a;
            default:
                ((b0) this.f529j).d(((p003b0.c) obj2).a);
                return p050s1.m.a;
        }
    }
}
