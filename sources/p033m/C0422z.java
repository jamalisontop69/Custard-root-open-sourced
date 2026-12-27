package p033m;

import E1.e;
import F1.s;
import M1.InterfaceC0190y;
import P1.w;
import Q1.l;
import S0.h;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: renamed from: m.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0422z extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A f5588m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422z(A a, d dVar) {
        super(2, dVar);
        this.f5588m = a;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0422z) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new C0422z(this.f5588m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        a aVar = a.f7495h;
        int i2 = this.f5587l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
            return m.a;
        }
        h.R(obj);
        s sVar = new s();
        s sVar2 = new s();
        s sVar3 = new s();
        A a = this.f5588m;
        w wVar = a.f5375u.a;
        l lVar = new l(sVar, sVar2, sVar3, a, 1);
        this.f5587l = 1;
        wVar.getClass();
        w.m(wVar, lVar, this);
        return aVar;
    }
}
