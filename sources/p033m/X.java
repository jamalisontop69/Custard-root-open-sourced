package p033m;

import E1.e;
import M1.InterfaceC0190y;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class X extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y f5428m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Y y2, d dVar) {
        super(2, dVar);
        this.f5428m = y2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((X) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
        return a.f7495h;
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new X(this.f5428m, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:15:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0048 -> B:21:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0032
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r7.f5427l
            r2 = 2
            r3 = 1
            m.Y r4 = r7.f5428m
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            S0.h.R(r8)
            goto L4b
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            S0.h.R(r8)
            goto L2e
        L1e:
            S0.h.R(r8)
        L21:
            O1.c r8 = r4.f5438L
            if (r8 == 0) goto L2e
            r7.f5427l = r3
            java.lang.Object r8 = r8.c(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            A.F r8 = r4.f5433G
            if (r8 == 0) goto L21
            m.q r8 = p033m.C0414q.f5543l
            r7.f5427l = r2
            w1.i r1 = r7.v()
            J.a0 r1 = J.C0114d.G(r1)
            J.b0 r5 = new J.b0
            r6 = 0
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.A(r5, r7)
            if (r8 != r0) goto L4b
            return r0
        L4b:
            A.F r8 = r4.f5433G
            if (r8 == 0) goto L21
            java.lang.Object r8 = r8.f23i
            android.widget.Magnifier r8 = (android.widget.Magnifier) r8
            r8.update()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p033m.X.o(java.lang.Object):java.lang.Object");
    }
}
