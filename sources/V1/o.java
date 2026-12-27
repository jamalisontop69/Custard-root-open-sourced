package V1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ W1.r f3140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f3141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3142o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(InterfaceC0119f0 interfaceC0119f0, W1.r rVar, Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3140m = rVar;
        this.f3141n = context;
        this.f3142o = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) throws Throwable {
        ((o) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
        return p065x1.a.f7495h;
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new o(this.f3142o, this.f3140m, this.f3141n, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005c -> B:24:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r10.f3139l
            r2 = 0
            android.content.Context r3 = r10.f3141n
            r4 = 3
            r5 = 2
            r6 = 1
            J.f0 r7 = r10.f3142o
            if (r1 == 0) goto L28
            if (r1 == r6) goto L24
            if (r1 == r5) goto L20
            if (r1 != r4) goto L18
            S0.h.R(r11)
            goto L5f
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L20:
            S0.h.R(r11)
            goto L4f
        L24:
            S0.h.R(r11)
            goto L3b
        L28:
            S0.h.R(r11)
            T1.d r11 = M1.G.f2211b
            V1.n r1 = new V1.n
            r1.<init>(r3, r2)
            r10.f3139l = r6
            java.lang.Object r11 = M1.A.w(r11, r1, r10)
            if (r11 != r0) goto L3b
            return r0
        L3b:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L44
            Y1.Q r11 = Y1.Q.ADB
            r7.setValue(r11)
        L44:
            r10.f3139l = r5
            r8 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = M1.A.e(r8, r10)
            if (r11 != r0) goto L4f
            return r0
        L4f:
            T1.d r11 = M1.G.f2211b
            V1.m r1 = new V1.m
            r1.<init>(r3, r2)
            r10.f3139l = r4
            java.lang.Object r11 = M1.A.w(r11, r1, r10)
            if (r11 != r0) goto L5f
            return r0
        L5f:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L44
            java.lang.Object r11 = r7.getValue()
            Y1.Q r11 = (Y1.Q) r11
            Y1.Q r1 = Y1.Q.ROOT
            if (r11 != r1) goto L44
            W1.r r11 = r10.f3140m
            boolean r1 = r11.t()
            if (r1 != 0) goto L44
            W1.o r11 = r11.r()
            W1.o r1 = W1.o.f3235i
            if (r11 == r1) goto L44
            Y1.Q r11 = Y1.Q.ADB
            r7.setValue(r11)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.o.o(java.lang.Object):java.lang.Object");
    }
}
