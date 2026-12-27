package G;

import J.C0132m;
import J.C0152w0;
import p030l.C0394w;

/* JADX INFO: renamed from: G.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0088n0 {
    public static final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V.o f1207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1208c = 240;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f1209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f1210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0394w f1211f;

    static {
        float f2 = 10;
        a = f2;
        f1207b = androidx.compose.foundation.layout.c.i(A0.j.a(androidx.compose.ui.layout.a.b(V.l.f3043b, C0080j0.f1159i), true, C0093t.f1242l), 0.0f, f2, 1);
        float f3 = I.j.f1547c;
        f1209d = f3;
        f1210e = I.j.f1548d - (f3 * 2);
        new C0394w(0.2f, 0.0f, 0.8f);
        new C0394w(0.4f, 0.0f, 1.0f);
        new C0394w(0.0f, 0.0f, 0.65f);
        new C0394w(0.1f, 0.0f, 0.45f);
        f1211f = new C0394w(0.4f, 0.0f, 0.2f);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x01d4: INVOKE (r39v0 ?? I:J.r), (r1v6 ?? I:java.lang.Object) VIRTUAL call: J.r.e0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x01d4: INVOKE (r39v0 ?? I:J.r), (r1v6 ?? I:java.lang.Object) VIRTUAL call: J.r.e0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r32v0 ??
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

    public static final void b(E1.a aVar, V.o oVar, long j2, long j3, int i2, float f2, E1.c cVar, J.r rVar, int i3) {
        int i4;
        long jC;
        int i5;
        E1.c cVar2;
        int i6;
        float f3;
        long j4;
        int i7;
        long j5;
        float f4;
        E1.c cVar3;
        int i8 = 6;
        rVar.W(-339970038);
        if ((i3 & 6) == 0) {
            i4 = (rVar.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.g(oVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= 1024;
        }
        int i9 = 221184 | i4;
        if ((1572864 & i3) == 0) {
            i9 = 745472 | i4;
        }
        if ((599187 & i9) == 599186 && rVar.A()) {
            rVar.P();
            jC = j2;
            j5 = j3;
            i7 = i2;
            f4 = f2;
            cVar3 = cVar;
        } else {
            rVar.R();
            int i10 = i3 & 1;
            Object obj = C0132m.a;
            if (i10 == 0 || rVar.z()) {
                int i11 = AbstractC0072f0.a;
                float f5 = I.j.a;
                jC = AbstractC0098y.c(26, rVar);
                long jC2 = AbstractC0098y.c(32, rVar);
                i5 = AbstractC0072f0.a;
                float f6 = AbstractC0072f0.f1113d;
                boolean zF = rVar.f(jC) | ((i9 & 57344) == 16384);
                Object objK = rVar.K();
                if (zF || objK == obj) {
                    objK = new C0082k0(jC, i5);
                    rVar.e0(objK);
                }
                cVar2 = (E1.c) objK;
                i6 = i9 & (-3678081);
                f3 = f6;
                j4 = jC2;
            } else {
                rVar.P();
                int i12 = i9 & (-3678081);
                jC = j2;
                j4 = j3;
                f3 = f2;
                cVar2 = cVar;
                i6 = i12;
                i5 = i2;
            }
            rVar.s();
            boolean z2 = (i6 & 14) == 4;
            Object objK2 = rVar.K();
            if (z2 || objK2 == obj) {
                objK2 = new A.y(aVar, i8);
                rVar.e0(objK2);
            }
            E1.a aVar2 = (E1.a) objK2;
            V.o oVarG = oVar.g(f1207b);
            boolean zG = rVar.g(aVar2);
            Object objK3 = rVar.K();
            if (zG || objK3 == obj) {
                objK3 = new A0.r(aVar2, 2);
                rVar.e0(objK3);
            }
            V.o oVarH = androidx.compose.foundation.layout.d.h(A0.j.a(oVarG, true, (E1.c) objK3), f1208c, f1209d);
            boolean zG2 = ((57344 & i6) == 16384) | ((458752 & i6) == 131072) | rVar.g(aVar2) | rVar.f(j4) | rVar.f(jC) | rVar.g(cVar2);
            Object objK4 = rVar.K();
            if (zG2 || objK4 == obj) {
                objK4 = new C0084l0(i5, f3, aVar2, j4, jC, cVar2);
                rVar.e0(objK4);
            }
            S1.b.k(oVarH, (E1.c) objK4, rVar, 0);
            i7 = i5;
            j5 = j4;
            f4 = f3;
            cVar3 = cVar2;
        }
        C0152w0 c0152w0T = rVar.t();
        if (c0152w0T != null) {
            c0152w0T.f2029d = new C0086m0(aVar, oVar, jC, j5, i7, f4, cVar3, i3);
        }
    }

    public static final void c(p010e0.d dVar, float f2, float f3, long j2, float f4, int i2) {
        float fD = p003b0.f.d(dVar.c());
        float fB = p003b0.f.b(dVar.c());
        float f5 = 2;
        float f6 = fB / f5;
        boolean z2 = dVar.getLayoutDirection() == O0.k.f2388h;
        float f7 = (z2 ? f2 : 1.0f - f3) * fD;
        float f8 = (z2 ? f3 : 1.0f - f2) * fD;
        if (p006c0.I.q(i2, 0) || fB > fD) {
            dVar.K(j2, S1.b.v(f7, f6), S1.b.v(f8, f6), f4, (480 & 16) != 0 ? 0 : 0, 1.0f, null, 3);
            return;
        }
        float f9 = f4 / f5;
        I1.a aVar = new I1.a(f9, fD - f9);
        float fFloatValue = ((Number) K1.j.v(Float.valueOf(f7), aVar)).floatValue();
        float fFloatValue2 = ((Number) K1.j.v(Float.valueOf(f8), aVar)).floatValue();
        if (Math.abs(f3 - f2) > 0.0f) {
            dVar.K(j2, S1.b.v(fFloatValue, f6), S1.b.v(fFloatValue2, f6), f4, (480 & 16) != 0 ? 0 : i2, 1.0f, null, 3);
        }
    }

    public static final void d(p010e0.d dVar, float f2, float f3, long j2, p010e0.h hVar) {
        float f4 = 2;
        float f5 = hVar.a / f4;
        float fD = p003b0.f.d(dVar.c()) - (f4 * f5);
        dVar.u0(j2, f2, f3, S1.b.v(f5, f5), S1.b.y(fD, fD), 1.0f, hVar, null, 3);
    }
}
