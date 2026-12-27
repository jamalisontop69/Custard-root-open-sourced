package C;

import java.util.List;

/* JADX INFO: renamed from: C.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0035y extends p068y1.h implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A.F f441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0023l f442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p066y.b0 f443n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0035y(A.F f2, C0023l c0023l, p066y.b0 b0Var, p062w1.d dVar) {
        super(dVar);
        this.f441l = f2;
        this.f442m = c0023l;
        this.f443n = b0Var;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0035y) l((p037n0.D) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        C0035y c0035y = new C0035y(this.f441l, this.f442m, this.f443n, dVar);
        c0035y.f440k = obj;
        return c0035y;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        p037n0.D d2;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f439j;
        if (i2 != 0) {
            if (i2 == 1) {
                d2 = (p037n0.D) this.f440k;
                S0.h.R(obj);
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S0.h.R(obj);
            }
            return p050s1.m.a;
        }
        S0.h.R(obj);
        d2 = (p037n0.D) this.f440k;
        this.f440k = d2;
        this.f439j = 1;
        obj = K1.j.i(d2, this);
        if (obj == aVar) {
            return aVar;
        }
        p037n0.i iVar = (p037n0.i) obj;
        if (K1.j.I(iVar) && (iVar.f5704c & 33) != 0) {
            List list = iVar.a;
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    this.f440k = null;
                    this.f439j = 2;
                    if (K1.j.j(d2, this.f441l, this.f442m, iVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (!(!((p037n0.s) list.get(i3)).b())) {
                        break;
                    }
                    i3++;
                }
            }
            if (!K1.j.I(iVar)) {
                this.f440k = null;
                this.f439j = 3;
                if (K1.j.k(d2, this.f443n, iVar, this) == aVar) {
                    return aVar;
                }
            }
        } else if (!K1.j.I(iVar)) {
            this.f440k = null;
            this.f439j = 3;
            if (K1.j.k(d2, this.f443n, iVar, this) == aVar) {
                return aVar;
            }
        }
        return p050s1.m.a;
    }
}
