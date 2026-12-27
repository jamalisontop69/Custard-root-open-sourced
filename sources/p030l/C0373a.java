package p030l;

import E1.c;
import F1.j;
import F1.k;
import F1.q;
import F1.r;
import F1.u;
import I0.A;
import I0.F;
import I0.n;
import I0.z;
import J.C0135n0;
import J.InterfaceC0119f0;
import J.W0;
import L.d;
import M1.InterfaceC0190y;
import R0.f;
import S0.C0204a;
import p039o.C0453m;
import p039o.U;
import p046r0.Y;
import p050s1.m;
import p054u.C0576w;
import p054u.J;
import p054u.W;
import p066y.C0642m;
import p066y.T;

/* JADX INFO: renamed from: l.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0373a extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f5164k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f5165l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f5166m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0373a(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        super(1);
        this.f5162i = i2;
        this.f5163j = obj;
        this.f5164k = obj2;
        this.f5165l = obj3;
        this.f5166m = obj4;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean z2;
        switch (this.f5162i) {
            case 0:
                C0384l c0384l = (C0384l) obj;
                C0376d c0376d = (C0376d) this.f5163j;
                AbstractC0377e.n(c0384l, c0376d.f5210c);
                C0135n0 c0135n0 = c0384l.f5272e;
                Object objA = C0376d.a(c0376d, c0135n0.getValue());
                boolean zA = j.a(objA, c0135n0.getValue());
                c cVar = (c) this.f5165l;
                if (!zA) {
                    c0376d.f5210c.f5279i.setValue(objA);
                    ((C0386n) this.f5164k).f5279i.setValue(objA);
                    if (cVar != null) {
                        cVar.k(c0376d);
                    }
                    c0384l.a();
                    ((q) this.f5166m).f801h = true;
                } else if (cVar != null) {
                    cVar.k(c0376d);
                }
                return m.a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                W0 w2 = (W0) ((InterfaceC0119f0) this.f5163j).getValue();
                long jLongValue2 = w2 != null ? ((Number) w2.getValue()).longValue() : jLongValue;
                K k2 = (K) this.f5164k;
                long j2 = k2.f5123c;
                d dVar = k2.a;
                InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f5166m;
                int i2 = 0;
                r rVar = (r) this.f5165l;
                if (j2 == Long.MIN_VALUE || rVar.f802h != AbstractC0377e.j(interfaceC0190y.z())) {
                    k2.f5123c = jLongValue;
                    int i3 = dVar.f2163j;
                    if (i3 > 0) {
                        Object[] objArr = dVar.f2161h;
                        int i4 = 0;
                        do {
                            ((H) objArr[i4]).f5115n = true;
                            i4++;
                        } while (i4 < i3);
                    }
                    rVar.f802h = AbstractC0377e.j(interfaceC0190y.z());
                }
                float f2 = rVar.f802h;
                if (f2 == 0.0f) {
                    int i5 = dVar.f2163j;
                    if (i5 > 0) {
                        Object[] objArr2 = dVar.f2161h;
                        do {
                            H h2 = (H) objArr2[i2];
                            h2.f5112k.setValue(h2.f5113l.f5202c);
                            h2.f5115n = true;
                            i2++;
                        } while (i2 < i5);
                    }
                } else {
                    long j3 = (long) ((jLongValue2 - k2.f5123c) / f2);
                    int i6 = dVar.f2163j;
                    if (i6 > 0) {
                        Object[] objArr3 = dVar.f2161h;
                        z2 = true;
                        int i7 = 0;
                        do {
                            H h3 = (H) objArr3[i7];
                            if (!h3.f5114m) {
                                h3.p.f5122b.setValue(Boolean.FALSE);
                                if (h3.f5115n) {
                                    h3.f5115n = false;
                                    h3.f5116o = j3;
                                }
                                long j4 = j3 - h3.f5116o;
                                h3.f5112k.setValue(h3.f5113l.d(j4));
                                h3.f5114m = h3.f5113l.c(j4);
                            }
                            if (!h3.f5114m) {
                                z2 = false;
                            }
                            i7++;
                        } while (i7 < i6);
                    } else {
                        z2 = true;
                    }
                    k2.f5124d.setValue(Boolean.valueOf(!z2));
                }
                return m.a;
            case 2:
                C0384l c0384l2 = (C0384l) obj;
                float fFloatValue = ((Number) c0384l2.f5272e.getValue()).floatValue();
                r rVar2 = (r) this.f5163j;
                float f3 = fFloatValue - rVar2.f802h;
                float fA = ((U) this.f5164k).a(f3);
                rVar2.f802h = ((Number) c0384l2.f5272e.getValue()).floatValue();
                ((r) this.f5165l).f802h = ((Number) c0384l2.a.f5286b.k(c0384l2.f5273f)).floatValue();
                if (Math.abs(f3 - fA) > 0.5f) {
                    c0384l2.a();
                }
                ((C0453m) this.f5166m).getClass();
                return m.a;
            case 3:
                n nVar = new n((C0576w) this.f5164k, (Y) this.f5165l, (W) this.f5166m);
                J j5 = (J) this.f5163j;
                j5.f6948c = nVar;
                return new C0204a(j5, 6);
            default:
                T t2 = (T) this.f5163j;
                if (t2.b()) {
                    u uVar = new u();
                    f fVar = new f(t2.f7553d, t2.f7568t, uVar, 15);
                    A a = (A) this.f5164k;
                    I0.u uVar2 = a.a;
                    uVar2.a((z) this.f5165l, (I0.m) this.f5166m, fVar, t2.f7569u);
                    F f4 = new F(a, uVar2);
                    a.f1644b.set(f4);
                    uVar.f805h = f4;
                    t2.f7554e = f4;
                }
                return new C0642m();
        }
    }
}
