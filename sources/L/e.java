package L;

import p050s1.m;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f2164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f2165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2169o;
    public long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f2171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ f f2172s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, p062w1.d dVar) {
        super(dVar);
        this.f2172s = fVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((e) l((K1.h) obj, (p062w1.d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        e eVar = new e(this.f2172s, dVar);
        eVar.f2171r = obj;
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:19:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            x1.a r1 = p065x1.a.f7495h
            int r2 = r0.f2170q
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2c
            if (r2 != r3) goto L24
            int r2 = r0.f2169o
            int r6 = r0.f2168n
            long r7 = r0.p
            int r9 = r0.f2167m
            int r10 = r0.f2166l
            long[] r11 = r0.f2165k
            java.lang.Object[] r12 = r0.f2164j
            java.lang.Object r13 = r0.f2171r
            K1.h r13 = (K1.h) r13
            S0.h.R(r21)
            goto L88
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2c:
            S0.h.R(r21)
            java.lang.Object r2 = r0.f2171r
            K1.h r2 = (K1.h) r2
            L.f r6 = r0.f2172s
            i.B r6 = r6.f2173h
            java.lang.Object[] r7 = r6.f4886b
            long[] r6 = r6.a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L96
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L91
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r2 >= r6) goto L8b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L88
            int r4 = r9 << 3
            int r4 = r4 + r2
            r4 = r12[r4]
            r0.f2171r = r13
            r0.f2164j = r12
            r0.f2165k = r11
            r0.f2166l = r10
            r0.f2167m = r9
            r0.p = r7
            r0.f2168n = r6
            r0.f2169o = r2
            r0.f2170q = r3
            r13.b(r4, r0)
            return r1
        L88:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L62
        L8b:
            if (r6 != r5) goto L96
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L91:
            if (r9 == r8) goto L96
            int r9 = r9 + 1
            goto L41
        L96:
            s1.m r0 = p050s1.m.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: L.e.o(java.lang.Object):java.lang.Object");
    }
}
