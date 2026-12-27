package p037n0;

import C.T;
import F1.j;
import L.d;
import O.m;
import V.n;
import java.util.ArrayList;
import java.util.List;
import p003b0.c;
import p021i.w;
import p024j.a;
import p046r0.r;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.Z;
import p052t0.k0;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f5695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f5696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p021i.m f5697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z f5698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f5699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5702i;

    public g(n nVar) {
        super(0);
        this.f5695b = nVar;
        m mVar = new m();
        mVar.f2368b = new long[2];
        this.f5696c = mVar;
        this.f5697d = new p021i.m(2);
        this.f5701h = true;
        this.f5702i = true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0261  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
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
    @Override // p037n0.h
    public final boolean a(p021i.m mVar, r rVar, T t2, boolean z2) {
        p021i.m mVar2;
        m mVar3;
        Object obj;
        boolean z3;
        boolean z4;
        boolean z5;
        i iVar;
        int i2;
        boolean zA = super.a(mVar, rVar, t2, z2);
        ?? F2 = this.f5695b;
        if (!F2.f3055t) {
            return true;
        }
        ?? dVar = 0;
        while (F2 != 0) {
            if (F2 instanceof k0) {
                this.f5698e = AbstractC0534f.r((k0) F2, 16);
            } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                n nVar = ((AbstractC0541m) F2).f6854v;
                int i3 = 0;
                F2 = F2;
                dVar = dVar;
                while (nVar != null) {
                    if ((nVar.f3046j & 16) != 0) {
                        i3++;
                        dVar = dVar;
                        if (i3 == 1) {
                            F2 = nVar;
                        } else {
                            if (dVar == 0) {
                                dVar = new d(new n[16]);
                            }
                            if (F2 != 0) {
                                dVar.b(F2);
                                F2 = 0;
                            }
                            dVar.b(nVar);
                        }
                    }
                    nVar = nVar.f3049m;
                    F2 = F2;
                    dVar = dVar;
                }
                if (i3 == 1) {
                }
            }
            F2 = AbstractC0534f.f(dVar);
        }
        int iC = mVar.c();
        int i4 = 0;
        while (true) {
            mVar2 = this.f5697d;
            mVar3 = this.f5696c;
            if (i4 >= iC) {
                break;
            }
            long jA = mVar.a(i4);
            s sVar = (s) mVar.d(i4);
            if (mVar3.c(jA)) {
                long j2 = sVar.f5721g;
                if (c.f(j2)) {
                    long j3 = sVar.f5717c;
                    if (c.f(j3)) {
                        List list = sVar.f5725k;
                        t tVar = t.f6911h;
                        if (list == null) {
                            list = tVar;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = sVar.f5725k;
                        if (list2 == null) {
                            list2 = tVar;
                        }
                        int size = list2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            int i6 = size;
                            C0426d c0426d = (C0426d) list2.get(i5);
                            long j4 = jA;
                            long j5 = c0426d.f5688b;
                            if (c.f(j5)) {
                                Z z6 = this.f5698e;
                                j.b(z6);
                                arrayList.add(new C0426d(c0426d.a, z6.Y0(rVar, j5), c0426d.f5689c));
                            }
                            i5++;
                            i4 = i4;
                            list2 = list2;
                            size = i6;
                            j3 = j3;
                            jA = j4;
                        }
                        i2 = i4;
                        Z z7 = this.f5698e;
                        j.b(z7);
                        long jY0 = z7.Y0(rVar, j2);
                        Z z8 = this.f5698e;
                        j.b(z8);
                        s sVar2 = new s(sVar.a, sVar.f5716b, z8.Y0(rVar, j3), sVar.f5718d, sVar.f5719e, sVar.f5720f, jY0, sVar.f5722h, sVar.f5723i, arrayList, sVar.f5724j, sVar.f5726l);
                        sVar2.f5727m = sVar.f5727m;
                        mVar2.b(jA, sVar2);
                    } else {
                        i2 = i4;
                    }
                } else {
                    i2 = i4;
                }
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
            iC = iC;
            zA = zA;
        }
        boolean z9 = zA;
        if (mVar2.c() == 0) {
            mVar3.a = 0;
            this.a.g();
            return true;
        }
        for (int i7 = mVar3.a - 1; -1 < i7; i7--) {
            long j6 = ((long[]) mVar3.f2368b)[i7];
            if (mVar.f4915h) {
                int i8 = mVar.f4918k;
                long[] jArr = mVar.f4916i;
                Object[] objArr = mVar.f4917j;
                int i9 = 0;
                for (int i10 = 0; i10 < i8; i10++) {
                    Object obj2 = objArr[i10];
                    if (obj2 != p021i.n.a) {
                        if (i10 != i9) {
                            jArr[i9] = jArr[i10];
                            objArr[i9] = obj2;
                            objArr[i10] = null;
                        }
                        i9++;
                    }
                }
                mVar.f4915h = false;
                mVar.f4918k = i9;
            }
            if (a.b(mVar.f4916i, mVar.f4918k, j6) < 0) {
                mVar3.e(i7);
            }
        }
        ArrayList arrayList2 = new ArrayList(mVar2.c());
        int iC2 = mVar2.c();
        for (int i11 = 0; i11 < iC2; i11++) {
            arrayList2.add(mVar2.d(i11));
        }
        i iVar2 = new i(arrayList2, t2);
        int size2 = arrayList2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i12);
            if (t2.c(((s) obj).a)) {
                break;
            }
            i12++;
        }
        s sVar3 = (s) obj;
        if (sVar3 != null) {
            boolean z10 = sVar3.f5718d;
            if (z2) {
                z3 = false;
                if (!this.f5701h && (z10 || sVar3.f5722h)) {
                    Z z11 = this.f5698e;
                    j.b(z11);
                    boolean zF = q.f(sVar3, z11.f6276j);
                    z4 = true;
                    this.f5701h = !zF;
                }
                if (this.f5701h == this.f5700g && (q.d(iVar2.f5705d, 3) || q.d(iVar2.f5705d, 4) || q.d(iVar2.f5705d, 5))) {
                    iVar2.f5705d = this.f5701h ? 4 : 5;
                } else if (!q.d(iVar2.f5705d, 4) && this.f5700g && !this.f5702i) {
                    iVar2.f5705d = 3;
                } else if (q.d(iVar2.f5705d, 5) && this.f5701h && z10) {
                    iVar2.f5705d = 3;
                }
            } else {
                z3 = false;
                this.f5701h = false;
            }
            z4 = true;
            if (this.f5701h == this.f5700g) {
                if (!q.d(iVar2.f5705d, 4)) {
                    if (q.d(iVar2.f5705d, 5)) {
                        iVar2.f5705d = 3;
                    }
                } else if (q.d(iVar2.f5705d, 5)) {
                    iVar2.f5705d = 3;
                }
            } else if (!q.d(iVar2.f5705d, 4)) {
                if (q.d(iVar2.f5705d, 5)) {
                    iVar2.f5705d = 3;
                }
            } else if (q.d(iVar2.f5705d, 5)) {
                iVar2.f5705d = 3;
            }
        } else {
            z3 = false;
            z4 = true;
        }
        if (!z9 && q.d(iVar2.f5705d, 3) && (iVar = this.f5699f) != null) {
            ?? r2 = iVar.a;
            int size3 = r2.size();
            ?? r5 = iVar2.a;
            if (size3 != r5.size()) {
                z5 = z4;
                break;
            }
            int size4 = r5.size();
            ?? r7 = z3;
            while (true) {
                if (r7 >= size4) {
                    z5 = z3;
                    break;
                }
                if (!c.b(((s) r2.get(r7)).f5717c, ((s) r5.get(r7)).f5717c)) {
                    z5 = z4;
                    break;
                }
                r7++;
            }
        } else {
            z5 = z4;
            break;
        }
        this.f5699f = iVar2;
        return z5;
    }

    @Override // p037n0.h
    public final void c(T t2) {
        super.c(t2);
        i iVar = this.f5699f;
        if (iVar == null) {
            return;
        }
        this.f5700g = this.f5701h;
        List list = iVar.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) list.get(i2);
            boolean z2 = !sVar.f5718d;
            long j2 = sVar.a;
            boolean z3 = !t2.c(j2);
            boolean z4 = !this.f5701h;
            if ((z2 && z3) || (z2 && z4)) {
                m mVar = this.f5696c;
                int i3 = mVar.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (j2 == ((long[]) mVar.f2368b)[i4]) {
                        mVar.e(i4);
                        break;
                    }
                }
            }
        }
        this.f5701h = false;
        this.f5702i = q.d(iVar.f5705d, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r8v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void f() {
        d dVar = this.a;
        int i2 = dVar.f2163j;
        if (i2 > 0) {
            Object[] objArr = dVar.f2161h;
            int i3 = 0;
            do {
                ((g) objArr[i3]).f();
                i3++;
            } while (i3 < i2);
        }
        ?? F2 = this.f5695b;
        ?? dVar2 = 0;
        while (F2 != 0) {
            if (F2 instanceof k0) {
                ((k0) F2).t();
            } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                n nVar = ((AbstractC0541m) F2).f6854v;
                int i4 = 0;
                dVar2 = dVar2;
                F2 = F2;
                while (nVar != null) {
                    if ((nVar.f3046j & 16) != 0) {
                        i4++;
                        dVar2 = dVar2;
                        if (i4 == 1) {
                            F2 = nVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new n[16]);
                            }
                            if (F2 != 0) {
                                dVar2.b(F2);
                                F2 = 0;
                            }
                            dVar2.b(nVar);
                        }
                    }
                    nVar = nVar.f3049m;
                    dVar2 = dVar2;
                    F2 = F2;
                }
                if (i4 == 1) {
                }
            }
            F2 = AbstractC0534f.f(dVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(T t2) {
        d dVar;
        int i2;
        p021i.m mVar = this.f5697d;
        boolean z2 = true;
        if (mVar.c() == 0) {
            z2 = false;
        } else {
            n nVar = this.f5695b;
            if (nVar.f3055t) {
                i iVar = this.f5699f;
                j.b(iVar);
                Z z3 = this.f5698e;
                j.b(z3);
                long j2 = z3.f6276j;
                ?? F2 = nVar;
                ?? dVar2 = 0;
                while (F2 != 0) {
                    if (F2 instanceof k0) {
                        ((k0) F2).i0(iVar, j.f5708j, j2);
                    } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                        n nVar2 = ((AbstractC0541m) F2).f6854v;
                        int i3 = 0;
                        F2 = F2;
                        dVar2 = dVar2;
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 16) != 0) {
                                i3++;
                                dVar2 = dVar2;
                                if (i3 == 1) {
                                    F2 = nVar2;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new d(new n[16]);
                                    }
                                    if (F2 != 0) {
                                        dVar2.b(F2);
                                        F2 = 0;
                                    }
                                    dVar2.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f3049m;
                            F2 = F2;
                            dVar2 = dVar2;
                        }
                        if (i3 == 1) {
                        }
                    }
                    F2 = AbstractC0534f.f(dVar2);
                }
                if (nVar.f3055t && (i2 = (dVar = this.a).f2163j) > 0) {
                    Object[] objArr = dVar.f2161h;
                    int i4 = 0;
                    do {
                        ((g) objArr[i4]).g(t2);
                        i4++;
                    } while (i4 < i2);
                }
            } else {
                z2 = false;
            }
        }
        c(t2);
        int i5 = mVar.f4918k;
        Object[] objArr2 = mVar.f4917j;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr2[i6] = null;
        }
        mVar.f4918k = 0;
        mVar.f4915h = false;
        this.f5698e = null;
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v5, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [L.d] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v10, types: [V.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(T t2, boolean z2) {
        d dVar;
        int i2;
        if (this.f5697d.c() == 0) {
            return false;
        }
        ?? F2 = this.f5695b;
        if (!F2.f3055t) {
            return false;
        }
        i iVar = this.f5699f;
        j.b(iVar);
        Z z3 = this.f5698e;
        j.b(z3);
        long j2 = z3.f6276j;
        ?? F3 = F2;
        ?? dVar2 = 0;
        while (F3 != 0) {
            if (F3 instanceof k0) {
                ((k0) F3).i0(iVar, j.f5706h, j2);
            } else if ((F3.f3046j & 16) != 0 && (F3 instanceof AbstractC0541m)) {
                n nVar = ((AbstractC0541m) F3).f6854v;
                int i3 = 0;
                F3 = F3;
                dVar2 = dVar2;
                while (nVar != null) {
                    if ((nVar.f3046j & 16) != 0) {
                        i3++;
                        dVar2 = dVar2;
                        if (i3 == 1) {
                            F3 = nVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new n[16]);
                            }
                            if (F3 != 0) {
                                dVar2.b(F3);
                                F3 = 0;
                            }
                            dVar2.b(nVar);
                        }
                    }
                    nVar = nVar.f3049m;
                    F3 = F3;
                    dVar2 = dVar2;
                }
                if (i3 == 1) {
                }
            }
            F3 = AbstractC0534f.f(dVar2);
        }
        if (F2.f3055t && (i2 = (dVar = this.a).f2163j) > 0) {
            Object[] objArr = dVar.f2161h;
            int i4 = 0;
            do {
                g gVar = (g) objArr[i4];
                j.b(this.f5698e);
                gVar.h(t2, z2);
                i4++;
            } while (i4 < i2);
        }
        if (F2.f3055t) {
            ?? dVar3 = 0;
            while (F2 != 0) {
                if (F2 instanceof k0) {
                    ((k0) F2).i0(iVar, j.f5707i, j2);
                } else if ((F2.f3046j & 16) != 0 && (F2 instanceof AbstractC0541m)) {
                    n nVar2 = ((AbstractC0541m) F2).f6854v;
                    int i5 = 0;
                    F2 = F2;
                    dVar3 = dVar3;
                    while (nVar2 != null) {
                        if ((nVar2.f3046j & 16) != 0) {
                            i5++;
                            dVar3 = dVar3;
                            if (i5 == 1) {
                                F2 = nVar2;
                            } else {
                                if (dVar3 == 0) {
                                    dVar3 = new d(new n[16]);
                                }
                                if (F2 != 0) {
                                    dVar3.b(F2);
                                    F2 = 0;
                                }
                                dVar3.b(nVar2);
                            }
                        }
                        nVar2 = nVar2.f3049m;
                        F2 = F2;
                        dVar3 = dVar3;
                    }
                    if (i5 == 1) {
                    }
                }
                F2 = AbstractC0534f.f(dVar3);
            }
        }
        return true;
    }

    public final void i(long j2, w wVar) {
        m mVar = this.f5696c;
        int i2 = 0;
        if (mVar.c(j2)) {
            Object[] objArr = wVar.a;
            int i3 = wVar.f4955b;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    i4 = -1;
                    break;
                } else if (equals(objArr[i4])) {
                    break;
                } else {
                    i4++;
                }
            }
            if (!(i4 >= 0)) {
                int i5 = mVar.a;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (j2 == ((long[]) mVar.f2368b)[i6]) {
                        mVar.e(i6);
                        break;
                    }
                }
                p021i.m mVar2 = this.f5697d;
                int iB = a.b(mVar2.f4916i, mVar2.f4918k, j2);
                if (iB >= 0) {
                    Object[] objArr2 = mVar2.f4917j;
                    Object obj = objArr2[iB];
                    Object obj2 = p021i.n.a;
                    if (obj != obj2) {
                        objArr2[iB] = obj2;
                        mVar2.f4915h = true;
                    }
                }
            }
        }
        d dVar = this.a;
        int i7 = dVar.f2163j;
        if (i7 > 0) {
            Object[] objArr3 = dVar.f2161h;
            do {
                ((g) objArr3[i2]).i(j2, wVar);
                i2++;
            } while (i2 < i7);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f5695b + ", children=" + this.a + ", pointerIds=" + this.f5696c + ')';
    }
}
