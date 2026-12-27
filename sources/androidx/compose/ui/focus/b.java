package androidx.compose.ui.focus;

import C.T;
import E1.c;
import E1.e;
import F1.j;
import F1.u;
import G.C0078i0;
import J.C0149v;
import L.d;
import M1.C0183q;
import M1.c0;
import O0.k;
import V.n;
import V.o;
import W1.q;
import android.view.KeyEvent;
import java.util.ArrayList;
import p000a0.f;
import p000a0.g;
import p000a0.h;
import p000a0.l;
import p000a0.m;
import p000a0.p;
import p021i.E;
import p021i.t;
import p030l.AbstractC0382j;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.D;
import p052t0.Q;
import p052t0.n0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {
    public final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.a f4169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.a f4170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E1.a f4171e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f4173g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f4176j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p000a0.t f4172f = new p000a0.t();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T f4174h = new T(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f4175i = new FocusPropertiesElement(new m()).g(new Q() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f4164b.f4172f.hashCode();
        }

        @Override // p052t0.Q
        public final n j() {
            return this.f4164b.f4172f;
        }

        @Override // p052t0.Q
        public final /* bridge */ /* synthetic */ void k(n nVar) {
        }
    });

    public b(c0 c0Var, q qVar, c0 c0Var2, p000a0.e eVar, p000a0.e eVar2, H.f fVar) {
        this.a = qVar;
        this.f4168b = c0Var2;
        this.f4169c = eVar;
        this.f4170d = eVar2;
        this.f4171e = fVar;
        this.f4173g = new f(c0Var, new p000a0.e(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 1));
    }

    public final boolean a(int i2, boolean z2, boolean z3) {
        int iC;
        T t2 = this.f4174h;
        g gVar = g.f3942k;
        try {
            if (t2.f310b) {
                T.a(t2);
            }
            t2.f310b = true;
            ((d) t2.f312d).b(gVar);
            p000a0.t tVar = this.f4172f;
            boolean zE = (z2 || !((iC = AbstractC0382j.c(p000a0.d.u(tVar, i2))) == 1 || iC == 2 || iC == 3)) ? p000a0.d.e(tVar, z2, true) : false;
            T.b(t2);
            if (zE && z3) {
                this.f4169c.b();
            }
            return zE;
        } catch (Throwable th) {
            T.b(t2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0381  */
    /* JADX WARN: Code duplicated, block: B:103:0x0386  */
    /* JADX WARN: Code duplicated, block: B:105:0x038a  */
    /* JADX WARN: Code duplicated, block: B:108:0x038e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0394 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0396  */
    /* JADX WARN: Code duplicated, block: B:113:0x039c  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03ae A[ADDED_TO_REGION, LOOP:14: B:117:0x03ae->B:147:0x0403, LOOP_START, PHI: r5
  0x03ae: PHI (r5v33 V.n) = (r5v27 V.n), (r5v34 V.n) binds: [B:116:0x03ac, B:147:0x0403] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x040c  */
    /* JADX WARN: Code duplicated, block: B:157:0x041c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0422  */
    /* JADX WARN: Code duplicated, block: B:160:0x042c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0432  */
    /* JADX WARN: Code duplicated, block: B:164:0x043a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0446 A[ADDED_TO_REGION, LOOP:18: B:166:0x0446->B:196:0x049b, LOOP_START, PHI: r1
  0x0446: PHI (r1v16 V.n) = (r1v10 V.n), (r1v17 V.n) binds: [B:165:0x0444, B:196:0x049b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0448  */
    /* JADX WARN: Code duplicated, block: B:169:0x044e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0452  */
    /* JADX WARN: Code duplicated, block: B:174:0x0458  */
    /* JADX WARN: Code duplicated, block: B:176:0x045e  */
    /* JADX WARN: Code duplicated, block: B:199:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:209:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:211:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:213:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d7 A[ADDED_TO_REGION, LOOP:4: B:215:0x04d7->B:247:0x0535, LOOP_START, PHI: r0 r4
  0x04d7: PHI (r0v65 V.n) = (r0v19 V.n), (r0v66 V.n) binds: [B:214:0x04d5, B:247:0x0535] A[DONT_GENERATE, DONT_INLINE]
  0x04d7: PHI (r4v8 java.util.ArrayList) = (r4v6 java.util.ArrayList), (r4v9 java.util.ArrayList) binds: [B:214:0x04d5, B:247:0x0535] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:216:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:218:0x04df  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:223:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:264:0x056a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0571  */
    /* JADX WARN: Code duplicated, block: B:273:0x057f  */
    /* JADX WARN: Code duplicated, block: B:296:0x05c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:298:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:300:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:305:0x05de  */
    /* JADX WARN: Code duplicated, block: B:328:0x0621  */
    /* JADX WARN: Code duplicated, block: B:330:0x0628  */
    /* JADX WARN: Code duplicated, block: B:334:0x0636 A[LOOP:12: B:329:0x0626->B:334:0x0636, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:335:0x063a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:336:0x063c  */
    /* JADX WARN: Code duplicated, block: B:339:0x0647  */
    /* JADX WARN: Code duplicated, block: B:347:0x038b A[EDGE_INSN: B:347:0x038b->B:106:0x038b BREAK  A[LOOP:2: B:97:0x0379->B:104:0x0387], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0535 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x04e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x057d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0575 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x05dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x05d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x0634 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0415 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0418 A[EDGE_INSN: B:406:0x0418->B:155:0x0418 BREAK  A[LOOP:13: B:114:0x03a0->B:408:0x03a0, LOOP_LABEL: LOOP:13: B:114:0x03a0->B:408:0x03a0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x03fe A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x04ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x04b0 A[EDGE_INSN: B:428:0x04b0->B:204:0x04b0 BREAK  A[LOOP:17: B:163:0x0438->B:430:0x0438, LOOP_LABEL: LOOP:17: B:163:0x0438->B:430:0x0438], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0496 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x036a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0370  */
    /* JADX WARN: Code duplicated, block: B:96:0x0376  */
    /* JADX WARN: Code duplicated, block: B:98:0x037b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v20, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v21, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v29, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v35, types: [V.n] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [V.n] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [V.n] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v74 */
    /* JADX WARN: Type inference failed for: r8v75 */
    /* JADX WARN: Type inference failed for: r8v76 */
    public final boolean b(KeyEvent keyEvent, E1.a aVar) {
        b bVar;
        int iNumberOfTrailingZeros;
        p000a0.t tVar;
        p000a0.t tVarG;
        n nVar;
        n nVar2;
        D dT;
        ?? F2;
        Object obj;
        n nVar3;
        C0149v c0149v;
        ?? r6;
        n nVar4;
        D dT2;
        ?? F3;
        Object obj2;
        C0149v c0149v2;
        ?? r7;
        n nVar5;
        n nVar6;
        D dT3;
        ArrayList arrayList;
        KeyEvent keyEvent2;
        ?? F4;
        ?? dVar;
        boolean z2;
        ?? F5;
        ?? r8;
        int size;
        int i2;
        int size2;
        C0149v c0149v3;
        n nVarF;
        d dVar2;
        n nVar7;
        n nVar8;
        int i3;
        long j2;
        long j3;
        int iB;
        if (!(!this.f4173g.a())) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.".toString());
        }
        long jZ = p031l0.c.z(keyEvent);
        int iG = p031l0.c.G(keyEvent);
        int i4 = 3;
        if (!S1.a.w(iG, 2)) {
            if (S1.a.w(iG, 1)) {
                bVar = this;
                t tVar2 = bVar.f4176j;
                if (tVar2 == null || !tVar2.a(jZ)) {
                    return false;
                }
                t tVar3 = bVar.f4176j;
                if (tVar3 != null) {
                    int iHashCode = Long.hashCode(jZ) * (-862048943);
                    int i5 = iHashCode ^ (iHashCode << 16);
                    int i6 = i5 & 127;
                    int i7 = tVar3.f4942c;
                    int i8 = (i5 >>> 7) & i7;
                    int i9 = 0;
                    loop23: while (true) {
                        long[] jArr = tVar3.a;
                        int i10 = i8 >> 3;
                        int i11 = (i8 & 7) << 3;
                        long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
                        long j5 = (((long) i6) * 72340172838076673L) ^ j4;
                        for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                            if (tVar3.f4941b[iNumberOfTrailingZeros] == jZ) {
                                break loop23;
                            }
                        }
                        if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i9 += 8;
                        i8 = (i8 + i9) & i7;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        tVar3.f4943d--;
                        long[] jArr2 = tVar3.a;
                        int i12 = tVar3.f4942c;
                        int i13 = iNumberOfTrailingZeros >> 3;
                        int i14 = (iNumberOfTrailingZeros & 7) << 3;
                        long j7 = (jArr2[i13] & (~(255 << i14))) | (254 << i14);
                        jArr2[i13] = j7;
                        jArr2[(((iNumberOfTrailingZeros - 7) & i12) + (i12 & 7)) >> 3] = j7;
                    }
                }
            }
            tVar = bVar.f4172f;
            tVarG = p000a0.d.g(tVar);
            if (tVarG != null) {
                nVar7 = tVarG.f3044h;
                if (nVar7.f3055t) {
                    S1.b.Y("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((nVar7.f3047k & 9216) != 0) {
                    nVar3 = null;
                    for (nVar8 = nVar7.f3049m; nVar8 != null; nVar8 = nVar8.f3049m) {
                        i3 = nVar8.f3046j;
                        if ((i3 & 9216) == 0) {
                            if ((i3 & 1024) != 0) {
                                break;
                            }
                            nVar3 = nVar8;
                        }
                    }
                } else {
                    nVar3 = null;
                }
                if (nVar3 == null) {
                    if (tVarG != null) {
                        nVar4 = tVarG.f3044h;
                        if (nVar4.f3055t) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        dT2 = AbstractC0534f.t(tVarG);
                        loop13: while (true) {
                            if (dT2 != null) {
                                F3 = 0;
                                break;
                            }
                            if ((((n) dT2.D.f2000f).f3047k & 8192) != 0) {
                                while (nVar4 != null) {
                                    if ((nVar4.f3046j & 8192) != 0) {
                                        r7 = 0;
                                        F3 = nVar4;
                                        while (F3 != 0) {
                                            if (F3 instanceof p031l0.d) {
                                                break loop13;
                                            }
                                            if ((F3.f3046j & 8192) == 0 && (F3 instanceof AbstractC0541m)) {
                                                n nVar9 = ((AbstractC0541m) F3).f6854v;
                                                ?? dVar3 = r7;
                                                ?? r9 = F3;
                                                int i15 = 0;
                                                while (nVar9 != null) {
                                                    if ((nVar9.f3046j & 8192) != 0) {
                                                        i15++;
                                                        dVar3 = dVar3;
                                                        if (i15 == 1) {
                                                            r9 = nVar9;
                                                        } else {
                                                            if (dVar3 == 0) {
                                                                dVar3 = new d(new n[16]);
                                                            }
                                                            if (r9 != 0) {
                                                                dVar3.b(r9);
                                                                r9 = 0;
                                                            }
                                                            dVar3.b(nVar9);
                                                        }
                                                    }
                                                    nVar9 = nVar9.f3049m;
                                                    r9 = r9;
                                                    dVar3 = dVar3;
                                                }
                                                if (i15 == 1) {
                                                    F3 = r9;
                                                    r7 = dVar3;
                                                } else {
                                                    r7 = dVar3;
                                                }
                                            }
                                            F3 = AbstractC0534f.f(r7);
                                        }
                                    }
                                    nVar4 = nVar4.f3048l;
                                }
                            }
                            dT2 = dT2.t();
                            nVar4 = (dT2 != null || (c0149v2 = dT2.D) == null) ? null : (n0) c0149v2.f1999e;
                        }
                        obj2 = (p031l0.d) F3;
                        if (obj2 != null) {
                            nVar3 = ((n) obj2).f3044h;
                        } else {
                            nVar = tVar.f3044h;
                            if (nVar.f3055t) {
                                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                            }
                            nVar2 = nVar.f3048l;
                            dT = AbstractC0534f.t(tVar);
                            loop17: while (true) {
                                if (dT != null) {
                                    F2 = 0;
                                    break;
                                }
                                if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                                    while (nVar2 != null) {
                                        if ((nVar2.f3046j & 8192) != 0) {
                                            F2 = nVar2;
                                            r6 = 0;
                                            while (F2 != 0) {
                                                if (F2 instanceof p031l0.d) {
                                                    break loop17;
                                                }
                                                if ((F2.f3046j & 8192) == 0 && (F2 instanceof AbstractC0541m)) {
                                                    n nVar10 = ((AbstractC0541m) F2).f6854v;
                                                    ?? dVar4 = r6;
                                                    ?? r10 = F2;
                                                    int i16 = 0;
                                                    while (nVar10 != null) {
                                                        if ((nVar10.f3046j & 8192) != 0) {
                                                            i16++;
                                                            dVar4 = dVar4;
                                                            if (i16 == 1) {
                                                                r10 = nVar10;
                                                            } else {
                                                                if (dVar4 == 0) {
                                                                    dVar4 = new d(new n[16]);
                                                                }
                                                                if (r10 != 0) {
                                                                    dVar4.b(r10);
                                                                    r10 = 0;
                                                                }
                                                                dVar4.b(nVar10);
                                                            }
                                                        }
                                                        nVar10 = nVar10.f3049m;
                                                        r10 = r10;
                                                        dVar4 = dVar4;
                                                    }
                                                    if (i16 == 1) {
                                                        F2 = r10;
                                                        r6 = dVar4;
                                                    } else {
                                                        r6 = dVar4;
                                                    }
                                                }
                                                F2 = AbstractC0534f.f(r6);
                                            }
                                        }
                                        nVar2 = nVar2.f3048l;
                                    }
                                }
                                dT = dT.t();
                                nVar2 = (dT != null || (c0149v = dT.D) == null) ? null : (n0) c0149v.f1999e;
                            }
                            obj = (p031l0.d) F2;
                            if (obj != null) {
                                nVar3 = ((n) obj).f3044h;
                            } else {
                                nVar3 = null;
                            }
                        }
                    } else {
                        nVar = tVar.f3044h;
                        if (nVar.f3055t) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        nVar2 = nVar.f3048l;
                        dT = AbstractC0534f.t(tVar);
                        loop17: while (true) {
                            if (dT != null) {
                                F2 = 0;
                                break;
                            }
                            if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                                while (nVar2 != null) {
                                    if ((nVar2.f3046j & 8192) != 0) {
                                        F2 = nVar2;
                                        r6 = 0;
                                        while (F2 != 0) {
                                            if (F2 instanceof p031l0.d) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((F2.f3046j & 8192) == 0) {
                                            }
                                            F2 = AbstractC0534f.f(r6);
                                        }
                                    }
                                    nVar2 = nVar2.f3048l;
                                }
                            }
                            dT = dT.t();
                            if (dT != null) {
                            }
                        }
                        obj = (p031l0.d) F2;
                        if (obj != null) {
                            nVar3 = ((n) obj).f3044h;
                        } else {
                            nVar3 = null;
                        }
                    }
                }
            } else if (tVarG != null) {
                nVar4 = tVarG.f3044h;
                if (nVar4.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                dT2 = AbstractC0534f.t(tVarG);
                loop13: while (true) {
                    if (dT2 != null) {
                        F3 = 0;
                        break;
                    }
                    if ((((n) dT2.D.f2000f).f3047k & 8192) != 0) {
                        while (nVar4 != null) {
                            if ((nVar4.f3046j & 8192) != 0) {
                                r7 = 0;
                                F3 = nVar4;
                                while (F3 != 0) {
                                    if (F3 instanceof p031l0.d) {
                                        break loop13;
                                        break loop13;
                                    }
                                    if ((F3.f3046j & 8192) == 0) {
                                    }
                                    F3 = AbstractC0534f.f(r7);
                                }
                            }
                            nVar4 = nVar4.f3048l;
                        }
                    }
                    dT2 = dT2.t();
                    if (dT2 != null) {
                    }
                }
                obj2 = (p031l0.d) F3;
                if (obj2 != null) {
                    nVar3 = ((n) obj2).f3044h;
                } else {
                    nVar = tVar.f3044h;
                    if (nVar.f3055t) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    nVar2 = nVar.f3048l;
                    dT = AbstractC0534f.t(tVar);
                    loop17: while (true) {
                        if (dT != null) {
                            F2 = 0;
                            break;
                        }
                        if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                            while (nVar2 != null) {
                                if ((nVar2.f3046j & 8192) != 0) {
                                    F2 = nVar2;
                                    r6 = 0;
                                    while (F2 != 0) {
                                        if (F2 instanceof p031l0.d) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((F2.f3046j & 8192) == 0) {
                                        }
                                        F2 = AbstractC0534f.f(r6);
                                    }
                                }
                                nVar2 = nVar2.f3048l;
                            }
                        }
                        dT = dT.t();
                        if (dT != null) {
                        }
                    }
                    obj = (p031l0.d) F2;
                    if (obj != null) {
                        nVar3 = ((n) obj).f3044h;
                    } else {
                        nVar3 = null;
                    }
                }
            } else {
                nVar = tVar.f3044h;
                if (nVar.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                nVar2 = nVar.f3048l;
                dT = AbstractC0534f.t(tVar);
                loop17: while (true) {
                    if (dT != null) {
                        F2 = 0;
                        break;
                    }
                    if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 8192) != 0) {
                                F2 = nVar2;
                                r6 = 0;
                                while (F2 != 0) {
                                    if (F2 instanceof p031l0.d) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((F2.f3046j & 8192) == 0) {
                                    }
                                    F2 = AbstractC0534f.f(r6);
                                }
                            }
                            nVar2 = nVar2.f3048l;
                        }
                    }
                    dT = dT.t();
                    if (dT != null) {
                    }
                }
                obj = (p031l0.d) F2;
                if (obj != null) {
                    nVar3 = ((n) obj).f3044h;
                } else {
                    nVar3 = null;
                }
            }
            if (nVar3 != null) {
                return false;
            }
            nVar5 = nVar3.f3044h;
            if (nVar5.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            nVar6 = nVar5.f3048l;
            dT3 = AbstractC0534f.t(nVar3);
            arrayList = null;
            while (dT3 != null) {
                if ((((n) dT3.D.f2000f).f3047k & 8192) != 0) {
                    while (nVar6 != null) {
                        if ((nVar6.f3046j & 8192) != 0) {
                            nVarF = nVar6;
                            dVar2 = null;
                            while (nVarF != null) {
                                if (nVarF instanceof p031l0.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nVarF);
                                } else if ((nVarF.f3046j & 8192) == 0 && (nVarF instanceof AbstractC0541m)) {
                                    d dVar5 = dVar2;
                                    n nVar11 = nVarF;
                                    int i17 = 0;
                                    for (n nVar12 = ((AbstractC0541m) nVarF).f6854v; nVar12 != null; nVar12 = nVar12.f3049m) {
                                        if ((nVar12.f3046j & 8192) != 0) {
                                            i17++;
                                            if (i17 == 1) {
                                                nVar11 = nVar12;
                                            } else {
                                                if (dVar5 == null) {
                                                    dVar5 = new d(new n[16]);
                                                }
                                                if (nVar11 != null) {
                                                    dVar5.b(nVar11);
                                                    nVar11 = null;
                                                }
                                                dVar5.b(nVar12);
                                            }
                                        }
                                    }
                                    if (i17 == 1) {
                                        nVarF = nVar11;
                                        dVar2 = dVar5;
                                    } else {
                                        dVar2 = dVar5;
                                    }
                                }
                                nVarF = AbstractC0534f.f(dVar2);
                            }
                        }
                        nVar6 = nVar6.f3048l;
                    }
                }
                dT3 = dT3.t();
                nVar6 = (dT3 != null || (c0149v3 = dT3.D) == null) ? null : (n0) c0149v3.f1999e;
            }
            if (arrayList != null || (size2 = arrayList.size() - 1) < 0) {
                keyEvent2 = keyEvent;
            } else {
                while (true) {
                    int i18 = size2 - 1;
                    keyEvent2 = keyEvent;
                    if (((p031l0.d) arrayList.get(size2)).v(keyEvent2)) {
                        return true;
                    }
                    if (i18 < 0) {
                        break;
                    }
                    size2 = i18;
                }
            }
            F4 = nVar3.f3044h;
            dVar = 0;
            while (F4 != 0) {
                if (F4 instanceof p031l0.d) {
                    if (((p031l0.d) F4).v(keyEvent2)) {
                        return true;
                    }
                } else if ((F4.f3046j & 8192) == 0 && (F4 instanceof AbstractC0541m)) {
                    n nVar13 = ((AbstractC0541m) F4).f6854v;
                    int i19 = 0;
                    F4 = F4;
                    dVar = dVar;
                    while (nVar13 != null) {
                        if ((nVar13.f3046j & 8192) != 0) {
                            i19++;
                            dVar = dVar;
                            if (i19 == 1) {
                                F4 = nVar13;
                            } else {
                                if (dVar == 0) {
                                    dVar = new d(new n[16]);
                                }
                                if (F4 != 0) {
                                    dVar.b(F4);
                                    F4 = 0;
                                }
                                dVar.b(nVar13);
                            }
                        }
                        nVar13 = nVar13.f3049m;
                        F4 = F4;
                        dVar = dVar;
                    }
                    if (i19 == 1) {
                    }
                }
                F4 = AbstractC0534f.f(dVar);
            }
            if (((Boolean) aVar.b()).booleanValue()) {
                return true;
            }
            z2 = true;
            F5 = nVar3.f3044h;
            r8 = 0;
            while (F5 != 0) {
                if (F5 instanceof p031l0.d) {
                    if (((p031l0.d) F5).F(keyEvent2)) {
                        return z2;
                    }
                } else if ((F5.f3046j & 8192) == 0 && (F5 instanceof AbstractC0541m)) {
                    n nVar14 = ((AbstractC0541m) F5).f6854v;
                    ?? dVar6 = r8;
                    int i20 = 0;
                    F5 = F5;
                    while (nVar14 != null) {
                        if ((nVar14.f3046j & 8192) != 0) {
                            i20++;
                            dVar6 = dVar6;
                            if (i20 == 1) {
                                F5 = nVar14;
                            } else {
                                if (dVar6 == 0) {
                                    dVar6 = new d(new n[16]);
                                }
                                if (F5 != 0) {
                                    dVar6.b(F5);
                                    F5 = 0;
                                }
                                dVar6.b(nVar14);
                            }
                        }
                        nVar14 = nVar14.f3049m;
                        F5 = F5;
                        dVar6 = dVar6;
                    }
                    z2 = true;
                    if (i20 == 1) {
                        r8 = dVar6;
                    } else {
                        r8 = dVar6;
                    }
                }
                F5 = AbstractC0534f.f(r8);
                z2 = true;
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            for (i2 = 0; i2 < size; i2++) {
                if (((p031l0.d) arrayList.get(i2)).F(keyEvent2)) {
                    return true;
                }
            }
            return false;
        }
        t tVar4 = this.f4176j;
        if (tVar4 == null) {
            tVar4 = new t(3);
            this.f4176j = tVar4;
        }
        t tVar5 = tVar4;
        int iHashCode2 = Long.hashCode(jZ) * (-862048943);
        int i21 = iHashCode2 ^ (iHashCode2 << 16);
        int i22 = i21 >>> 7;
        int i23 = i21 & 127;
        int i24 = tVar5.f4942c;
        int i25 = i22 & i24;
        int i26 = 0;
        loop0: while (true) {
            long[] jArr3 = tVar5.a;
            int i27 = i25 >> 3;
            int i28 = (i25 & 7) << 3;
            long j8 = (jArr3[i27] >>> i28) | ((jArr3[i27 + 1] << (64 - i28)) & ((-i28) >> 63));
            long j9 = i23;
            j2 = jZ;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            for (long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iB = (i25 + (Long.numberOfTrailingZeros(j11) >> i4)) & i24;
                if (tVar5.f4941b[iB] == j2) {
                    break loop0;
                }
            }
            if ((((~j8) << 6) & j8 & (-9187201950435737472L)) != 0) {
                int iB2 = tVar5.b(i22);
                long j12 = 128;
                if (tVar5.f4944e != 0 || ((tVar5.a[iB2 >> 3] >> ((iB2 & 7) << i4)) & 255) == 254) {
                    j3 = j9;
                    iB = iB2;
                } else {
                    int i29 = tVar5.f4942c;
                    if (i29 <= 8 || Long.compareUnsigned(((long) tVar5.f4943d) * 32, ((long) i29) * 25) > 0) {
                        j3 = j9;
                        int iD = E.d(tVar5.f4942c);
                        long[] jArr4 = tVar5.a;
                        long[] jArr5 = tVar5.f4941b;
                        int i30 = tVar5.f4942c;
                        tVar5.c(iD);
                        long[] jArr6 = tVar5.a;
                        long[] jArr7 = tVar5.f4941b;
                        int i31 = tVar5.f4942c;
                        int i32 = 0;
                        while (i32 < i30) {
                            if (((jArr4[i32 >> 3] >> ((i32 & 7) << 3)) & 255) < 128) {
                                long j13 = jArr5[i32];
                                int iHashCode3 = Long.hashCode(j13) * (-862048943);
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB3 = tVar5.b(i33 >>> 7);
                                long j14 = i33 & 127;
                                int i34 = iB3 >> 3;
                                int i35 = (iB3 & 7) << 3;
                                long j15 = (jArr6[i34] & (~(255 << i35))) | (j14 << i35);
                                jArr6[i34] = j15;
                                jArr6[(((iB3 - 7) & i31) + (i31 & 7)) >> 3] = j15;
                                jArr7[iB3] = j13;
                            }
                            i32++;
                            jArr4 = jArr4;
                            jArr5 = jArr5;
                        }
                    } else {
                        long[] jArr8 = tVar5.a;
                        int i36 = tVar5.f4942c;
                        long[] jArr9 = tVar5.f4941b;
                        E.a(jArr8, i36);
                        int i37 = 0;
                        int iB4 = -1;
                        while (i37 != i36) {
                            int i38 = i37 >> 3;
                            int i39 = (i37 & 7) << 3;
                            long j16 = (jArr8[i38] >> i39) & 255;
                            if (j16 == j12) {
                                iB4 = i37;
                                i37++;
                            } else if (j16 != 254) {
                                i37++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr9[i37]) * (-862048943);
                                int i40 = iHashCode4 ^ (iHashCode4 << 16);
                                int i41 = i40 >>> 7;
                                int iB5 = tVar5.b(i41);
                                int i42 = i41 & i36;
                                if (((iB5 - i42) & i36) / 8 == ((i37 - i42) & i36) / 8) {
                                    jArr8[i38] = (((long) (i40 & 127)) << i39) | (jArr8[i38] & (~(255 << i39)));
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i37++;
                                    jArr9 = jArr9;
                                } else {
                                    long[] jArr10 = jArr9;
                                    int i43 = iB5 >> 3;
                                    long j17 = jArr8[i43];
                                    int i44 = (iB5 & 7) << 3;
                                    if (((j17 >> i44) & 255) == 128) {
                                        jArr8[i43] = ((~(255 << i44)) & j17) | (((long) (i40 & 127)) << i44);
                                        jArr8[i38] = (jArr8[i38] & (~(255 << i39))) | (128 << i39);
                                        jArr10[iB5] = jArr10[i37];
                                        jArr10[i37] = 0;
                                        iB4 = i37;
                                    } else {
                                        jArr8[i43] = (((long) (i40 & 127)) << i44) | (j17 & (~(255 << i44)));
                                        if (iB4 == -1) {
                                            iB4 = E.b(jArr8, i37 + 1, i36);
                                        }
                                        jArr10[iB4] = jArr10[iB5];
                                        jArr10[iB5] = jArr10[i37];
                                        jArr10[i37] = jArr10[iB4];
                                        i37--;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i37++;
                                    jArr9 = jArr10;
                                    j9 = j9;
                                }
                                j12 = 128;
                            }
                        }
                        j3 = j9;
                        tVar5.f4944e = E.c(tVar5.f4942c) - tVar5.f4943d;
                    }
                    iB = tVar5.b(i22);
                }
                tVar5.f4943d++;
                int i45 = tVar5.f4944e;
                long[] jArr11 = tVar5.a;
                int i46 = iB >> 3;
                long j18 = jArr11[i46];
                int i47 = (iB & 7) << 3;
                tVar5.f4944e = i45 - (((j18 >> i47) & 255) == 128 ? 1 : 0);
                int i48 = tVar5.f4942c;
                long j19 = (j18 & (~(255 << i47))) | (j3 << i47);
                jArr11[i46] = j19;
                jArr11[(((iB - 7) & i48) + (i48 & 7)) >> 3] = j19;
                break;
            }
            i26 += 8;
            i25 = (i25 + i26) & i24;
            jZ = j2;
            i4 = 3;
        }
        tVar5.f4941b[iB] = j2;
        bVar = this;
        tVar = bVar.f4172f;
        tVarG = p000a0.d.g(tVar);
        if (tVarG != null) {
            nVar7 = tVarG.f3044h;
            if (nVar7.f3055t) {
                S1.b.Y("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((nVar7.f3047k & 9216) != 0) {
                nVar3 = null;
                while (nVar8 != null) {
                    i3 = nVar8.f3046j;
                    if ((i3 & 9216) == 0) {
                        if ((i3 & 1024) != 0) {
                            break;
                            break;
                        }
                        nVar3 = nVar8;
                    }
                }
            } else {
                nVar3 = null;
            }
            if (nVar3 == null) {
                if (tVarG != null) {
                    nVar4 = tVarG.f3044h;
                    if (nVar4.f3055t) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    dT2 = AbstractC0534f.t(tVarG);
                    loop13: while (true) {
                        if (dT2 != null) {
                            F3 = 0;
                            break;
                        }
                        if ((((n) dT2.D.f2000f).f3047k & 8192) != 0) {
                            while (nVar4 != null) {
                                if ((nVar4.f3046j & 8192) != 0) {
                                    r7 = 0;
                                    F3 = nVar4;
                                    while (F3 != 0) {
                                        if (F3 instanceof p031l0.d) {
                                            break loop13;
                                            break loop13;
                                        }
                                        if ((F3.f3046j & 8192) == 0) {
                                        }
                                        F3 = AbstractC0534f.f(r7);
                                    }
                                }
                                nVar4 = nVar4.f3048l;
                            }
                        }
                        dT2 = dT2.t();
                        if (dT2 != null) {
                        }
                    }
                    obj2 = (p031l0.d) F3;
                    if (obj2 != null) {
                        nVar3 = ((n) obj2).f3044h;
                    } else {
                        nVar = tVar.f3044h;
                        if (nVar.f3055t) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        nVar2 = nVar.f3048l;
                        dT = AbstractC0534f.t(tVar);
                        loop17: while (true) {
                            if (dT != null) {
                                F2 = 0;
                                break;
                            }
                            if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                                while (nVar2 != null) {
                                    if ((nVar2.f3046j & 8192) != 0) {
                                        F2 = nVar2;
                                        r6 = 0;
                                        while (F2 != 0) {
                                            if (F2 instanceof p031l0.d) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((F2.f3046j & 8192) == 0) {
                                            }
                                            F2 = AbstractC0534f.f(r6);
                                        }
                                    }
                                    nVar2 = nVar2.f3048l;
                                }
                            }
                            dT = dT.t();
                            if (dT != null) {
                            }
                        }
                        obj = (p031l0.d) F2;
                        if (obj != null) {
                            nVar3 = ((n) obj).f3044h;
                        } else {
                            nVar3 = null;
                        }
                    }
                } else {
                    nVar = tVar.f3044h;
                    if (nVar.f3055t) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    nVar2 = nVar.f3048l;
                    dT = AbstractC0534f.t(tVar);
                    loop17: while (true) {
                        if (dT != null) {
                            F2 = 0;
                            break;
                        }
                        if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                            while (nVar2 != null) {
                                if ((nVar2.f3046j & 8192) != 0) {
                                    F2 = nVar2;
                                    r6 = 0;
                                    while (F2 != 0) {
                                        if (F2 instanceof p031l0.d) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((F2.f3046j & 8192) == 0) {
                                        }
                                        F2 = AbstractC0534f.f(r6);
                                    }
                                }
                                nVar2 = nVar2.f3048l;
                            }
                        }
                        dT = dT.t();
                        if (dT != null) {
                        }
                    }
                    obj = (p031l0.d) F2;
                    if (obj != null) {
                        nVar3 = ((n) obj).f3044h;
                    } else {
                        nVar3 = null;
                    }
                }
            }
        } else if (tVarG != null) {
            nVar4 = tVarG.f3044h;
            if (nVar4.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            dT2 = AbstractC0534f.t(tVarG);
            loop13: while (true) {
                if (dT2 != null) {
                    F3 = 0;
                    break;
                }
                if ((((n) dT2.D.f2000f).f3047k & 8192) != 0) {
                    while (nVar4 != null) {
                        if ((nVar4.f3046j & 8192) != 0) {
                            r7 = 0;
                            F3 = nVar4;
                            while (F3 != 0) {
                                if (F3 instanceof p031l0.d) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((F3.f3046j & 8192) == 0) {
                                }
                                F3 = AbstractC0534f.f(r7);
                            }
                        }
                        nVar4 = nVar4.f3048l;
                    }
                }
                dT2 = dT2.t();
                if (dT2 != null) {
                }
            }
            obj2 = (p031l0.d) F3;
            if (obj2 != null) {
                nVar3 = ((n) obj2).f3044h;
            } else {
                nVar = tVar.f3044h;
                if (nVar.f3055t) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                nVar2 = nVar.f3048l;
                dT = AbstractC0534f.t(tVar);
                loop17: while (true) {
                    if (dT != null) {
                        F2 = 0;
                        break;
                    }
                    if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f3046j & 8192) != 0) {
                                F2 = nVar2;
                                r6 = 0;
                                while (F2 != 0) {
                                    if (F2 instanceof p031l0.d) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((F2.f3046j & 8192) == 0) {
                                    }
                                    F2 = AbstractC0534f.f(r6);
                                }
                            }
                            nVar2 = nVar2.f3048l;
                        }
                    }
                    dT = dT.t();
                    if (dT != null) {
                    }
                }
                obj = (p031l0.d) F2;
                if (obj != null) {
                    nVar3 = ((n) obj).f3044h;
                } else {
                    nVar3 = null;
                }
            }
        } else {
            nVar = tVar.f3044h;
            if (nVar.f3055t) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            nVar2 = nVar.f3048l;
            dT = AbstractC0534f.t(tVar);
            loop17: while (true) {
                if (dT != null) {
                    F2 = 0;
                    break;
                }
                if ((((n) dT.D.f2000f).f3047k & 8192) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f3046j & 8192) != 0) {
                            F2 = nVar2;
                            r6 = 0;
                            while (F2 != 0) {
                                if (F2 instanceof p031l0.d) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((F2.f3046j & 8192) == 0) {
                                }
                                F2 = AbstractC0534f.f(r6);
                            }
                        }
                        nVar2 = nVar2.f3048l;
                    }
                }
                dT = dT.t();
                if (dT != null) {
                }
            }
            obj = (p031l0.d) F2;
            if (obj != null) {
                nVar3 = ((n) obj).f3044h;
            } else {
                nVar3 = null;
            }
        }
        if (nVar3 != null) {
            return false;
        }
        nVar5 = nVar3.f3044h;
        if (nVar5.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        nVar6 = nVar5.f3048l;
        dT3 = AbstractC0534f.t(nVar3);
        arrayList = null;
        while (dT3 != null) {
            if ((((n) dT3.D.f2000f).f3047k & 8192) != 0) {
                while (nVar6 != null) {
                    if ((nVar6.f3046j & 8192) != 0) {
                        nVarF = nVar6;
                        dVar2 = null;
                        while (nVarF != null) {
                            if (nVarF instanceof p031l0.d) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(nVarF);
                            } else if ((nVarF.f3046j & 8192) == 0) {
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                    }
                    nVar6 = nVar6.f3048l;
                }
            }
            dT3 = dT3.t();
            if (dT3 != null) {
            }
        }
        if (arrayList != null) {
            keyEvent2 = keyEvent;
        } else {
            keyEvent2 = keyEvent;
        }
        F4 = nVar3.f3044h;
        dVar = 0;
        while (F4 != 0) {
            if (F4 instanceof p031l0.d) {
                if (((p031l0.d) F4).v(keyEvent2)) {
                    return true;
                }
            } else if ((F4.f3046j & 8192) == 0) {
            }
            F4 = AbstractC0534f.f(dVar);
        }
        if (((Boolean) aVar.b()).booleanValue()) {
            return true;
        }
        z2 = true;
        F5 = nVar3.f3044h;
        r8 = 0;
        while (F5 != 0) {
            if (F5 instanceof p031l0.d) {
                if (((p031l0.d) F5).F(keyEvent2)) {
                    return z2;
                }
            } else if ((F5.f3046j & 8192) == 0) {
            }
            F5 = AbstractC0534f.f(r8);
            z2 = true;
        }
        if (arrayList != null) {
            return false;
        }
        size = arrayList.size();
        while (i2 < size) {
            if (((p031l0.d) arrayList.get(i2)).F(keyEvent2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r10
  0x0070: PHI (r10v16 a0.p) = (r10v13 a0.p), (r10v20 a0.p) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [L.d] */
    public final Boolean c(int i2, p003b0.d dVar, c cVar) {
        p000a0.t tVar;
        p000a0.t tVar2;
        C0149v c0149v;
        boolean zA;
        p pVar;
        p pVar2;
        p000a0.t tVar3 = this.f4172f;
        p000a0.t tVarG = p000a0.d.g(tVar3);
        int i3 = 4;
        E1.a aVar = this.f4171e;
        if (tVarG != null) {
            k kVar = (k) aVar.b();
            l lVarI0 = tVarG.I0();
            if (p000a0.b.a(i2, 1)) {
                pVar = lVarI0.f3952b;
            } else if (p000a0.b.a(i2, 2)) {
                pVar = lVarI0.f3953c;
            } else if (p000a0.b.a(i2, 5)) {
                pVar = lVarI0.f3954d;
            } else if (p000a0.b.a(i2, 6)) {
                pVar = lVarI0.f3955e;
            } else if (p000a0.b.a(i2, 3)) {
                int iOrdinal = kVar.ordinal();
                if (iOrdinal == 0) {
                    pVar2 = lVarI0.f3958h;
                } else {
                    if (iOrdinal != 1) {
                        throw new C0183q();
                    }
                    pVar2 = lVarI0.f3959i;
                }
                if (pVar2 == p.f3963b) {
                    pVar2 = null;
                }
                if (pVar2 == null) {
                    pVar = lVarI0.f3956f;
                } else {
                    pVar = pVar2;
                }
            } else if (p000a0.b.a(i2, 4)) {
                int iOrdinal2 = kVar.ordinal();
                if (iOrdinal2 == 0) {
                    pVar2 = lVarI0.f3959i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new C0183q();
                    }
                    pVar2 = lVarI0.f3958h;
                }
                if (pVar2 == p.f3963b) {
                    pVar2 = null;
                }
                if (pVar2 == null) {
                    pVar = lVarI0.f3957g;
                } else {
                    pVar = pVar2;
                }
            } else if (p000a0.b.a(i2, 7)) {
                pVar = (p) lVarI0.f3960j.k(new p000a0.b(i2));
            } else {
                if (!p000a0.b.a(i2, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                pVar = (p) lVarI0.f3961k.k(new p000a0.b(i2));
            }
            if (j.a(pVar, p.f3964c)) {
                return null;
            }
            tVar = null;
            if (!j.a(pVar, p.f3963b)) {
                return Boolean.valueOf(pVar.a(cVar));
            }
        } else {
            tVar = null;
            tVarG = null;
        }
        k kVar2 = (k) aVar.b();
        R0.f fVar = new R0.f(tVarG, this, cVar, 4);
        if (p000a0.b.a(i2, 1) ? true : p000a0.b.a(i2, 2)) {
            if (p000a0.b.a(i2, 1)) {
                zA = p000a0.d.k(tVar3, fVar);
            } else {
                if (!p000a0.b.a(i2, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                }
                zA = p000a0.d.a(tVar3, fVar);
            }
            return Boolean.valueOf(zA);
        }
        if (p000a0.b.a(i2, 3) ? true : p000a0.b.a(i2, 4) ? true : p000a0.b.a(i2, 5) ? true : p000a0.b.a(i2, 6)) {
            return p000a0.d.L(i2, fVar, tVar3, dVar);
        }
        if (p000a0.b.a(i2, 7)) {
            int iOrdinal3 = kVar2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new C0183q();
                }
                i3 = 3;
            }
            p000a0.t tVarG2 = p000a0.d.g(tVar3);
            return tVarG2 != null ? p000a0.d.L(i3, fVar, tVarG2, dVar) : tVar;
        }
        if (!p000a0.b.a(i2, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) p000a0.b.b(i2))).toString());
        }
        p000a0.t tVarG3 = p000a0.d.g(tVar3);
        boolean zBooleanValue = false;
        if (tVarG3 == null) {
            tVar2 = tVar;
            break;
        }
        n nVar = tVarG3.f3044h;
        if (!nVar.f3055t) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        n nVar2 = nVar.f3048l;
        D dT = AbstractC0534f.t(tVarG3);
        loop0: while (true) {
            if (dT == null) {
                tVar2 = tVar;
                break;
            }
            if ((((n) dT.D.f2000f).f3047k & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f3046j & 1024) != 0) {
                        n nVarF = nVar2;
                        ?? dVar2 = tVar;
                        while (nVarF != null) {
                            if (nVarF instanceof p000a0.t) {
                                p000a0.t tVar4 = (p000a0.t) nVarF;
                                if (tVar4.I0().a) {
                                    tVar2 = tVar4;
                                    break loop0;
                                }
                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                n nVar3 = ((AbstractC0541m) nVarF).f6854v;
                                int i4 = 0;
                                dVar2 = dVar2;
                                while (nVar3 != null) {
                                    if ((nVar3.f3046j & 1024) != 0) {
                                        i4++;
                                        dVar2 = dVar2;
                                        if (i4 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new d(new n[16]);
                                            }
                                            if (nVarF != null) {
                                                dVar2.b(nVarF);
                                                nVarF = tVar;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                    nVar3 = nVar3.f3049m;
                                    dVar2 = dVar2;
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarF = AbstractC0534f.f(dVar2);
                        }
                    }
                    nVar2 = nVar2.f3048l;
                }
            }
            dT = dT.t();
            nVar2 = (dT == null || (c0149v = dT.D) == null) ? tVar : (n0) c0149v.f1999e;
        }
        if (tVar2 != null && !tVar2.equals(tVar3)) {
            zBooleanValue = ((Boolean) fVar.k(tVar2)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final boolean d(int i2) {
        u uVar = new u();
        uVar.f805h = Boolean.FALSE;
        Boolean boolC = c(i2, (p003b0.d) this.f4170d.b(), new C0078i0(i2, 2, uVar));
        if (boolC == null || uVar.f805h == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (boolC.equals(bool) && j.a(uVar.f805h, bool)) {
            return true;
        }
        if (!(p000a0.b.a(i2, 1) ? true : p000a0.b.a(i2, 2))) {
            return ((Boolean) this.f4168b.k(new p000a0.b(i2))).booleanValue();
        }
        if (!a(i2, false, false)) {
            return false;
        }
        Boolean boolC2 = c(i2, null, new p000a0.j(i2, 0));
        return boolC2 != null ? boolC2.booleanValue() : false;
    }
}
