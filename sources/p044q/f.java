package p044q;

import C.K;
import E1.e;
import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import P1.w;
import S0.h;
import java.util.ArrayList;
import p050s1.m;
import p062w1.d;
import p065x1.a;
import p068y1.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f6124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f6125n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, InterfaceC0119f0 interfaceC0119f0, d dVar) {
        super(2, dVar);
        this.f6124m = jVar;
        this.f6125n = interfaceC0119f0;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((f) l((InterfaceC0190y) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        return new f(this.f6124m, this.f6125n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        a aVar = a.f7495h;
        int i2 = this.f6123l;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h.R(obj);
            return m.a;
        }
        h.R(obj);
        ArrayList arrayList = new ArrayList();
        w wVar = this.f6124m.a;
        K k2 = new K(arrayList, 6, this.f6125n);
        this.f6123l = 1;
        wVar.getClass();
        w.m(wVar, k2, this);
        return aVar;
    }
}
