package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;

/* JADX INFO: renamed from: Y1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0234f implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3608h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f3612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3615o;
    public final /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f3616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f3617r;

    public /* synthetic */ C0234f(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, Context context, SharedPreferences sharedPreferences, T.q qVar, Handler handler, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5) {
        this.f3609i = interfaceC0119f0;
        this.f3610j = interfaceC0119f1;
        this.f3611k = interfaceC0119f2;
        this.f3613m = interfaceC0119f3;
        this.f3612l = context;
        this.p = sharedPreferences;
        this.f3616q = qVar;
        this.f3617r = handler;
        this.f3614n = interfaceC0119f4;
        this.f3615o = interfaceC0119f5;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:16:0x007b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v4 java.lang.Object, still in use, count: 2, list:
          (r1v4 java.lang.Object) from 0x006f: PHI (r1 I:??) = (r1v1 java.lang.Object), (r1v4 java.lang.Object) binds: [B:12:0x006e, B:26:0x006f] A[DONT_GENERATE, DONT_INLINE]
          (r1v4 java.lang.Object) from 0x0067: CHECK_CAST (W1.h) (r1v4 java.lang.Object)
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
    @Override // E1.a
    public final java.lang.Object b() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.C0234f.b():java.lang.Object");
    }

    public /* synthetic */ C0234f(N0 n2, InterfaceC0190y interfaceC0190y, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, Context context, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6) {
        this.p = n2;
        this.f3616q = interfaceC0190y;
        this.f3609i = interfaceC0119f0;
        this.f3610j = interfaceC0119f1;
        this.f3611k = interfaceC0119f2;
        this.f3612l = context;
        this.f3613m = interfaceC0119f3;
        this.f3614n = interfaceC0119f4;
        this.f3615o = interfaceC0119f5;
        this.f3617r = interfaceC0119f6;
    }
}
