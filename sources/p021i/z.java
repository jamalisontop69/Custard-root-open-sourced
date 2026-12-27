package p021i;

import E1.e;
import p050s1.m;
import p062w1.d;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class z extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public K1.e f4966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f4967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f4968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4969m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4970n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4971o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4972q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4973r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f4974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B f4975t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ K1.e f4976u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B b2, K1.e eVar, d dVar) {
        super(dVar);
        this.f4975t = b2;
        this.f4976u = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((z) l((K1.h) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        z zVar = new z(this.f4975t, this.f4976u, dVar);
        zVar.f4974s = obj;
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f4973r
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.p
            int r6 = r0.f4971o
            long r7 = r0.f4972q
            int r9 = r0.f4970n
            int r10 = r0.f4969m
            long[] r11 = r0.f4968l
            i.B r12 = r0.f4967k
            K1.e r13 = r0.f4966j
            java.lang.Object r14 = r0.f4974s
            K1.h r14 = (K1.h) r14
            S0.h.R(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2f:
            S0.h.R(r22)
            java.lang.Object r2 = r0.f4974s
            K1.h r2 = (K1.h) r2
            i.B r6 = r0.f4975t
            long[] r7 = r6.a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            K1.e r9 = r0.f4976u
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.f2137j = r4
            java.lang.Object[] r5 = r12.f4886b
            r4 = r5[r4]
            r0.f4974s = r14
            r0.f4966j = r13
            r0.f4967k = r12
            r0.f4968l = r11
            r0.f4969m = r10
            r0.f4970n = r9
            r0.f4972q = r7
            r0.f4971o = r6
            r0.p = r2
            r0.f4973r = r3
            r14.b(r4, r0)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            s1.m r0 = p050s1.m.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p021i.z.o(java.lang.Object):java.lang.Object");
    }
}
