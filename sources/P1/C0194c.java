package P1;

import J.C0144s0;
import J.W0;
import p030l.k0;

/* JADX INFO: renamed from: P1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0194c implements InterfaceC0197f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2473k;

    public C0194c(F1.q qVar, InterfaceC0197f interfaceC0197f, E1.e eVar) {
        this.f2470h = 1;
        this.f2472j = qVar;
        this.f2471i = interfaceC0197f;
        this.f2473k = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        C0193b c0193b;
        C0201j c0201j;
        boolean zBooleanValue;
        switch (this.f2470h) {
            case 0:
                if (dVar instanceof C0193b) {
                    c0193b = (C0193b) dVar;
                    int i2 = c0193b.f2469m;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0193b.f2469m = i2 - Integer.MIN_VALUE;
                    } else {
                        c0193b = new C0193b(this, dVar);
                    }
                } else {
                    c0193b = new C0193b(this, dVar);
                }
                Object obj2 = c0193b.f2467k;
                p065x1.a aVar = p065x1.a.f7495h;
                int i3 = c0193b.f2469m;
                p050s1.m mVar = p050s1.m.a;
                if (i3 == 0) {
                    S0.h.R(obj2);
                    C0195d c0195d = (C0195d) this.f2472j;
                    Object objK = c0195d.f2475i.k(obj);
                    F1.u uVar = (F1.u) this.f2473k;
                    Object obj3 = uVar.f805h;
                    if (obj3 == Q1.c.f2542b || !((Boolean) c0195d.f2476j.i(obj3, objK)).booleanValue()) {
                        uVar.f805h = objK;
                        c0193b.f2469m = 1;
                        if (((InterfaceC0197f) this.f2471i).a(obj, c0193b) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    S0.h.R(obj2);
                }
                return mVar;
            case 1:
                if (dVar instanceof C0201j) {
                    c0201j = (C0201j) dVar;
                    int i4 = c0201j.f2488o;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0201j.f2488o = i4 - Integer.MIN_VALUE;
                    } else {
                        c0201j = new C0201j(this, dVar);
                    }
                } else {
                    c0201j = new C0201j(this, dVar);
                }
                Object objI = c0201j.f2486m;
                p065x1.a aVar2 = p065x1.a.f7495h;
                int i5 = c0201j.f2488o;
                p050s1.m mVar2 = p050s1.m.a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            obj = c0201j.f2485l;
                            this = c0201j.f2484k;
                            S0.h.R(objI);
                            if (!((Boolean) objI).booleanValue()) {
                                ((F1.q) this.f2472j).f801h = true;
                                c0201j.f2484k = null;
                                c0201j.f2485l = null;
                                c0201j.f2488o = 3;
                                if (((InterfaceC0197f) this.f2471i).a(obj, c0201j) == aVar2) {
                                    return aVar2;
                                }
                            }
                        } else if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    S0.h.R(objI);
                } else {
                    S0.h.R(objI);
                    if (((F1.q) this.f2472j).f801h) {
                        c0201j.f2488o = 1;
                        if (((InterfaceC0197f) this.f2471i).a(obj, c0201j) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        c0201j.f2484k = this;
                        c0201j.f2485l = obj;
                        c0201j.f2488o = 2;
                        objI = ((E1.e) this.f2473k).i(obj, c0201j);
                        if (objI == aVar2) {
                            return aVar2;
                        }
                        if (!((Boolean) objI).booleanValue()) {
                            ((F1.q) this.f2472j).f801h = true;
                            c0201j.f2484k = null;
                            c0201j.f2485l = null;
                            c0201j.f2488o = 3;
                            if (((InterfaceC0197f) this.f2471i).a(obj, c0201j) == aVar2) {
                                return aVar2;
                            }
                        }
                    }
                }
                return mVar2;
            case 2:
                Object objA = Q1.c.a((p062w1.i) this.f2472j, obj, this.f2473k, (Q1.z) this.f2471i, dVar);
                return objA == p065x1.a.f7495h ? objA : p050s1.m.a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    E1.e eVar = (E1.e) ((W0) this.f2471i).getValue();
                    k0 k0Var = (k0) this.f2473k;
                    zBooleanValue = ((Boolean) eVar.i(k0Var.c(), k0Var.f5261d.getValue())).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ((C0144s0) this.f2472j).setValue(Boolean.valueOf(zBooleanValue));
                return p050s1.m.a;
        }
    }

    public /* synthetic */ C0194c(Object obj, Object obj2, Object obj3, int i2) {
        this.f2470h = i2;
        this.f2472j = obj;
        this.f2473k = obj2;
        this.f2471i = obj3;
    }

    public C0194c(InterfaceC0197f interfaceC0197f, p062w1.i iVar) {
        this.f2470h = 2;
        this.f2472j = iVar;
        this.f2473k = R1.a.k(iVar);
        this.f2471i = new Q1.z(interfaceC0197f, null);
    }
}
