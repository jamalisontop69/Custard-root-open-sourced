package A;

import M1.InterfaceC0190y;
import M1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f78l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y f79m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f80n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Y y2, r rVar, p062w1.d dVar) {
        super(2, dVar);
        this.f79m = y2;
        this.f80n = rVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((p) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new p(this.f79m, this.f80n, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r9.f78l
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            A.r r8 = r9.f80n
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r9 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            S0.h.R(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            S0.h.R(r10)
            goto L3a
        L2a:
            S0.h.R(r10)
            M1.Y r10 = r9.f79m
            if (r10 == 0) goto L3a
            r9.f78l = r7
            java.lang.Object r10 = M1.A.c(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            J.j0 r10 = r8.f83b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.h(r1)     // Catch: java.lang.Throwable -> L18
            r9.f78l = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = M1.A.e(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            J.j0 r10 = r8.f83b     // Catch: java.lang.Throwable -> L18
            r10.h(r2)     // Catch: java.lang.Throwable -> L18
            r9.f78l = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = M1.A.e(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            J.j0 r10 = r8.f83b
            r10.h(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: A.p.o(java.lang.Object):java.lang.Object");
    }
}
