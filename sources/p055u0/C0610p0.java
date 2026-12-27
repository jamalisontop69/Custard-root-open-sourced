package p055u0;

import E1.e;
import M1.InterfaceC0190y;
import O1.b;
import O1.c;
import O1.g;
import O1.q;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: u0.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0610p0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f7304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f7305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f7307o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0610p0(c cVar, d dVar) {
        super(2, dVar);
        this.f7307o = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0610p0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0610p0((c) this.f7307o, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #2 {, blocks: (B:21:0x004a, B:23:0x0056), top: B:48:0x004a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x0060, B:14:0x0026, B:30:0x0063, B:31:0x0067, B:32:0x0068, B:13:0x0021, B:21:0x004a, B:23:0x0056), top: B:46:0x0006, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:17:0x0033). Please report as a decompilation issue!!! */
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
            int r1 = r7.f7306n
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            O1.b r1 = r7.f7305m
            O1.q r4 = r7.f7304l
            S0.h.R(r8)     // Catch: java.lang.Throwable -> L12
            goto L33
        L12:
            r7 = move-exception
            goto L6f
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            S0.h.R(r8)
            O1.g r4 = r7.f7307o
            O1.b r8 = r4.iterator()     // Catch: java.lang.Throwable -> L12
            r1 = r8
        L26:
            r7.f7304l = r4     // Catch: java.lang.Throwable -> L12
            r7.f7305m = r1     // Catch: java.lang.Throwable -> L12
            r7.f7306n = r3     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = r1.b(r7)     // Catch: java.lang.Throwable -> L12
            if (r8 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L12
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L12
            if (r8 == 0) goto L69
            java.lang.Object r8 = r1.c()     // Catch: java.lang.Throwable -> L12
            s1.m r8 = (p050s1.m) r8     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicBoolean r8 = p055u0.AbstractC0612q0.f7308b     // Catch: java.lang.Throwable -> L12
            r5 = 0
            r8.set(r5)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r8 = T.n.f2890b     // Catch: java.lang.Throwable -> L12
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r6 = T.n.f2897i     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L5e
            T.b r6 = (T.C0208b) r6     // Catch: java.lang.Throwable -> L5e
            i.B r6 = r6.f2857h     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L60
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> L5e
            if (r6 != r3) goto L60
            r5 = r3
            goto L60
        L5e:
            r7 = move-exception
            goto L67
        L60:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L26
            T.n.a()     // Catch: java.lang.Throwable -> L12
            goto L26
        L67:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L12
            throw r7     // Catch: java.lang.Throwable -> L12
        L69:
            r4.a(r2)
            s1.m r7 = p050s1.m.a
            return r7
        L6f:
            throw r7     // Catch: java.lang.Throwable -> L70
        L70:
            r8 = move-exception
            boolean r0 = r7 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L78
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L78:
            if (r2 != 0) goto L84
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Channel was consumed, consumer had failed"
            r2.<init>(r0)
            r2.initCause(r7)
        L84:
            r4.a(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p055u0.C0610p0.o(java.lang.Object):java.lang.Object");
    }
}
