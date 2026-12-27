package C;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p068y1.h implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.c f270l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E1.c cVar, p062w1.d dVar) {
        super(dVar);
        this.f270l = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((C) l((p037n0.D) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C c2 = new C(this.f270l, dVar);
        c2.f269k = obj;
        return c2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r5) {
        /*
            r4 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r4.f268j
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r4.f269k
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r5)
            goto L2e
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            S0.h.R(r5)
            java.lang.Object r5 = r4.f269k
            n0.D r5 = (p037n0.D) r5
            r1 = r5
        L21:
            n0.j r5 = p037n0.j.f5706h
            r4.f269k = r1
            r4.f268j = r2
            java.lang.Object r5 = r1.a(r5, r4)
            if (r5 != r0) goto L2e
            return r0
        L2e:
            n0.i r5 = (p037n0.i) r5
            boolean r5 = K1.j.I(r5)
            r5 = r5 ^ r2
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            E1.c r3 = r4.f270l
            r3.k(r5)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C.o(java.lang.Object):java.lang.Object");
    }
}
