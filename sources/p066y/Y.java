package p066y;

import E1.e;
import p037n0.D;
import p037n0.s;
import p050s1.m;
import p062w1.d;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f7585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f7587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ b0 f7588m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(b0 b0Var, d dVar) {
        super(dVar);
        this.f7588m = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((Y) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        Y y2 = new Y(this.f7588m, dVar);
        y2.f7587l = obj;
        return y2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0050 -> B:17:0x0053). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0073
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r12.f7586k
            r2 = 1
            r3 = 2
            y.b0 r4 = r12.f7588m
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            n0.s r1 = r12.f7585j
            java.lang.Object r2 = r12.f7587l
            n0.D r2 = (p037n0.D) r2
            S0.h.R(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L20:
            java.lang.Object r1 = r12.f7587l
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r13)
            goto L3b
        L28:
            S0.h.R(r13)
            java.lang.Object r13 = r12.f7587l
            r1 = r13
            n0.D r1 = (p037n0.D) r1
            r12.f7587l = r1
            r12.f7586k = r2
            java.lang.Object r13 = p039o.U0.c(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            n0.s r13 = (p037n0.s) r13
            long r5 = r13.f5717c
            r4.e()
            r2 = r1
            r1 = r13
        L44:
            r12.f7587l = r2
            r12.f7585j = r1
            r12.f7586k = r3
            n0.j r13 = p037n0.j.f5707i
            java.lang.Object r13 = r2.a(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            n0.i r13 = (p037n0.i) r13
            java.util.List r13 = r13.a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            n0.s r7 = (p037n0.s) r7
            long r8 = r7.a
            long r10 = r1.a
            boolean r8 = p037n0.r.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f5718d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            s1.m r12 = p050s1.m.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p066y.Y.o(java.lang.Object):java.lang.Object");
    }
}
