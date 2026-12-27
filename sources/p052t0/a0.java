package p052t0;

import L.d;
import S1.b;
import V.m;
import V.n;
import Z.e;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import p000a0.c;
import p000a0.f;
import p000a0.t;
import p021i.C;
import p021i.v;
import p027k.C0367m;
import p042p0.a;
import p045r.E;
import p046r0.InterfaceC0521t;
import p054u.C0558d;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static final v a;

    static {
        v vVar = C.a;
        a = new v();
    }

    public static final void a(n nVar) {
        if (nVar.f3055t) {
            b(nVar, -1, 1);
        } else {
            b.Y("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(n nVar, int i2, int i3) {
        if (!(nVar instanceof AbstractC0541m)) {
            c(nVar, i2 & nVar.f3046j, i3);
            return;
        }
        AbstractC0541m abstractC0541m = (AbstractC0541m) nVar;
        c(nVar, abstractC0541m.f6853u & i2, i3);
        int i4 = (~abstractC0541m.f6853u) & i2;
        for (n nVar2 = abstractC0541m.f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
            b(nVar2, i4, i3);
        }
    }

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
    public static final void c(n nVar, int i2, int i3) {
        if (i3 != 0 || nVar.x0()) {
            if ((i2 & 2) != 0 && (nVar instanceof InterfaceC0550w)) {
                AbstractC0534f.n((InterfaceC0550w) nVar);
                if (i3 == 2) {
                    Z zR = AbstractC0534f.r(nVar, 2);
                    zR.f6807w = true;
                    zR.f6799J.b();
                    if (zR.f6801L != null) {
                        if (zR.f6802M != null) {
                            zR.f6802M = null;
                        }
                        zR.m1(null, false);
                        zR.f6803s.R(false);
                    }
                }
            }
            if ((i2 & 128) != 0 && (nVar instanceof InterfaceC0549v) && i3 != 2) {
                AbstractC0534f.t(nVar).B();
            }
            if ((i2 & 256) != 0 && (nVar instanceof InterfaceC0544p) && i3 != 2) {
                D dT = AbstractC0534f.t(nVar);
                K k2 = dT.E;
                if (!k2.f6727e && !k2.f6726d && !dT.f6647M) {
                    C0618u c0618u = (C0618u) G.a(dT);
                    ((d) c0618u.f7360O.f6760e.f88i).b(dT);
                    dT.f6647M = true;
                    c0618u.E(null);
                }
            }
            if ((i2 & 4) != 0 && (nVar instanceof InterfaceC0543o)) {
                AbstractC0534f.m((InterfaceC0543o) nVar);
            }
            if ((i2 & 8) != 0 && (nVar instanceof m0)) {
                AbstractC0534f.o((m0) nVar);
            }
            if ((i2 & 64) != 0 && (nVar instanceof i0)) {
                K k3 = AbstractC0534f.t((i0) nVar).E;
                k3.f6739r.f6720w = true;
                I i4 = k3.f6740s;
                if (i4 != null) {
                    i4.f6684B = true;
                }
            }
            if ((i2 & 1024) != 0 && (nVar instanceof t) && i3 != 2) {
                p000a0.d.q((t) nVar);
            }
            if ((i2 & 2048) != 0 && (nVar instanceof p000a0.n)) {
                p000a0.n nVar2 = (p000a0.n) nVar;
                C0535g.f6832b = null;
                nVar2.k0(C0535g.a);
                if (C0535g.f6832b != null) {
                    if (i3 == 2) {
                        n nVar3 = ((n) nVar2).f3044h;
                        if (!nVar3.f3055t) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        d dVar = new d(new n[16]);
                        n nVar4 = nVar3.f3049m;
                        if (nVar4 == null) {
                            AbstractC0534f.b(dVar, nVar3);
                        } else {
                            dVar.b(nVar4);
                        }
                        while (dVar.l()) {
                            n nVarF = (n) dVar.n(dVar.f2163j - 1);
                            if ((nVarF.f3047k & 1024) == 0) {
                                AbstractC0534f.b(dVar, nVarF);
                            } else {
                                while (nVarF != null) {
                                    if ((nVarF.f3046j & 1024) != 0) {
                                        d dVar2 = null;
                                        while (nVarF != null) {
                                            if (nVarF instanceof t) {
                                                p000a0.d.q((t) nVarF);
                                            } else if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                                int i5 = 0;
                                                for (n nVar5 = ((AbstractC0541m) nVarF).f6854v; nVar5 != null; nVar5 = nVar5.f3049m) {
                                                    if ((nVar5.f3046j & 1024) != 0) {
                                                        i5++;
                                                        if (i5 == 1) {
                                                            nVarF = nVar5;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                dVar2 = new d(new n[16]);
                                                            }
                                                            if (nVarF != null) {
                                                                dVar2.b(nVarF);
                                                                nVarF = null;
                                                            }
                                                            dVar2.b(nVar5);
                                                        }
                                                    }
                                                }
                                                if (i5 == 1) {
                                                }
                                            }
                                            nVarF = AbstractC0534f.f(dVar2);
                                        }
                                        break;
                                    }
                                    nVarF = nVarF.f3049m;
                                }
                            }
                        }
                    } else {
                        f fVar = ((androidx.compose.ui.focus.b) ((C0618u) AbstractC0534f.u(nVar2)).getFocusOwner()).f4173g;
                        fVar.b(fVar.f3939e, nVar2);
                    }
                }
            }
            if ((i2 & 4096) == 0 || !(nVar instanceof c)) {
                return;
            }
            c cVar = (c) nVar;
            f fVar2 = ((androidx.compose.ui.focus.b) ((C0618u) AbstractC0534f.u(cVar)).getFocusOwner()).f4173g;
            fVar2.b(fVar2.f3938d, cVar);
        }
    }

    public static final void d(n nVar) {
        if (nVar.f3055t) {
            b(nVar, -1, 0);
        } else {
            b.Y("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(m mVar) {
        int i2 = mVar instanceof InterfaceC0521t ? 3 : 1;
        if (mVar instanceof e) {
            i2 |= 4;
        }
        if (mVar instanceof AppendedSemanticsElement) {
            i2 |= 8;
        }
        if (mVar instanceof p037n0.v) {
            i2 |= 16;
        }
        if ((mVar instanceof E) || (mVar instanceof p049s0.e)) {
            i2 |= 32;
        }
        if (mVar instanceof C0558d) {
            i2 |= 256;
        }
        return mVar instanceof C0367m ? i2 | 64 : i2;
    }

    public static final int f(n nVar) {
        int i2 = nVar.f3046j;
        if (i2 != 0) {
            return i2;
        }
        Class<?> cls = nVar.getClass();
        v vVar = a;
        int iC = vVar.c(cls);
        if (iC >= 0) {
            return vVar.f4951c[iC];
        }
        int i3 = nVar instanceof InterfaceC0550w ? 3 : 1;
        if (nVar instanceof InterfaceC0543o) {
            i3 |= 4;
        }
        if (nVar instanceof m0) {
            i3 |= 8;
        }
        if (nVar instanceof k0) {
            i3 |= 16;
        }
        if (nVar instanceof p049s0.d) {
            i3 |= 32;
        }
        if (nVar instanceof i0) {
            i3 |= 64;
        }
        if (nVar instanceof InterfaceC0549v) {
            i3 |= 128;
        }
        if (nVar instanceof InterfaceC0544p) {
            i3 |= 256;
        }
        if (nVar instanceof t) {
            i3 |= 1024;
        }
        if (nVar instanceof p000a0.n) {
            i3 |= 2048;
        }
        if (nVar instanceof c) {
            i3 |= 4096;
        }
        if (nVar instanceof p031l0.d) {
            i3 |= 8192;
        }
        if (nVar instanceof a) {
            i3 |= 16384;
        }
        if (nVar instanceof InterfaceC0539k) {
            i3 |= 32768;
        }
        int i4 = nVar instanceof p0 ? 262144 | i3 : i3;
        vVar.f(i4, cls);
        return i4;
    }

    public static final int g(n nVar) {
        if (!(nVar instanceof AbstractC0541m)) {
            return f(nVar);
        }
        AbstractC0541m abstractC0541m = (AbstractC0541m) nVar;
        int iG = abstractC0541m.f6853u;
        for (n nVar2 = abstractC0541m.f6854v; nVar2 != null; nVar2 = nVar2.f3049m) {
            iG |= g(nVar2);
        }
        return iG;
    }

    public static final boolean h(int i2) {
        return (i2 & 128) != 0;
    }
}
