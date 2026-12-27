package S0;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2791m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ z f2792n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(z zVar, p062w1.d dVar) {
        super(2, dVar);
        this.f2792n = zVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((k) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        k kVar = new k(this.f2792n, dVar);
        kVar.f2791m = obj;
        return kVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0046 -> B:14:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x005b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r8.f2790l
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f2791m
            M1.y r1 = (M1.InterfaceC0190y) r1
            S0.h.R(r9)
            goto L49
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L19:
            S0.h.R(r9)
            java.lang.Object r9 = r8.f2791m
            M1.y r9 = (M1.InterfaceC0190y) r9
            r1 = r9
        L21:
            boolean r9 = M1.A.m(r1)
            if (r9 == 0) goto L63
            S0.d r9 = S0.d.f2768k
            r8.f2791m = r1
            r8.f2790l = r2
            w1.i r3 = r8.f7855i
            F1.j.b(r3)
            u0.s0 r4 = p055u0.C0615s0.f7331h
            w1.g r4 = r3.n(r4)
            p030l.AbstractC0382j.b(r4)
            F1.j.b(r3)
            J.a0 r3 = J.C0114d.G(r3)
            java.lang.Object r9 = r3.A(r9, r8)
            if (r9 != r0) goto L49
            return r0
        L49:
            S0.z r9 = r8.f2792n
            int[] r3 = r9.f2829H
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f2832s
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5f
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5f:
            r9.j()
            goto L21
        L63:
            s1.m r8 = p050s1.m.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.k.o(java.lang.Object):java.lang.Object");
    }
}
