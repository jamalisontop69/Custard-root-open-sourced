package p030l;

import E1.c;
import E1.e;
import F1.j;
import M1.C0187v;
import M1.InterfaceC0190y;
import M1.Y;
import S0.h;
import U1.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p050s1.m;
import p062w1.d;
import p062w1.g;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class P extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f5129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f5130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Q f5131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5132o;
    public /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f5133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Q f5134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c f5135s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(int i2, Q q2, c cVar, d dVar) {
        super(2, dVar);
        this.f5133q = i2;
        this.f5134r = q2;
        this.f5135s = cVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((P) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        P p = new P(this.f5133q, this.f5134r, this.f5135s, dVar);
        p.p = obj;
        return p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        O o2;
        Q q2;
        c cVar;
        a aVar;
        Q q4;
        Throwable th;
        O o3;
        a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        p065x1.a aVar3 = p065x1.a.f7495h;
        ?? r2 = this.f5132o;
        try {
            try {
                if (r2 == 0) {
                    h.R(obj);
                    g gVarN = ((InterfaceC0190y) this.p).z().n(C0187v.f2280i);
                    j.b(gVarN);
                    o2 = new O(this.f5133q, (Y) gVarN);
                    loop2: while (true) {
                        q2 = this.f5134r;
                        AtomicReference atomicReference3 = q2.a;
                        O o4 = (O) atomicReference3.get();
                        if (o4 != null) {
                            int i2 = o2.a;
                            int i3 = o4.a;
                            if (i2 == 0 || i3 == 0) {
                                throw null;
                            }
                            if (i2 - i3 < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        do {
                            if (atomicReference3.compareAndSet(o4, o2)) {
                                if (o4 != null) {
                                    o4.f5128b.a(new J.Y("Mutation interrupted", 3));
                                }
                                this.p = o2;
                                U1.d dVar = q2.f5136b;
                                this.f5129l = dVar;
                                c cVar2 = this.f5135s;
                                this.f5130m = cVar2;
                                this.f5131n = q2;
                                this.f5132o = 1;
                                if (dVar.c(null, this) != aVar3) {
                                    cVar = cVar2;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar3;
                            }
                        } while (atomicReference3.get() == o4);
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        q4 = (Q) this.f5130m;
                        a aVar4 = this.f5129l;
                        o3 = (O) this.p;
                        try {
                            h.R(obj);
                            aVar2 = aVar4;
                            atomicReference2 = q4.a;
                            while (!atomicReference2.compareAndSet(o3, null) && atomicReference2.get() == o3) {
                            }
                            ((U1.d) aVar2).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = q4.a;
                            while (!atomicReference.compareAndSet(o3, null) && atomicReference.get() == o3) {
                            }
                            throw th;
                        }
                    }
                    Q q5 = this.f5131n;
                    cVar = (c) this.f5130m;
                    a aVar5 = this.f5129l;
                    O o5 = (O) this.p;
                    h.R(obj);
                    q2 = q5;
                    o2 = o5;
                    aVar = aVar5;
                }
                this.p = o2;
                this.f5129l = aVar;
                this.f5130m = q2;
                this.f5131n = null;
                this.f5132o = 2;
                Object objK = cVar.k(this);
                if (objK == aVar3) {
                    return aVar3;
                }
                q4 = q2;
                obj = objK;
                o3 = o2;
                aVar2 = aVar;
                atomicReference2 = q4.a;
                while (!atomicReference2.compareAndSet(o3, null)) {
                }
                ((U1.d) aVar2).d(null);
                return obj;
            } catch (Throwable th3) {
                q4 = q2;
                th = th3;
                o3 = o2;
                atomicReference = q4.a;
                while (!atomicReference.compareAndSet(o3, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((U1.d) r2).d(null);
            throw th4;
        }
    }
}
