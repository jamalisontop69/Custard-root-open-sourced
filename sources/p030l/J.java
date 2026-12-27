package p030l;

import E1.e;
import F1.r;
import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f5118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f5121o;
    public final /* synthetic */ K p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(InterfaceC0119f0 interfaceC0119f0, K k2, d dVar) {
        super(2, dVar);
        this.f5121o = interfaceC0119f0;
        this.p = k2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((J) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
        return a.f7495h;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        J j2 = new J(this.f5121o, this.p, dVar);
        j2.f5120n = obj;
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:18:0x0095 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006e -> B:11:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0093 -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r11.f5119m
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            F1.r r1 = r11.f5118l
            java.lang.Object r4 = r11.f5120n
            M1.y r4 = (M1.InterfaceC0190y) r4
            S0.h.R(r12)
            r12 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1f:
            F1.r r1 = r11.f5118l
            java.lang.Object r4 = r11.f5120n
            M1.y r4 = (M1.InterfaceC0190y) r4
            S0.h.R(r12)
            r12 = r4
            goto L69
        L2a:
            S0.h.R(r12)
            java.lang.Object r12 = r11.f5120n
            M1.y r12 = (M1.InterfaceC0190y) r12
            F1.r r1 = new F1.r
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f802h = r4
        L3a:
            l.a r4 = new l.a
            J.f0 r6 = r11.f5121o
            l.K r7 = r11.p
            r10 = 1
            r5 = r4
            r8 = r1
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f5120n = r12
            r11.f5118l = r1
            r11.f5119m = r2
            w1.i r5 = r11.v()
            u0.s0 r6 = p055u0.C0615s0.f7331h
            w1.g r5 = r5.n(r6)
            p030l.AbstractC0382j.b(r5)
            w1.i r5 = r11.v()
            J.a0 r5 = J.C0114d.G(r5)
            java.lang.Object r4 = r5.A(r4, r11)
            if (r4 != r0) goto L69
            return r0
        L69:
            float r4 = r1.f802h
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            A.y r4 = new A.y
            r5 = 19
            r4.<init>(r12, r5)
            J.T0 r5 = new J.T0
            r6 = 0
            r5.<init>(r4, r6)
            A.F r4 = new A.F
            r7 = 9
            r4.<init>(r5, r7)
            l.I r5 = new l.I
            r5.<init>(r3, r6)
            r11.f5120n = r12
            r11.f5118l = r1
            r11.f5119m = r3
            java.lang.Object r4 = P1.x.e(r4, r5, r11)
            if (r4 != r0) goto L3a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p030l.J.o(java.lang.Object):java.lang.Object");
    }
}
