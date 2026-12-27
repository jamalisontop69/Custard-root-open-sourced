package p030l;

import E1.e;
import J.C0114d;
import M1.A;
import M1.InterfaceC0190y;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f5254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f5256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k0 f5257o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, d dVar) {
        super(2, dVar);
        this.f5257o = k0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((i0) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        i0 i0Var = new i0(this.f5257o, dVar);
        i0Var.f5256n = obj;
        return i0Var;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        float fJ;
        InterfaceC0190y interfaceC0190y;
        a aVar = a.f7495h;
        int i2 = this.f5255m;
        if (i2 == 0) {
            h.R(obj);
            InterfaceC0190y interfaceC0190y2 = (InterfaceC0190y) this.f5256n;
            fJ = AbstractC0377e.j(interfaceC0190y2.z());
            interfaceC0190y = interfaceC0190y2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fJ = this.f5254l;
            interfaceC0190y = (InterfaceC0190y) this.f5256n;
            h.R(obj);
        }
        while (A.m(interfaceC0190y)) {
            H.e eVar = new H.e(this.f5257o, fJ);
            this.f5256n = interfaceC0190y;
            this.f5254l = fJ;
            this.f5255m = 1;
            if (C0114d.G(v()).A(eVar, this) == aVar) {
                return aVar;
            }
        }
        return m.a;
    }
}
