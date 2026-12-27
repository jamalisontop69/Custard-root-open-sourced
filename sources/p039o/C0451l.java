package p039o;

import E1.e;
import F1.r;
import M1.InterfaceC0190y;
import S0.h;
import java.util.concurrent.CancellationException;
import p030l.AbstractC0377e;
import p030l.C0373a;
import p030l.C0386n;
import p030l.C0395x;
import p030l.C0396y;
import p030l.p0;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: o.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0451l extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f6004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0386n f6005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f6007o;
    public final /* synthetic */ C0453m p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ U f6008q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451l(float f2, C0453m c0453m, C0460p0 c0460p0, d dVar) {
        super(2, dVar);
        this.f6007o = f2;
        this.p = c0453m;
        this.f6008q = c0460p0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0451l) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0451l(this.f6007o, this.p, (C0460p0) this.f6008q, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        float f2;
        C0386n c0386n;
        r rVar;
        Object obj2 = a.f7495h;
        int i2 = this.f6006n;
        if (i2 == 0) {
            h.R(obj);
            f2 = this.f6007o;
            if (Math.abs(f2) > 1.0f) {
                r rVar2 = new r();
                rVar2.f802h = f2;
                r rVar3 = new r();
                C0386n c0386nB = AbstractC0377e.b(f2, 28);
                try {
                    C0453m c0453m = this.p;
                    C0396y c0396y = c0453m.a;
                    C0373a c0373a = new C0373a(rVar3, (C0460p0) this.f6008q, rVar2, c0453m, 2);
                    this.f6004l = rVar2;
                    this.f6005m = c0386nB;
                    this.f6006n = 1;
                    Object objC = AbstractC0377e.c(c0386nB, new C0395x(c0396y, p0.a, c0386nB.f5279i.getValue(), c0386nB.f5280j), Long.MIN_VALUE, c0373a, this);
                    if (objC != obj2) {
                        objC = m.a;
                    }
                    if (objC == obj2) {
                        return obj2;
                    }
                    rVar = rVar2;
                    f2 = rVar.f802h;
                } catch (CancellationException unused) {
                    c0386n = c0386nB;
                    rVar = rVar2;
                    rVar.f802h = ((Number) c0386n.f5278h.f5286b.k(c0386n.f5280j)).floatValue();
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0386n = this.f6005m;
            rVar = this.f6004l;
            try {
                h.R(obj);
            } catch (CancellationException unused2) {
                rVar.f802h = ((Number) c0386n.f5278h.f5286b.k(c0386n.f5280j)).floatValue();
            }
            f2 = rVar.f802h;
        }
        return new Float(f2);
    }
}
