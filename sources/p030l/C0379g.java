package p030l;

import E1.e;
import J.InterfaceC0119f0;
import J.W0;
import M1.InterfaceC0190y;
import O1.b;
import O1.g;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: l.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0379g extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f5235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5236m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5237n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f5238o;
    public final /* synthetic */ C0376d p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W0 f5239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ W0 f5240r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0379g(g gVar, C0376d c0376d, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, d dVar) {
        super(2, dVar);
        this.f5238o = gVar;
        this.p = c0376d;
        this.f5239q = interfaceC0119f0;
        this.f5240r = interfaceC0119f1;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0379g) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0379g c0379g = new C0379g(this.f5238o, this.p, (InterfaceC0119f0) this.f5239q, (InterfaceC0119f0) this.f5240r, dVar);
        c0379g.f5237n = obj;
        return c0379g;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r15) {
        /*
            r14 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r14.f5236m
            O1.g r2 = r14.f5238o
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            O1.b r1 = r14.f5235l
            java.lang.Object r4 = r14.f5237n
            M1.y r4 = (M1.InterfaceC0190y) r4
            S0.h.R(r15)
            goto L36
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L1d:
            S0.h.R(r15)
            java.lang.Object r15 = r14.f5237n
            M1.y r15 = (M1.InterfaceC0190y) r15
            O1.b r1 = r2.iterator()
            r4 = r15
        L29:
            r14.f5237n = r4
            r14.f5235l = r1
            r14.f5236m = r3
            java.lang.Object r15 = r1.b(r14)
            if (r15 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L6a
            java.lang.Object r15 = r1.c()
            java.lang.Object r5 = r2.t()
            boolean r6 = r5 instanceof O1.i
            r7 = 0
            if (r6 != 0) goto L4c
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r5 != 0) goto L51
            r9 = r15
            goto L52
        L51:
            r9 = r5
        L52:
            l.f r15 = new l.f
            J.W0 r5 = r14.f5239q
            r11 = r5
            J.f0 r11 = (J.InterfaceC0119f0) r11
            J.W0 r5 = r14.f5240r
            r12 = r5
            J.f0 r12 = (J.InterfaceC0119f0) r12
            l.d r10 = r14.p
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r5 = 3
            M1.A.p(r4, r7, r7, r15, r5)
            goto L29
        L6a:
            s1.m r14 = p050s1.m.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p030l.C0379g.o(java.lang.Object):java.lang.Object");
    }
}
