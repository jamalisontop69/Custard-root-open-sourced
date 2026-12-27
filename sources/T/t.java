package T;

import A.I;
import C0.C0037a;
import J.C0114d;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final E1.c a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2916c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p006c0.v f2920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f2922i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f2915b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0037a f2917d = new C0037a(this, 5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I f2918e = new I(this, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L.d f2919f = new L.d(new s[16]);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2923j = -1;

    public t(E1.c cVar) {
        this.a = cVar;
    }

    public static final boolean a(t tVar) {
        boolean z2;
        Set set;
        synchronized (tVar.f2919f) {
            z2 = tVar.f2916c;
        }
        if (z2) {
            return false;
        }
        boolean z3 = false;
        while (true) {
            AtomicReference atomicReference = tVar.f2915b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0114d.x("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z3;
            }
            synchronized (tVar.f2919f) {
                L.d dVar = tVar.f2919f;
                int i2 = dVar.f2163j;
                if (i2 > 0) {
                    Object[] objArr = dVar.f2161h;
                    int i3 = 0;
                    do {
                        z3 = ((s) objArr[i3]).b(set2) || z3;
                        i3++;
                    } while (i3 < i2);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f2919f) {
            L.d dVar = this.f2919f;
            int i2 = dVar.f2163j;
            if (i2 > 0) {
                Object[] objArr = dVar.f2161h;
                int i3 = 0;
                do {
                    s sVar = (s) objArr[i3];
                    ((p021i.y) sVar.f2907e.f23i).a();
                    sVar.f2908f.a();
                    ((p021i.y) sVar.f2913k.f23i).a();
                    sVar.f2914l.clear();
                    i3++;
                } while (i3 < i2);
            }
        }
    }

    public final void c(Object obj, E1.c cVar, E1.a aVar) {
        Object obj2;
        s sVar;
        synchronized (this.f2919f) {
            L.d dVar = this.f2919f;
            int i2 = dVar.f2163j;
            if (i2 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = dVar.f2161h;
            int i3 = 0;
            while (true) {
                obj2 = objArr[i3];
                if (((s) obj2).a == cVar) {
                    break;
                }
                i3++;
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
            }
            sVar = (s) obj2;
            if (sVar == null) {
                F1.j.c(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                F1.x.d(1, cVar);
                sVar = new s(cVar);
                dVar.b(sVar);
            }
        }
        boolean z2 = this.f2921h;
        s sVar2 = this.f2922i;
        long j2 = this.f2923j;
        if (j2 == -1 || j2 == C0114d.A()) {
            try {
                this.f2921h = false;
                this.f2922i = sVar;
                this.f2923j = C0114d.A();
                sVar.a(obj, this.f2918e, aVar);
                return;
            } finally {
                this.f2922i = sVar2;
                this.f2921h = z2;
                this.f2923j = j2;
            }
        }
        C0114d.U("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j2 + "), currentThread={id=" + C0114d.A() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    public final void d() {
        C0037a c0037a = this.f2917d;
        I0.n nVar = n.a;
        n.f(m.f2888k);
        synchronized (n.f2890b) {
            n.f2895g = p053t1.l.r0(n.f2895g, c0037a);
        }
        this.f2920g = new p006c0.v(c0037a, 2);
    }
}
