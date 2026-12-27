package Q1;

import M1.A;
import M1.EnumC0191z;
import M1.InterfaceC0190y;
import M1.Y;
import P1.InterfaceC0197f;
import p052t0.AbstractC0534f;
import p066y.O;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC0197f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f2568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2570l;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f2566h = i2;
        this.f2567i = obj;
        this.f2568j = obj2;
        this.f2569k = obj3;
        this.f2570l = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00d6  */
    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        k kVar;
        switch (this.f2566h) {
            case 0:
                if (dVar instanceof k) {
                    kVar = (k) dVar;
                    int i2 = kVar.f2565o;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        kVar.f2565o = i2 - Integer.MIN_VALUE;
                    } else {
                        kVar = new k(this, dVar);
                    }
                } else {
                    kVar = new k(this, dVar);
                }
                Object obj2 = kVar.f2563m;
                p065x1.a aVar = p065x1.a.f7495h;
                int i3 = kVar.f2565o;
                if (i3 == 0) {
                    S0.h.R(obj2);
                    Y y2 = (Y) ((F1.u) this.f2567i).f805h;
                    if (y2 != null) {
                        y2.a(new J.Y("Child of the scoped flow was cancelled", 1));
                        kVar.f2561k = this;
                        kVar.f2562l = obj;
                        kVar.getClass();
                        kVar.f2565o = 1;
                        if (y2.l(kVar) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = kVar.f2562l;
                    this = kVar.f2561k;
                    S0.h.R(obj2);
                }
                ((F1.u) this.f2567i).f805h = A.p((InterfaceC0190y) this.f2568j, null, EnumC0191z.f2288k, new j((n) this.f2569k, (InterfaceC0197f) this.f2570l, obj, null), 1);
                return p050s1.m.a;
            case 1:
                p044q.i iVar = (p044q.i) obj;
                boolean z2 = iVar instanceof p044q.l;
                F1.s sVar = (F1.s) this.f2569k;
                F1.s sVar2 = (F1.s) this.f2568j;
                F1.s sVar3 = (F1.s) this.f2567i;
                boolean z3 = true;
                if (z2) {
                    sVar3.f803h++;
                } else if ((iVar instanceof p044q.m) || (iVar instanceof p044q.k)) {
                    sVar3.f803h--;
                } else if (iVar instanceof p044q.g) {
                    sVar2.f803h++;
                } else if (iVar instanceof p044q.h) {
                    sVar2.f803h--;
                } else if (iVar instanceof p044q.d) {
                    sVar.f803h++;
                } else if (iVar instanceof p044q.e) {
                    sVar.f803h--;
                }
                boolean z4 = false;
                boolean z5 = sVar3.f803h > 0;
                boolean z6 = sVar2.f803h > 0;
                boolean z7 = sVar.f803h > 0;
                p033m.A a = (p033m.A) this.f2570l;
                if (a.f5376v != z5) {
                    a.f5376v = z5;
                    z4 = true;
                }
                if (a.f5377w != z6) {
                    a.f5377w = z6;
                    z4 = true;
                }
                if (a.f5378x != z7) {
                    a.f5378x = z7;
                } else {
                    z3 = z4;
                }
                if (z3) {
                    AbstractC0534f.m(a);
                }
                return p050s1.m.a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                T t2 = (T) this.f2567i;
                if (zBooleanValue && t2.b()) {
                    C.Y y3 = (C.Y) this.f2569k;
                    O.j((I0.A) this.f2568j, t2, y3.l(), (I0.m) this.f2570l, y3.f325b);
                } else {
                    O.g(t2);
                }
                return p050s1.m.a;
        }
    }
}
