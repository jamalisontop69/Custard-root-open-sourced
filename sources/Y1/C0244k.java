package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import android.os.Handler;

/* JADX INFO: renamed from: Y1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0244k extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3690n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3691o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Context f3692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Handler f3693r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ T.q f3695t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0244k(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, Context context, Handler handler, InterfaceC0119f0 interfaceC0119f4, T.q qVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3689m = interfaceC0119f0;
        this.f3690n = interfaceC0119f1;
        this.f3691o = interfaceC0119f2;
        this.p = interfaceC0119f3;
        this.f3692q = context;
        this.f3693r = handler;
        this.f3694s = interfaceC0119f4;
        this.f3695t = qVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0244k) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0244k(this.f3689m, this.f3690n, this.f3691o, this.p, this.f3692q, this.f3693r, this.f3694s, this.f3695t, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0031 -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r10.f3688l
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            S0.h.R(r11)
            goto L34
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L15:
            S0.h.R(r11)
            J.f0 r11 = r10.f3689m
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L29
            s1.m r10 = p050s1.m.a
            return r10
        L29:
            r10.f3688l = r2
            r3 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = M1.A.e(r3, r10)
            if (r11 != r0) goto L34
            return r0
        L34:
            J.f0 r11 = r10.f3690n
            java.lang.Object r11 = r11.getValue()
            java.lang.String r11 = (java.lang.String) r11
            if (r11 != 0) goto L29
            J.f0 r11 = r10.f3691o
            boolean r11 = S1.b.d(r11)
            if (r11 != 0) goto L29
            J.f0 r6 = r10.f3694s
            T.q r7 = r10.f3695t
            J.f0 r3 = r10.f3691o
            J.f0 r4 = r10.p
            android.content.Context r8 = r10.f3692q
            J.f0 r5 = r10.f3690n
            android.os.Handler r9 = r10.f3693r
            S1.b.c(r3, r4, r5, r6, r7, r8, r9)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0244k.o(java.lang.Object):java.lang.Object");
    }
}
