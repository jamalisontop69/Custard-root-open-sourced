package Q1;

import M1.A;
import M1.EnumC0191z;
import M1.G;
import M1.InterfaceC0190y;
import P1.InterfaceC0197f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f2544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0197f f2545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h f2546o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0197f interfaceC0197f, h hVar, p062w1.d dVar) {
        super(2, dVar);
        this.f2545n = interfaceC0197f;
        this.f2546o = hVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((e) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        e eVar = new e(this.f2545n, this.f2546o, dVar);
        eVar.f2544m = obj;
        return eVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2543l;
        p050s1.m mVar = p050s1.m.a;
        if (i2 == 0) {
            S0.h.R(obj);
            InterfaceC0190y interfaceC0190y = (InterfaceC0190y) this.f2544m;
            h hVar = this.f2546o;
            int i3 = hVar.f2554i;
            if (i3 == -3) {
                i3 = -2;
            }
            EnumC0191z enumC0191z = EnumC0191z.f2287j;
            E1.e fVar = new f(hVar, null);
            O1.c cVarA = O1.j.a(i3, 4, hVar.f2555j);
            p062w1.i iVarG = A.g(interfaceC0190y.z(), hVar.f2553h, true);
            T1.e eVar = G.a;
            if (iVarG != eVar && iVarG.n(p062w1.e.f7485h) == null) {
                iVarG = iVarG.j(eVar);
            }
            O1.o oVar = new O1.o(iVarG, cVarA);
            oVar.j0(enumC0191z, oVar, fVar);
            this.f2543l = 1;
            Object objD = P1.x.d(this.f2545n, oVar, true, this);
            if (objD != aVar) {
                objD = mVar;
            }
            if (objD == aVar) {
                return aVar;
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
