package p039o;

import E1.e;
import p037n0.D;
import p037n0.s;
import p050s1.m;
import p062w1.d;
import p068y1.h;

/* JADX INFO: renamed from: o.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0475x0 extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f6087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ s f6088m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475x0(s sVar, d dVar) {
        super(dVar);
        this.f6088m = sVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0475x0) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0475x0 c0475x0 = new C0475x0(this.f6088m, dVar);
        c0475x0.f6087l = obj;
        return c0475x0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r7.f6086k
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f6085j
            java.lang.Object r1 = r7.f6087l
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            S0.h.R(r8)
            java.lang.Object r8 = r7.f6087l
            n0.D r8 = (p037n0.D) r8
            n0.s r1 = r7.f6088m
            long r3 = r1.f5716b
            u0.M0 r1 = r8.e()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.f6087l = r1
            r7.f6085j = r3
            r7.f6086k = r2
            r8 = 3
            java.lang.Object r8 = p039o.U0.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            n0.s r8 = (p037n0.s) r8
            long r5 = r8.f5716b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p039o.C0475x0.o(java.lang.Object):java.lang.Object");
    }
}
