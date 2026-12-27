package p002b;

import E1.c;
import F1.k;

/* JADX INFO: loaded from: classes.dex */
public final class t extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f4349j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(A a, int i2) {
        super(1);
        this.f4348i = i2;
        this.f4349j = a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 java.lang.Object, still in use, count: 2, list:
          (r0v7 java.lang.Object) from 0x005a: PHI (r0 I:??) = (r0v4 java.lang.Object), (r0v7 java.lang.Object) binds: [B:22:0x0059, B:32:0x005a] A[DONT_GENERATE, DONT_INLINE]
          (r0v7 java.lang.Object) from 0x0052: CHECK_CAST (b.s) (r0v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // E1.c
    public final java.lang.Object k(java.lang.Object r3) {
        /*
            r2 = this;
            int r0 = r2.f4348i
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            b.b r3 = (p002b.C0295b) r3
            java.lang.String r0 = "backEvent"
            F1.j.e(r3, r0)
            b.A r2 = r2.f4349j
            b.s r3 = r2.f4297c
            if (r3 != 0) goto L31
            t1.j r2 = r2.f4296b
            int r3 = r2.size()
            java.util.ListIterator r2 = r2.listIterator(r3)
        L1c:
            boolean r3 = r2.hasPrevious()
            if (r3 == 0) goto L2e
            java.lang.Object r3 = r2.previous()
            r0 = r3
            b.s r0 = (p002b.s) r0
            boolean r0 = r0.a
            if (r0 == 0) goto L1c
            goto L2f
        L2e:
            r3 = 0
        L2f:
            b.s r3 = (p002b.s) r3
        L31:
            s1.m r2 = p050s1.m.a
            return r2
        L34:
            b.b r3 = (p002b.C0295b) r3
            java.lang.String r0 = "backEvent"
            F1.j.e(r3, r0)
            b.A r2 = r2.f4349j
            t1.j r3 = r2.f4296b
            int r0 = r3.size()
            java.util.ListIterator r3 = r3.listIterator(r0)
        L47:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L59
            java.lang.Object r0 = r3.previous()
            r1 = r0
            b.s r1 = (p002b.s) r1
            boolean r1 = r1.a
            if (r1 == 0) goto L47
            goto L5a
        L59:
            r0 = 0
        L5a:
            b.s r0 = (p002b.s) r0
            b.s r3 = r2.f4297c
            if (r3 == 0) goto L63
            r2.b()
        L63:
            r2.f4297c = r0
            s1.m r2 = p050s1.m.a
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p002b.t.k(java.lang.Object):java.lang.Object");
    }
}
