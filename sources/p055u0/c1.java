package p055u0;

import E1.e;
import O1.b;
import O1.c;
import O1.g;
import P1.InterfaceC0197f;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f7236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f7238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f7239o;
    public final /* synthetic */ Uri p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ d1 f7240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f7241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Context f7242s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ContentResolver contentResolver, Uri uri, d1 d1Var, c cVar, Context context, d dVar) {
        super(2, dVar);
        this.f7239o = contentResolver;
        this.p = uri;
        this.f7240q = d1Var;
        this.f7241r = cVar;
        this.f7242s = context;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((c1) l((InterfaceC0197f) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        c1 c1Var = new c1(this.f7239o, this.p, this.f7240q, (c) this.f7241r, this.f7242s, dVar);
        c1Var.f7238n = obj;
        return c1Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0042, B:22:0x0052, B:24:0x005a, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007a -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r10.f7237m
            r2 = 2
            r3 = 1
            u0.d1 r4 = r10.f7240q
            android.content.ContentResolver r5 = r10.f7239o
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            O1.b r1 = r10.f7236l
            java.lang.Object r6 = r10.f7238n
            P1.f r6 = (P1.InterfaceC0197f) r6
            S0.h.R(r11)     // Catch: java.lang.Throwable -> L1b
        L19:
            r11 = r6
            goto L42
        L1b:
            r10 = move-exception
            goto L83
        L1d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L25:
            O1.b r1 = r10.f7236l
            java.lang.Object r6 = r10.f7238n
            P1.f r6 = (P1.InterfaceC0197f) r6
            S0.h.R(r11)     // Catch: java.lang.Throwable -> L1b
            goto L52
        L2f:
            S0.h.R(r11)
            java.lang.Object r11 = r10.f7238n
            P1.f r11 = (P1.InterfaceC0197f) r11
            android.net.Uri r1 = r10.p
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            O1.g r1 = r10.f7241r     // Catch: java.lang.Throwable -> L1b
            O1.b r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
        L42:
            r10.f7238n = r11     // Catch: java.lang.Throwable -> L1b
            r10.f7236l = r1     // Catch: java.lang.Throwable -> L1b
            r10.f7237m = r3     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r6 = r1.b(r10)     // Catch: java.lang.Throwable -> L1b
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r9 = r6
            r6 = r11
            r11 = r9
        L52:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1b
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1b
            if (r11 == 0) goto L7d
            r1.c()     // Catch: java.lang.Throwable -> L1b
            android.content.Context r11 = r10.f7242s     // Catch: java.lang.Throwable -> L1b
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1b
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1b
            r10.f7238n = r6     // Catch: java.lang.Throwable -> L1b
            r10.f7236l = r1     // Catch: java.lang.Throwable -> L1b
            r10.f7237m = r2     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r11 = r6.a(r7, r10)     // Catch: java.lang.Throwable -> L1b
            if (r11 != r0) goto L19
            return r0
        L7d:
            r5.unregisterContentObserver(r4)
            s1.m r10 = p050s1.m.a
            return r10
        L83:
            r5.unregisterContentObserver(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p055u0.c1.o(java.lang.Object):java.lang.Object");
    }
}
