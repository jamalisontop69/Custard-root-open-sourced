package p054u;

import E1.c;
import F1.u;
import I0.n;
import O0.a;
import T.j;
import android.os.Trace;
import java.util.List;
import p021i.x;
import p037n0.l;
import p046r0.W;
import p046r0.Y;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class U implements I {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f6971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W f6972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f6976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f6978j;

    public U(n nVar, int i2, long j2, V v2) {
        this.f6978j = nVar;
        this.a = i2;
        this.f6970b = j2;
        this.f6971c = v2;
    }

    @Override // p054u.I
    public final void a() {
        this.f6977i = true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x011b A[Catch: all -> 0x010a, TryCatch #2 {all -> 0x010a, blocks: (B:57:0x00d4, B:59:0x00dc, B:61:0x00e2, B:65:0x00ee, B:67:0x00fa, B:69:0x0107, B:68:0x00fd, B:72:0x010c, B:73:0x0113, B:75:0x011b, B:79:0x012b, B:80:0x0131), top: B:124:0x00d4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x012b A[Catch: all -> 0x010a, LOOP:1: B:73:0x0113->B:79:0x012b, LOOP_END, TryCatch #2 {all -> 0x010a, blocks: (B:57:0x00d4, B:59:0x00dc, B:61:0x00e2, B:65:0x00ee, B:67:0x00fa, B:69:0x0107, B:68:0x00fd, B:72:0x010c, B:73:0x0113, B:75:0x011b, B:79:0x012b, B:80:0x0131), top: B:124:0x00d4 }] */
    public final boolean b(C0555a c0555a) {
        List list;
        List list2;
        if (!c()) {
            return false;
        }
        Object objE = ((InterfaceC0578y) ((C0576w) this.f6978j.a).f7041b.b()).e(this.a);
        boolean z2 = this.f6972d != null;
        V v2 = this.f6971c;
        if (!z2) {
            long jC = (objE == null || v2.a.b(objE) < 0) ? v2.f6980c : v2.a.c(objE);
            long jA = c0555a.a();
            if ((!this.f6977i || jA <= 0) && jC >= jA) {
                return true;
            }
            long jNanoTime = System.nanoTime();
            Trace.beginSection("compose:lazy:prefetch:compose");
            try {
                d();
                Trace.endSection();
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (objE != null) {
                    x xVar = v2.a;
                    int iB = xVar.b(objE);
                    v2.a.e(V.a(v2, jNanoTime2, iB >= 0 ? xVar.f4957c[iB] : 0L), objE);
                }
                v2.f6980c = V.a(v2, jNanoTime2, v2.f6980c);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.f6977i) {
            if (!this.f6975g) {
                if (c0555a.a() <= 0) {
                    return true;
                }
                Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                try {
                    this.f6976h = f();
                    this.f6975g = true;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            j jVar = this.f6976h;
            if (jVar != null) {
                List[] listArr = (List[]) jVar.f2874d;
                int i2 = jVar.a;
                List list3 = (List) jVar.f2873c;
                if (i2 < list3.size()) {
                    if (!(!((U) jVar.f2875e).f6974f)) {
                        throw new IllegalStateException("Should not execute nested prefetch on canceled request".toString());
                    }
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (jVar.a < list3.size()) {
                        try {
                            if (listArr[jVar.a] != null) {
                                list = listArr[jVar.a];
                                F1.j.b(list);
                                while (jVar.f2872b < list.size()) {
                                    if (((U) list.get(jVar.f2872b)).b(c0555a)) {
                                        jVar.f2872b++;
                                    }
                                }
                                jVar.f2872b = 0;
                                jVar.a++;
                            } else if (c0555a.a() > 0) {
                                int i3 = jVar.a;
                                J j2 = (J) list3.get(i3);
                                c cVar = j2.a;
                                if (cVar == null) {
                                    list2 = t.f6911h;
                                } else {
                                    H h2 = new H(j2);
                                    cVar.k(h2);
                                    list2 = h2.a;
                                }
                                listArr[i3] = list2;
                                list = listArr[jVar.a];
                                F1.j.b(list);
                                while (jVar.f2872b < list.size()) {
                                    if (((U) list.get(jVar.f2872b)).b(c0555a)) {
                                        jVar.f2872b++;
                                    }
                                }
                                jVar.f2872b = 0;
                                jVar.a++;
                            }
                            Trace.endSection();
                            return true;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    Trace.endSection();
                }
            }
        }
        if (!this.f6973e) {
            long j3 = this.f6970b;
            int i4 = (int) (3 & j3);
            int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
            if ((((int) (j3 >> 33)) & ((1 << (i5 + 13)) - 1)) - 1 != 0) {
                if ((((1 << (18 - i5)) - 1) & ((int) (j3 >> (i5 + 46)))) - 1 != 0) {
                    long jC2 = (objE == null || v2.f6979b.b(objE) < 0) ? v2.f6981d : v2.f6979b.c(objE);
                    long jA2 = c0555a.a();
                    if ((!this.f6977i || jA2 <= 0) && jC2 >= jA2) {
                        return true;
                    }
                    long jNanoTime3 = System.nanoTime();
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        e(j3);
                        Trace.endSection();
                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                        if (objE != null) {
                            x xVar2 = v2.f6979b;
                            int iB2 = xVar2.b(objE);
                            v2.f6979b.e(V.a(v2, jNanoTime4, iB2 >= 0 ? xVar2.f4957c[iB2] : 0L), objE);
                        }
                        v2.f6981d = V.a(v2, jNanoTime4, v2.f6981d);
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
            }
        }
        return false;
    }

    public final boolean c() {
        if (!this.f6974f) {
            int iA = ((InterfaceC0578y) ((C0576w) this.f6978j.a).f7041b.b()).a();
            int i2 = this.a;
            if (i2 >= 0 && i2 < iA) {
                return true;
            }
        }
        return false;
    }

    @Override // p054u.I
    public final void cancel() {
        if (this.f6974f) {
            return;
        }
        this.f6974f = true;
        W w2 = this.f6972d;
        if (w2 != null) {
            w2.a();
        }
        this.f6972d = null;
    }

    public final void d() {
        if (!c()) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()".toString());
        }
        if (this.f6972d != null) {
            throw new IllegalArgumentException("Request was already composed!".toString());
        }
        n nVar = this.f6978j;
        InterfaceC0578y interfaceC0578y = (InterfaceC0578y) ((C0576w) nVar.a).f7041b.b();
        int i2 = this.a;
        Object objB = interfaceC0578y.b(i2);
        this.f6972d = ((Y) nVar.f1704b).a().g(objB, ((C0576w) nVar.a).a(objB, i2, interfaceC0578y.e(i2)));
    }

    public final void e(long j2) {
        if (!(!this.f6974f)) {
            throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()".toString());
        }
        if (!(!this.f6973e)) {
            throw new IllegalArgumentException("Request was already measured!".toString());
        }
        this.f6973e = true;
        W w2 = this.f6972d;
        if (w2 == null) {
            throw new IllegalArgumentException("performComposition() must be called before performMeasure()".toString());
        }
        int iB = w2.b();
        for (int i2 = 0; i2 < iB; i2++) {
            w2.d(j2, i2);
        }
    }

    public final j f() {
        W w2 = this.f6972d;
        if (w2 == null) {
            throw new IllegalArgumentException("Should precompose before resolving nested prefetch states".toString());
        }
        u uVar = new u();
        w2.c(new l(uVar, 3));
        List list = (List) uVar.f805h;
        if (list == null) {
            return null;
        }
        j jVar = new j();
        jVar.f2875e = this;
        jVar.f2873c = list;
        jVar.f2874d = new List[list.size()];
        if (!list.isEmpty()) {
            return jVar;
        }
        throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states".toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append((Object) a.k(this.f6970b));
        sb.append(", isComposed = ");
        sb.append(this.f6972d != null);
        sb.append(", isMeasured = ");
        sb.append(this.f6973e);
        sb.append(", isCanceled = ");
        sb.append(this.f6974f);
        sb.append(" }");
        return sb.toString();
    }
}
