package Y1;

import M1.InterfaceC0190y;
import java.util.List;
import p054u.AbstractC0566l;
import p054u.C0565k;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f3346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p048s.x f3347n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(List list, p048s.x xVar, p062w1.d dVar) {
        super(2, dVar);
        this.f3346m = list;
        this.f3347n = xVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((D) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new D(this.f3346m, this.f3347n, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3345l;
        p050s1.m mVar = p050s1.m.a;
        if (i2 == 0) {
            S0.h.R(obj);
            List list = this.f3346m;
            if (!list.isEmpty()) {
                int iZ = p053t1.m.Z(list);
                this.f3345l = 1;
                A.z zVar = p048s.x.f6464x;
                p048s.x xVar = this.f3347n;
                O0.b bVar = ((p048s.o) xVar.f6469f.getValue()).f6419h;
                float f2 = AbstractC0566l.a;
                p048s.e eVar = xVar.f6468e;
                Object objC = eVar.a.c(p033m.a0.f5448h, new C0565k(iZ, bVar, eVar, 0, null), this);
                if (objC != aVar) {
                    objC = mVar;
                }
                if (objC != aVar) {
                    objC = mVar;
                }
                if (objC != aVar) {
                    objC = mVar;
                }
                if (objC == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return mVar;
    }
}
