package Y1;

import J.C0114d;
import J.C0132m;
import J.InterfaceC0116e;
import J.InterfaceC0142r0;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import p045r.AbstractC0488k;
import p045r.AbstractC0497u;
import p045r.C0484g;
import p045r.C0499w;
import p052t0.C0536h;
import p052t0.C0537i;
import p052t0.C0542n;
import p052t0.InterfaceC0538j;

/* JADX INFO: renamed from: Y1.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0258r0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W1.r f3776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f3778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f3779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f3780l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ E1.a f3781m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V1.H f3782n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E1.c f3783o;

    public C0258r0(W1.r rVar, boolean z2, boolean z3, boolean z4, Context context, E1.a aVar, V1.H h2, E1.c cVar) {
        this.f3776h = rVar;
        this.f3777i = z2;
        this.f3778j = z3;
        this.f3779k = z4;
        this.f3780l = context;
        this.f3781m = aVar;
        this.f3782n = h2;
        this.f3783o = cVar;
    }

    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        float fW;
        O0.e eVar;
        boolean z2;
        C0542n c0542n;
        C0536h c0536h;
        androidx.compose.foundation.layout.b bVar = (androidx.compose.foundation.layout.b) obj;
        J.r rVar = (J.r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        F1.j.e(bVar, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= rVar.g(bVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && rVar.A()) {
            rVar.P();
        } else {
            boolean z3 = Float.compare(bVar.b(), (float) 620) >= 0;
            long j2 = bVar.f4067b;
            if (O0.a.c(j2)) {
                fW = bVar.a.W(O0.a.g(j2));
            } else {
                fW = Float.POSITIVE_INFINITY;
            }
            O0.e eVar2 = new O0.e(fW - 168);
            O0.e eVar3 = new O0.e(246);
            O0.e eVar4 = new O0.e(560);
            if (eVar3.compareTo(eVar4) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + eVar4 + " is less than minimum " + eVar3 + '.');
            }
            if (eVar2.compareTo(eVar3) < 0) {
                eVar = eVar3;
            } else {
                eVar = eVar2.compareTo(eVar4) > 0 ? eVar4 : eVar2;
            }
            V.l lVar = V.l.f3043b;
            V.o oVarH = androidx.compose.foundation.layout.c.h(S1.b.a0(androidx.compose.foundation.layout.d.f4069c, S1.b.S(rVar)), 16, 8);
            float f2 = 12;
            C0484g c0484gG = AbstractC0488k.g(f2);
            V.e eVar5 = V.b.f3031s;
            C0499w c0499wA = AbstractC0497u.a(c0484gG, eVar5, rVar, 6);
            int i2 = rVar.f1964P;
            InterfaceC0142r0 interfaceC0142r0N = rVar.n();
            V.o oVarD = V.a.d(rVar, oVarH);
            InterfaceC0538j.f6850e.getClass();
            C0542n c0542n2 = C0537i.f6845b;
            boolean z4 = rVar.a instanceof InterfaceC0116e;
            if (!z4) {
                C0114d.H();
                throw null;
            }
            rVar.Y();
            if (rVar.f1963O) {
                rVar.m(c0542n2);
            } else {
                rVar.h0();
            }
            C0536h c0536h2 = C0537i.f6848e;
            C0114d.T(c0536h2, rVar, c0499wA);
            C0536h c0536h3 = C0537i.f6847d;
            C0114d.T(c0536h3, rVar, interfaceC0142r0N);
            C0536h c0536h4 = C0537i.f6849f;
            if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i2))) {
                B.j.m(i2, rVar, i2, c0536h4);
            }
            C0536h c0536h5 = C0537i.f6846c;
            C0114d.T(c0536h5, rVar, oVarD);
            rVar.U(1847774414);
            W1.r rVar2 = this.f3776h;
            boolean zI = rVar.i(rVar2);
            Context context = this.f3780l;
            boolean zI2 = zI | rVar.i(context);
            Object objK = rVar.K();
            J.Z z5 = C0132m.a;
            if (zI2 || objK == z5) {
                objK = new C0257q0(rVar2, context, 0);
                rVar.e0(objK);
            }
            E1.a aVar = (E1.a) objK;
            rVar.r(false);
            rVar.U(1847776181);
            boolean zI3 = rVar.i(rVar2) | rVar.i(context);
            Object objK2 = rVar.K();
            if (zI3 || objK2 == z5) {
                objK2 = new C0257q0(rVar2, context, 1);
                rVar.e0(objK2);
            }
            E1.a aVar2 = (E1.a) objK2;
            rVar.r(false);
            rVar.U(1847780104);
            boolean zI4 = rVar.i(rVar2);
            Object objK3 = rVar.K();
            if (zI4 || objK3 == z5) {
                objK3 = new Y(rVar2, 1);
                rVar.e0(objK3);
            }
            E1.a aVar3 = (E1.a) objK3;
            rVar.r(false);
            FillElement fillElement = androidx.compose.foundation.layout.d.a;
            boolean z6 = this.f3779k;
            E1.a aVar4 = this.f3781m;
            boolean z7 = this.f3777i;
            S1.b.o(rVar2, z7, this.f3778j, z6, aVar, aVar2, aVar3, aVar4, fillElement, rVar, 100663296);
            rVar.U(1847784860);
            if (rVar2.q() == null || z7) {
                z2 = false;
            } else {
                String strQ = rVar2.q();
                F1.j.b(strQ);
                z2 = false;
                S1.b.u(strQ, rVar, 0);
            }
            rVar.r(z2);
            R.a aVarB = R.f.b(167871597, new E(this.f3782n, this.f3783o, rVar2, 1), rVar);
            float f3 = eVar.f2383h;
            if (z3) {
                rVar.U(1447073347);
                p045r.O oA = p045r.N.a(AbstractC0488k.g(f2), V.b.f3029q, rVar, 6);
                int i3 = rVar.f1964P;
                InterfaceC0142r0 interfaceC0142r0N2 = rVar.n();
                V.o oVarD2 = V.a.d(rVar, lVar);
                if (!z4) {
                    C0114d.H();
                    throw null;
                }
                rVar.Y();
                if (rVar.f1963O) {
                    c0542n = c0542n2;
                    rVar.m(c0542n);
                } else {
                    c0542n = c0542n2;
                    rVar.h0();
                }
                C0114d.T(c0536h2, rVar, oA);
                C0114d.T(c0536h3, rVar, interfaceC0142r0N2);
                if (rVar.f1963O || !F1.j.a(rVar.K(), Integer.valueOf(i3))) {
                    c0536h = c0536h4;
                    B.j.m(i3, rVar, i3, c0536h);
                } else {
                    c0536h = c0536h4;
                }
                C0114d.T(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x024d: INVOKE (r27v0 ?? I:??[OBJECT, ARRAY]), (r13v1 'rVar' J.r), (r7v2 'oVarD2' V.o) STATIC call: J.d.T(E1.e, J.r, java.lang.Object):void A[MD:(E1.e, J.r, java.lang.Object):void (m)] in method: Y1.r0.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r27v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 861
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: Y1.C0258r0.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }
