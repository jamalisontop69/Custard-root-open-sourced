package J;

import android.os.Trace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p052t0.AbstractC0534f;
import p052t0.C0531c;
import p052t0.C0547t;
import p052t0.C0552y;
import p052t0.InterfaceC0550w;

/* JADX INFO: renamed from: J.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0149v {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2003i;

    public C0149v(p052t0.D d2) {
        this.a = 1;
        this.f1996b = d2;
        C0547t c0547t = new C0547t(d2);
        this.f1997c = c0547t;
        this.f1998d = c0547t;
        p052t0.n0 n0Var = c0547t.f6874S;
        this.f1999e = n0Var;
        this.f2000f = n0Var;
    }

    public static final void a(C0149v c0149v, V.n nVar, p052t0.Z z2) {
        c0149v.getClass();
        for (V.n nVar2 = nVar.f3048l; nVar2 != null; nVar2 = nVar2.f3048l) {
            if (nVar2 == p052t0.V.a) {
                p052t0.D dT = ((p052t0.D) c0149v.f1996b).t();
                z2.f6806v = dT != null ? (C0547t) dT.D.f1997c : null;
                c0149v.f1998d = z2;
                return;
            } else {
                if ((nVar2.f3046j & 2) != 0) {
                    return;
                }
                nVar2.H0(z2);
            }
        }
    }

    public static V.n b(V.m mVar, V.n nVar) {
        V.n nVarJ;
        if (mVar instanceof p052t0.Q) {
            nVarJ = ((p052t0.Q) mVar).j();
            nVarJ.f3046j = p052t0.a0.g(nVarJ);
        } else {
            C0531c c0531c = new C0531c();
            c0531c.f3046j = p052t0.a0.e(mVar);
            c0531c.f6813u = mVar;
            c0531c.f6815w = new HashSet();
            nVarJ = c0531c;
        }
        if (!(!nVarJ.f3055t)) {
            S1.b.Y("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        nVarJ.p = true;
        V.n nVar2 = nVar.f3049m;
        if (nVar2 != null) {
            nVar2.f3048l = nVarJ;
            nVarJ.f3049m = nVar2;
        }
        nVar.f3049m = nVarJ;
        nVarJ.f3048l = nVar;
        return nVarJ;
    }

    public static V.n c(V.n nVar) {
        boolean z2 = nVar.f3055t;
        if (z2) {
            p021i.v vVar = p052t0.a0.a;
            if (!z2) {
                S1.b.Y("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            p052t0.a0.b(nVar, -1, 2);
            nVar.F0();
            nVar.z0();
        }
        V.n nVar2 = nVar.f3049m;
        V.n nVar3 = nVar.f3048l;
        if (nVar2 != null) {
            nVar2.f3048l = nVar3;
            nVar.f3049m = null;
        }
        if (nVar3 != null) {
            nVar3.f3049m = nVar2;
            nVar.f3048l = null;
        }
        F1.j.b(nVar3);
        return nVar3;
    }

    public static void l(V.m mVar, V.m mVar2, V.n nVar) {
        if ((mVar instanceof p052t0.Q) && (mVar2 instanceof p052t0.Q)) {
            p052t0.U u2 = p052t0.V.a;
            F1.j.c(nVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((p052t0.Q) mVar2).k(nVar);
            if (nVar.f3055t) {
                p052t0.a0.d(nVar);
                return;
            } else {
                nVar.f3052q = true;
                return;
            }
        }
        if (!(nVar instanceof C0531c)) {
            throw new IllegalStateException("Unknown Modifier.Node type".toString());
        }
        C0531c c0531c = (C0531c) nVar;
        if (c0531c.f3055t) {
            c0531c.J0();
        }
        c0531c.f6813u = mVar2;
        c0531c.f3046j = p052t0.a0.e(mVar2);
        if (c0531c.f3055t) {
            c0531c.I0(false);
        }
        if (nVar.f3055t) {
            p052t0.a0.d(nVar);
        } else {
            nVar.f3052q = true;
        }
    }

    public void d() {
        Set set = (Set) this.f1996b;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    E0 e2 = (E0) it.next();
                    it.remove();
                    e2.d();
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public void e() {
        g(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.f1998d;
        boolean z2 = !arrayList.isEmpty();
        Set set = (Set) this.f1996b;
        if (z2) {
            Trace.beginSection("Compose:onForgotten");
            try {
                p021i.B b2 = (p021i.B) this.f2001g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof E0) {
                        set.remove(obj);
                        ((E0) obj).b();
                    }
                    if (obj instanceof InterfaceC0128k) {
                        if (b2 == null || !b2.c(obj)) {
                            ((InterfaceC0128k) obj).b();
                        } else {
                            ((InterfaceC0128k) obj).c();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f1997c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    E0 e2 = (E0) arrayList2.get(i2);
                    set.remove(e2);
                    e2.c();
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public boolean f(int i2) {
        return (((V.n) this.f2000f).f3047k & i2) != 0;
    }

    public void g(int i2) {
        ArrayList arrayList = (ArrayList) this.f2000f;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            ArrayList arrayListB0 = null;
            int i4 = 0;
            p021i.p pVar = null;
            p021i.p pVar2 = null;
            while (true) {
                p021i.p pVar3 = (p021i.p) this.f2003i;
                if (i4 >= pVar3.f4926b) {
                    break;
                }
                if (i2 <= pVar3.c(i4)) {
                    Object objRemove = arrayList.remove(i4);
                    int iD = pVar3.d(i4);
                    int iD2 = ((p021i.p) this.f2002h).d(i4);
                    if (arrayListB0 == null) {
                        arrayListB0 = p053t1.m.b0(objRemove);
                        pVar2 = new p021i.p();
                        pVar2.a(iD);
                        pVar = new p021i.p();
                        pVar.a(iD2);
                    } else {
                        F1.j.c(pVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        F1.j.c(pVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        arrayListB0.add(objRemove);
                        pVar2.a(iD);
                        pVar.a(iD2);
                    }
                } else {
                    i4++;
                }
            }
            if (arrayListB0 != null) {
                F1.j.c(pVar, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                F1.j.c(pVar2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = arrayListB0.size() - 1;
                while (i3 < size) {
                    int i5 = i3 + 1;
                    int size2 = arrayListB0.size();
                    for (int i6 = i5; i6 < size2; i6++) {
                        int iC = pVar2.c(i3);
                        int iC2 = pVar2.c(i6);
                        if (iC < iC2 || (iC2 == iC && pVar.c(i3) < pVar.c(i6))) {
                            Object obj = arrayListB0.get(i3);
                            arrayListB0.set(i3, arrayListB0.get(i6));
                            arrayListB0.set(i6, obj);
                            int iC3 = pVar.c(i3);
                            pVar.e(i3, pVar.c(i6));
                            pVar.e(i6, iC3);
                            int iC4 = pVar2.c(i3);
                            pVar2.e(i3, pVar2.c(i6));
                            pVar2.e(i6, iC4);
                        }
                    }
                    i3 = i5;
                }
                ((ArrayList) this.f1998d).addAll(arrayListB0);
            }
        }
    }

    public void h(Object obj, int i2, int i3, int i4) {
        g(i2);
        if (i4 < 0 || i4 >= i2) {
            ((ArrayList) this.f1998d).add(obj);
            return;
        }
        ((ArrayList) this.f2000f).add(obj);
        ((p021i.p) this.f2002h).a(i3);
        ((p021i.p) this.f2003i).a(i4);
    }

    public void i() {
        for (V.n nVar = (V.n) this.f2000f; nVar != null; nVar = nVar.f3049m) {
            nVar.E0();
            if (nVar.p) {
                p052t0.a0.a(nVar);
            }
            if (nVar.f3052q) {
                p052t0.a0.d(nVar);
            }
            nVar.p = false;
            nVar.f3052q = false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:J.v A[IMMUTABLE_TYPE, THIS]) J.v.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void j(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v13 ??, still in use, count: 1, list:
          (r11v13 ?? I:java.lang.Object) from 0x0020: IPUT (r11v13 ?? I:java.lang.Object), (r29v0 'this' ?? I:J.v A[IMMUTABLE_TYPE, THIS]) J.v.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public void k() {
        p052t0.D d2;
        C0552y c0552y;
        p052t0.e0 e0Var;
        V.n nVar = ((p052t0.n0) this.f1999e).f3048l;
        p052t0.Z z2 = (C0547t) this.f1997c;
        while (true) {
            d2 = (p052t0.D) this.f1996b;
            if (nVar == null) {
                break;
            }
            InterfaceC0550w interfaceC0550wG = AbstractC0534f.g(nVar);
            if (interfaceC0550wG != null) {
                p052t0.Z z3 = nVar.f3051o;
                if (z3 != null) {
                    c0552y = (C0552y) z3;
                    InterfaceC0550w interfaceC0550w = c0552y.f6886S;
                    c0552y.q1(interfaceC0550wG);
                    if (interfaceC0550w != nVar && (e0Var = c0552y.f6801L) != null) {
                        e0Var.invalidate();
                    }
                } else {
                    c0552y = new C0552y(d2, interfaceC0550wG);
                    nVar.H0(c0552y);
                }
                z2.f6806v = c0552y;
                c0552y.f6805u = z2;
                z2 = c0552y;
            } else {
                nVar.H0(z2);
            }
            nVar = nVar.f3048l;
        }
        p052t0.D dT = d2.t();
        z2.f6806v = dT != null ? (C0547t) dT.D.f1997c : null;
        this.f1998d = z2;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                V.n nVar = (V.n) this.f2000f;
                p052t0.n0 n0Var = (p052t0.n0) this.f1999e;
                if (nVar == n0Var) {
                    sb.append("]");
                } else {
                    while (nVar != null && nVar != n0Var) {
                        sb.append(String.valueOf(nVar));
                        if (nVar.f3049m == n0Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            nVar = nVar.f3049m;
                        }
                    }
                }
                String string = sb.toString();
                F1.j.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C0149v(Set set) {
        this.a = 0;
        this.f1996b = set;
        this.f1997c = new ArrayList();
        this.f1998d = new ArrayList();
        this.f1999e = new ArrayList();
        this.f2000f = new ArrayList();
        this.f2002h = new p021i.p();
        this.f2003i = new p021i.p();
    }
}
