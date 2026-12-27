package V1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f3147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ W1.r f3148o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(InterfaceC0119f0 interfaceC0119f0, W1.r rVar, Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3147n = context;
        this.f3148o = rVar;
        this.p = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((q) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new q(this.p, this.f3148o, this.f3147n, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062 A[PHI: r1
  0x0062: PHI (r1v6 int) = (r1v5 int), (r1v8 int) binds: [B:16:0x005a, B:32:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:22:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r7.f3146m
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            int r1 = r7.f3145l
            S0.h.R(r8)
            goto L77
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            S0.h.R(r8)
            goto L5a
        L1f:
            S0.h.R(r8)
            J.f0 r8 = r7.p
            java.lang.Object r8 = r8.getValue()
            V1.H r8 = (V1.H) r8
            boolean r8 = r8.f3082h
            if (r8 == 0) goto L47
            J.n0 r8 = Z1.d.a
            android.content.Context r8 = r7.f3147n
            java.lang.String r1 = "context"
            F1.j.e(r8, r1)
            android.content.Context r8 = r8.getApplicationContext()
            F1.j.b(r8)
            W1.d r1 = new W1.d
            r5 = 6
            r1.<init>(r8, r5)
            Z1.d.a(r8, r1)
        L47:
            T1.d r8 = M1.G.f2211b
            V1.p r1 = new V1.p
            android.content.Context r5 = r7.f3147n
            r6 = 0
            r1.<init>(r5, r6)
            r7.f3146m = r4
            java.lang.Object r8 = M1.A.w(r8, r1, r7)
            if (r8 != r0) goto L5a
            return r0
        L5a:
            W1.r r8 = r7.f3148o
            android.content.Context r1 = r7.f3147n
            r8.u(r1)
            r1 = r2
        L62:
            W1.r r8 = r7.f3148o
            boolean r8 = r8.t()
            if (r8 != 0) goto Lba
            r7.f3145l = r1
            r7.f3146m = r3
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r8 = M1.A.e(r5, r7)
            if (r8 != r0) goto L77
            return r0
        L77:
            W1.r r8 = r7.f3148o
            android.content.Context r5 = r7.f3147n
            r8.u(r5)
            int r1 = r1 + r4
            android.content.Context r8 = r7.f3147n
            V1.H r8 = S1.b.M(r8)
            r5 = 4
            if (r1 != r5) goto Lb6
            boolean r8 = r8.a
            if (r8 == 0) goto Lb6
            W1.r r8 = r7.f3148o
            W1.o r8 = r8.r()
            W1.o r5 = W1.o.f3234h
            if (r8 != r5) goto Lb6
            W1.r r8 = r7.f3148o
            java.lang.String r8 = r8.q()
            if (r8 != 0) goto Lb6
            android.content.Context r8 = r7.f3147n
            android.content.Context r8 = r8.getApplicationContext()
            S0.h.a = r8
            W1.r r8 = r7.f3148o
            android.content.Context r5 = r7.f3147n
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "getApplicationContext(...)"
            F1.j.d(r5, r6)
            r8.I(r5, r2)
        Lb6:
            r8 = 60
            if (r1 <= r8) goto L62
        Lba:
            s1.m r7 = p050s1.m.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.q.o(java.lang.Object):java.lang.Object");
    }
}
