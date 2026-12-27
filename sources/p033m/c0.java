package p033m;

import E1.e;
import F1.j;
import M1.C0187v;
import M1.InterfaceC0190y;
import M1.Y;
import S0.h;
import U1.a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p039o.C0455n;
import p050s1.m;
import p062w1.d;
import p062w1.g;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f5459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f5460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f5461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d0 f5462o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f5463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a0 f5464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ d0 f5465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e f5466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f5467u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(a0 a0Var, d0 d0Var, C0455n c0455n, Object obj, d dVar) {
        super(2, dVar);
        this.f5464r = a0Var;
        this.f5465s = d0Var;
        this.f5466t = c0455n;
        this.f5467u = obj;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((c0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        c0 c0Var = new c0(this.f5464r, this.f5465s, (C0455n) this.f5466t, this.f5467u, dVar);
        c0Var.f5463q = obj;
        return c0Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        b0 b0Var;
        d0 d0Var;
        e eVar;
        Object obj2;
        a aVar;
        d0 d0Var2;
        Throwable th;
        b0 b0Var2;
        a aVar2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        p065x1.a aVar3 = p065x1.a.f7495h;
        ?? r2 = this.p;
        try {
            try {
                if (r2 == 0) {
                    h.R(obj);
                    g gVarN = ((InterfaceC0190y) this.f5463q).z().n(C0187v.f2280i);
                    j.b(gVarN);
                    b0Var = new b0(this.f5464r, (Y) gVarN);
                    loop2: while (true) {
                        d0Var = this.f5465s;
                        AtomicReference atomicReference3 = d0Var.a;
                        b0 b0Var3 = (b0) atomicReference3.get();
                        if (b0Var3 != null && b0Var.a.compareTo(b0Var3.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(b0Var3, b0Var)) {
                                if (b0Var3 != null) {
                                    b0Var3.f5454b.a(new J.Y("Mutation interrupted", 4));
                                }
                                this.f5463q = b0Var;
                                U1.d dVar = d0Var.f5474b;
                                this.f5459l = dVar;
                                eVar = this.f5466t;
                                this.f5460m = eVar;
                                Object obj3 = this.f5467u;
                                this.f5461n = obj3;
                                this.f5462o = d0Var;
                                this.p = 1;
                                if (dVar.c(null, this) != aVar3) {
                                    obj2 = obj3;
                                    aVar = dVar;
                                    break loop2;
                                }
                                return aVar3;
                            }
                        } while (atomicReference3.get() == b0Var3);
                    }
                } else {
                    if (r2 != 1) {
                        if (r2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        d0Var2 = (d0) this.f5460m;
                        a aVar4 = this.f5459l;
                        b0Var2 = (b0) this.f5463q;
                        try {
                            h.R(obj);
                            aVar2 = aVar4;
                            atomicReference2 = d0Var2.a;
                            while (!atomicReference2.compareAndSet(b0Var2, null) && atomicReference2.get() == b0Var2) {
                            }
                            ((U1.d) aVar2).d(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = d0Var2.a;
                            while (!atomicReference.compareAndSet(b0Var2, null)) {
                            }
                            throw th;
                        }
                    }
                    d0 d0Var3 = this.f5462o;
                    obj2 = this.f5461n;
                    e eVar2 = (e) this.f5460m;
                    a aVar5 = this.f5459l;
                    b0 b0Var4 = (b0) this.f5463q;
                    h.R(obj);
                    d0Var = d0Var3;
                    b0Var = b0Var4;
                    eVar = eVar2;
                    aVar = aVar5;
                }
                this.f5463q = b0Var;
                this.f5459l = aVar;
                this.f5460m = d0Var;
                this.f5461n = null;
                this.f5462o = null;
                this.p = 2;
                Object objI = eVar.i(obj2, this);
                if (objI == aVar3) {
                    return aVar3;
                }
                d0Var2 = d0Var;
                obj = objI;
                b0Var2 = b0Var;
                aVar2 = aVar;
                atomicReference2 = d0Var2.a;
                while (!atomicReference2.compareAndSet(b0Var2, null)) {
                }
                ((U1.d) aVar2).d(null);
                return obj;
            } catch (Throwable th3) {
                d0Var2 = d0Var;
                th = th3;
                b0Var2 = b0Var;
                atomicReference = d0Var2.a;
                while (!atomicReference.compareAndSet(b0Var2, null) && atomicReference.get() == b0Var2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((U1.d) r2).d(null);
            throw th4;
        }
    }
}
