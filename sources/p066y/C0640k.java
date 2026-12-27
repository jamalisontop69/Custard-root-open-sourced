package p066y;

import A.F;
import C.H;
import C.Y;
import E1.e;
import I0.A;
import I0.m;
import J.InterfaceC0119f0;
import J.T0;
import J.W0;
import M1.InterfaceC0190y;
import Q1.l;
import S0.h;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: y.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0640k extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ T f7705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W0 f7706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ A f7707o;
    public final /* synthetic */ Y p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ m f7708q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0640k(T t2, InterfaceC0119f0 interfaceC0119f0, A a, Y y2, m mVar, d dVar) {
        super(2, dVar);
        this.f7705m = t2;
        this.f7706n = interfaceC0119f0;
        this.f7707o = a;
        this.p = y2;
        this.f7708q = mVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0640k) l((InterfaceC0190y) obj, (d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        A a = this.f7707o;
        return new C0640k(this.f7705m, (InterfaceC0119f0) this.f7706n, a, this.p, this.f7708q, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        a aVar = a.f7495h;
        int i2 = this.f7704l;
        T t2 = this.f7705m;
        try {
            if (i2 == 0) {
                h.R(obj);
                F f2 = new F(new T0(new H((InterfaceC0119f0) this.f7706n, 8), null), 9);
                l lVar = new l(t2, this.f7707o, this.p, this.f7708q, 2);
                this.f7704l = 1;
                if (f2.g(lVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                h.R(obj);
            }
            O.g(t2);
            return p050s1.m.a;
        } catch (Throwable th) {
            O.g(t2);
            throw th;
        }
    }
}
