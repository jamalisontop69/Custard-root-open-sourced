package p039o;

import E1.e;
import F1.u;
import S0.h;
import java.util.List;
import p037n0.D;
import p037n0.i;
import p037n0.k;
import p037n0.r;
import p037n0.s;
import p062w1.d;
import p065x1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    public static final float a = ((float) 0.125d) / 18;

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[LOOP:0: B:22:0x0064->B:26:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x007c A[EDGE_INSN: B:52:0x007c->B:28:0x007c BREAK  A[LOOP:0: B:22:0x0064->B:26:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0057 -> B:21:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(long r12, p037n0.D r14, p062w1.d r15) {
        /*
            boolean r0 = r15 instanceof p039o.C0472w
            if (r0 == 0) goto L13
            r0 = r15
            o.w r0 = (p039o.C0472w) r0
            int r1 = r0.f6075n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6075n = r1
            goto L18
        L13:
            o.w r0 = new o.w
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f6074m
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f6075n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            F1.t r12 = r0.f6073l
            n0.D r13 = r0.f6072k
            S0.h.R(r15)
            r14 = r13
            goto L5a
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            S0.h.R(r15)
            n0.F r15 = r14.f5673l
            n0.i r15 = r15.f5684z
            boolean r15 = d(r15, r12)
            if (r15 == 0) goto L43
            return r4
        L43:
            F1.t r15 = new F1.t
            r15.<init>()
            r15.f804h = r12
            r12 = r15
        L4b:
            r0.f6072k = r14
            r0.f6073l = r12
            r0.f6075n = r3
            n0.j r13 = p037n0.j.f5707i
            java.lang.Object r15 = r14.a(r13, r0)
            if (r15 != r1) goto L5a
            return r1
        L5a:
            n0.i r15 = (p037n0.i) r15
            java.util.List r13 = r15.a
            int r2 = r13.size()
            r5 = 0
            r6 = r5
        L64:
            if (r6 >= r2) goto L7b
            java.lang.Object r7 = r13.get(r6)
            r8 = r7
            n0.s r8 = (p037n0.s) r8
            long r8 = r8.a
            long r10 = r12.f804h
            boolean r8 = p037n0.r.a(r8, r10)
            if (r8 == 0) goto L78
            goto L7c
        L78:
            int r6 = r6 + 1
            goto L64
        L7b:
            r7 = r4
        L7c:
            n0.s r7 = (p037n0.s) r7
            if (r7 != 0) goto L82
            r7 = r4
            goto Lb7
        L82:
            boolean r13 = p037n0.q.c(r7)
            if (r13 == 0) goto Laa
            java.util.List r13 = r15.a
            int r15 = r13.size()
        L8e:
            if (r5 >= r15) goto L9f
            java.lang.Object r2 = r13.get(r5)
            r6 = r2
            n0.s r6 = (p037n0.s) r6
            boolean r6 = r6.f5718d
            if (r6 == 0) goto L9c
            goto La0
        L9c:
            int r5 = r5 + 1
            goto L8e
        L9f:
            r2 = r4
        La0:
            n0.s r2 = (p037n0.s) r2
            if (r2 != 0) goto La5
            goto Lb7
        La5:
            long r5 = r2.a
            r12.f804h = r5
            goto L4b
        Laa:
            long r5 = p037n0.q.h(r7, r3)
            r8 = 0
            boolean r13 = p003b0.c.b(r5, r8)
            r13 = r13 ^ r3
            if (r13 == 0) goto L4b
        Lb7:
            if (r7 == 0) goto Lc0
            boolean r12 = r7.b()
            if (r12 != 0) goto Lc0
            r4 = r7
        Lc0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p039o.C.a(long, n0.D, w1.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final Object b(long j2, D d2, d dVar) {
        C0474x c0474x;
        Object obj;
        s sVar;
        if (dVar instanceof C0474x) {
            c0474x = (C0474x) dVar;
            int i2 = c0474x.f6084n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0474x.f6084n = i2 - Integer.MIN_VALUE;
            } else {
                c0474x = new C0474x(dVar);
            }
        } else {
            c0474x = new C0474x(dVar);
        }
        Object obj2 = c0474x.f6083m;
        Object obj3 = a.f7495h;
        int i3 = c0474x.f6084n;
        try {
            if (i3 == 0) {
                h.R(obj2);
                if (d(d2.f5673l.f5684z, j2)) {
                    return null;
                }
                List list = d2.f5673l.f5684z.a;
                int size = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i4);
                    if (r.a(((s) obj).a, j2)) {
                        break;
                    }
                    i4++;
                }
                sVar = (s) obj;
                if (sVar == null) {
                    return null;
                }
                u uVar = new u();
                u uVar2 = new u();
                uVar2.f805h = sVar;
                long jA = d2.e().a();
                e c0476y = new C0476y(uVar2, uVar, null);
                c0474x.f6081k = sVar;
                c0474x.f6082l = uVar;
                c0474x.f6084n = 1;
                Object objF = d2.f(jA, c0476y, c0474x);
                j2 = objF;
                if (objF == obj3) {
                    return obj3;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u uVar3 = c0474x.f6082l;
                sVar = c0474x.f6081k;
                h.R(obj2);
                j2 = uVar3;
            }
            return null;
        } catch (k unused) {
            s sVar2 = (s) j2.f805h;
            return sVar2 == null ? sVar : sVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(p037n0.D r4, long r5, E1.c r7, p062w1.d r8) {
        /*
            boolean r0 = r8 instanceof p039o.B
            if (r0 == 0) goto L13
            r0 = r8
            o.B r0 = (p039o.B) r0
            int r1 = r0.f5802n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5802n = r1
            goto L18
        L13:
            o.B r0 = new o.B
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f5801m
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f5802n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            E1.c r4 = r0.f5800l
            n0.D r5 = r0.f5799k
            S0.h.R(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            S0.h.R(r8)
        L38:
            r0.f5799k = r4
            r0.f5800l = r7
            r0.f5802n = r3
            java.lang.Object r8 = a(r5, r4, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            n0.s r8 = (p037n0.s) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p037n0.q.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.k(r8)
            long r5 = r8.a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p039o.C.c(n0.D, long, E1.c, w1.d):java.lang.Object");
    }

    public static final boolean d(i iVar, long j2) {
        Object obj;
        List list = iVar.a;
        int size = list.size();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (r.a(((s) obj).a, j2)) {
                break;
            }
            i2++;
        }
        s sVar = (s) obj;
        if (sVar != null && sVar.f5718d) {
            z2 = true;
        }
        return true ^ z2;
    }
}
