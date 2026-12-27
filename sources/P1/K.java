package P1;

import M1.C0173g;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class K extends Q1.b implements s, InterfaceC0196e, Q1.p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2461m = AtomicReferenceFieldUpdater.newUpdater(K.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2462l;

    public K(Object obj) {
        this._state$volatile = obj;
    }

    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        if (obj == null) {
            obj = Q1.c.f2542b;
        }
        j(null, obj);
        return p050s1.m.a;
    }

    @Override // P1.r
    public final void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // Q1.b
    public final Q1.d d() {
        return new L();
    }

    @Override // P1.r
    public final boolean e(Object obj) {
        j(null, obj);
        return true;
    }

    @Override // Q1.b
    public final Q1.d[] f() {
        return new L[2];
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e6 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:14:0x0034, B:31:0x007c, B:33:0x0084, B:36:0x008b, B:37:0x008f, B:39:0x0092, B:49:0x00b3, B:52:0x00c3, B:53:0x00dd, B:59:0x00ef, B:56:0x00e6, B:58:0x00ec, B:41:0x0098, B:45:0x009f, B:21:0x004d), top: B:66:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:0: B:53:0x00dd->B:73:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [P1.L] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [Q1.d] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [P1.L] */
    /* JADX WARN: Type inference failed for: r2v7, types: [P1.L] */
    /* JADX WARN: Type inference failed for: r2v8, types: [P1.L] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Q1.b] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [P1.K] */
    /* JADX WARN: Type inference failed for: r8v5, types: [P1.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [P1.K] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00c2 -> B:31:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // P1.InterfaceC0196e
    public final java.lang.Object g(P1.InterfaceC0197f r14, p062w1.d r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: P1.K.g(P1.f, w1.d):java.lang.Object");
    }

    @Override // P1.I
    public final Object getValue() {
        R1.t tVar = Q1.c.f2542b;
        Object obj = f2461m.get(this);
        if (obj == tVar) {
            return null;
        }
        return obj;
    }

    public final boolean j(Object obj, Object obj2) {
        int i2;
        Q1.d[] dVarArr;
        R1.t tVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2461m;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !F1.j.a(obj3, obj)) {
                return false;
            }
            if (F1.j.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i3 = this.f2462l;
            if ((i3 & 1) != 0) {
                this.f2462l = i3 + 2;
                return true;
            }
            int i4 = i3 + 1;
            this.f2462l = i4;
            Q1.d[] dVarArr2 = this.f2538h;
            while (true) {
                L[] lArr = (L[]) dVarArr2;
                if (lArr != null) {
                    for (L l2 : lArr) {
                        if (l2 != null) {
                            AtomicReference atomicReference = l2.a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (tVar = x.f2531c)) {
                                    break;
                                }
                                R1.t tVar2 = x.f2530b;
                                if (obj4 != tVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, tVar2)) {
                                            ((C0173g) obj4).d(p050s1.m.a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, tVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.f2462l;
                    if (i2 == i4) {
                        this.f2462l = i4 + 1;
                        return true;
                    }
                    dVarArr = this.f2538h;
                }
                dVarArr2 = dVarArr;
                i4 = i2;
            }
        }
    }

    @Override // Q1.p
    public final InterfaceC0196e k(p062w1.i iVar, int i2, O1.a aVar) {
        if (((i2 < 0 || i2 >= 2) && i2 != -2) || aVar != O1.a.f2394i) {
            return ((i2 == 0 || i2 == -3) && aVar == O1.a.f2393h) ? this : new Q1.i(this, iVar, i2, aVar);
        }
        return this;
    }
}
