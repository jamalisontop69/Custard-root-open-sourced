package P1;

/* JADX INFO: loaded from: classes.dex */
public final class F extends p068y1.i implements E1.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ InterfaceC0197f f2449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ int f2450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H f2451o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h2, p062w1.d dVar) {
        super(3, dVar);
        this.f2451o = h2;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        F f2 = new F(this.f2451o, (p062w1.d) obj3);
        f2.f2449m = (InterfaceC0197f) obj;
        f2.f2450n = iIntValue;
        return f2.o(p050s1.m.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // p068y1.a
    public final Object o(Object obj) {
        InterfaceC0197f interfaceC0197f;
        z zVar;
        long j2;
        z zVar2;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f2448l;
        H h2 = this.f2451o;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    interfaceC0197f = this.f2449m;
                    S0.h.R(obj);
                    if (h2.f2453b > 0) {
                        zVar = z.f2534i;
                        this.f2449m = interfaceC0197f;
                        this.f2448l = 3;
                        if (interfaceC0197f.a(zVar, this) == aVar) {
                            return aVar;
                        }
                        j2 = h2.f2453b;
                        this.f2449m = interfaceC0197f;
                        this.f2448l = 4;
                        if (M1.A.e(j2, this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i2 == 3) {
                    interfaceC0197f = this.f2449m;
                    S0.h.R(obj);
                    j2 = h2.f2453b;
                    this.f2449m = interfaceC0197f;
                    this.f2448l = 4;
                    if (M1.A.e(j2, this) == aVar) {
                        return aVar;
                    }
                } else if (i2 == 4) {
                    interfaceC0197f = this.f2449m;
                    S0.h.R(obj);
                } else if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zVar2 = z.f2535j;
                this.f2449m = null;
                this.f2448l = 5;
                if (interfaceC0197f.a(zVar2, this) == aVar) {
                    return aVar;
                }
            }
            S0.h.R(obj);
        } else {
            S0.h.R(obj);
            interfaceC0197f = this.f2449m;
            if (this.f2450n > 0) {
                z zVar3 = z.f2533h;
                this.f2448l = 1;
                if (interfaceC0197f.a(zVar3, this) == aVar) {
                    return aVar;
                }
            } else {
                long j3 = h2.a;
                this.f2449m = interfaceC0197f;
                this.f2448l = 2;
                if (M1.A.e(j3, this) == aVar) {
                    return aVar;
                }
                if (h2.f2453b > 0) {
                    zVar = z.f2534i;
                    this.f2449m = interfaceC0197f;
                    this.f2448l = 3;
                    if (interfaceC0197f.a(zVar, this) == aVar) {
                        return aVar;
                    }
                    j2 = h2.f2453b;
                    this.f2449m = interfaceC0197f;
                    this.f2448l = 4;
                    if (M1.A.e(j2, this) == aVar) {
                        return aVar;
                    }
                }
                zVar2 = z.f2535j;
                this.f2449m = null;
                this.f2448l = 5;
                if (interfaceC0197f.a(zVar2, this) == aVar) {
                    return aVar;
                }
            }
        }
        return p050s1.m.a;
    }
}
