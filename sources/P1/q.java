package P1;

import M1.InterfaceC0190y;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B f2509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0196e f2510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f2511o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(H h2, InterfaceC0196e interfaceC0196e, K k2, Float f2, p062w1.d dVar) {
        super(2, dVar);
        this.f2509m = h2;
        this.f2510n = interfaceC0196e;
        this.f2511o = k2;
        this.p = f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((q) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new q((H) this.f2509m, this.f2510n, (K) this.f2511o, (Float) this.p, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p068y1.a
    public final Object o(Object obj) {
        Object obj2 = p065x1.a.f7495h;
        int i2 = this.f2508l;
        Object obj3 = p050s1.m.a;
        InterfaceC0196e interfaceC0196e = this.f2510n;
        r rVar = this.f2511o;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    S0.h.R(obj);
                    this.f2508l = 3;
                    if (interfaceC0196e.g(rVar, this) == obj2) {
                        return obj2;
                    }
                } else if (i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            S0.h.R(obj);
        } else {
            S0.h.R(obj);
            C c2 = A.a;
            B b2 = this.f2509m;
            if (b2 == c2) {
                this.f2508l = 1;
                if (interfaceC0196e.g(rVar, this) == obj2) {
                    return obj2;
                }
            } else if (b2 == A.f2441b) {
                Q1.y yVarI = ((Q1.b) rVar).i();
                o oVar = new o(2, null);
                this.f2508l = 2;
                if (x.e(yVarI, oVar, this) == obj2) {
                    return obj2;
                }
                this.f2508l = 3;
                if (interfaceC0196e.g(rVar, this) == obj2) {
                    return obj2;
                }
            } else {
                InterfaceC0196e interfaceC0196eC = x.c(b2.a(((Q1.b) rVar).i()));
                p pVar = new p(interfaceC0196e, (K) rVar, (Float) this.p, null);
                this.f2508l = 4;
                int i3 = AbstractC0203l.a;
                C0202k c0202k = new C0202k(pVar, null);
                p062w1.j jVar = p062w1.j.f7487h;
                O1.a aVar = O1.a.f2393h;
                Object objG = new Q1.n(c0202k, interfaceC0196eC, jVar, -2, aVar).k(jVar, 0, aVar).g(Q1.r.f2579h, this);
                if (objG != obj2) {
                    objG = obj3;
                }
                if (objG != obj2) {
                    objG = obj3;
                }
                if (objG == obj2) {
                    return obj2;
                }
            }
        }
        return obj3;
    }
}
