package p030l;

/* JADX INFO: loaded from: classes.dex */
public final class E implements D {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f5102b;

    public E(float f2, float f3, float f4) {
        this.a = f4;
        T t2 = new T();
        t2.a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        t2.f5137b = dSqrt;
        t2.f5142g = 1.0f;
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        t2.f5142g = f2;
        t2.f5138c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        t2.f5137b = Math.sqrt(f3);
        t2.f5138c = false;
        this.f5102b = t2;
    }

    @Override // p030l.D
    public final float b(long j2, float f2, float f3, float f4) {
        T t2 = this.f5102b;
        t2.a = f3;
        return Float.intBitsToFloat((int) (t2.a(f2, f4, j2 / 1000000) >> 32));
    }

    @Override // p030l.D
    public final float c(long j2, float f2, float f3, float f4) {
        T t2 = this.f5102b;
        t2.a = f3;
        return Float.intBitsToFloat((int) (t2.a(f2, f4, j2 / 1000000) & 4294967295L));
    }

    @Override // p030l.D
    public final float d(float f2, float f3, float f4) {
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    @Override // p030l.D
    public final long e(float f2, float f3, float f4) {
        double dLog;
        boolean z2;
        boolean z3;
        double d2;
        long j2;
        double d3;
        T t2 = this.f5102b;
        double d4 = t2.f5137b;
        float f5 = (float) (d4 * d4);
        float f6 = t2.f5142g;
        float f7 = this.a;
        float f8 = (f2 - f3) / f7;
        float f9 = f4 / f7;
        if (f6 == 0.0f) {
            j2 = 9223372036854L;
        } else {
            double d5 = f5;
            double d6 = f6;
            double d7 = f9;
            double d8 = f8;
            double d9 = 1.0f;
            double dSqrt = d6 * 2.0d * Math.sqrt(d5);
            double d10 = (dSqrt * dSqrt) - (d5 * 4.0d);
            double d11 = -dSqrt;
            C0393v c0393v = d10 < 0.0d ? new C0393v(0.0d, Math.sqrt(Math.abs(d10))) : new C0393v(Math.sqrt(d10), 0.0d);
            c0393v.a = (c0393v.a + d11) * 0.5d;
            c0393v.f5324b *= 0.5d;
            C0393v c0393v2 = d10 < 0.0d ? new C0393v(0.0d, Math.sqrt(Math.abs(d10))) : new C0393v(Math.sqrt(d10), 0.0d);
            double d12 = -1;
            double d13 = c0393v2.a * d12;
            double d14 = c0393v2.f5324b * d12;
            c0393v2.a = (d13 + d11) * 0.5d;
            c0393v2.f5324b = d14 * 0.5d;
            if (d8 == 0.0d && d7 == 0.0d) {
                j2 = 0;
            } else {
                if (d8 < 0.0d) {
                    d7 = -d7;
                }
                double dAbs = Math.abs(d8);
                double dAbs2 = Double.MAX_VALUE;
                if (d6 > 1.0d) {
                    double d15 = c0393v.a;
                    double d16 = c0393v2.a;
                    double d17 = d15 - d16;
                    double d18 = ((d15 * dAbs) - d7) / d17;
                    double d19 = dAbs - d18;
                    dLog = Math.log(Math.abs(d9 / d19)) / d15;
                    double dLog2 = Math.log(Math.abs(d9 / d18)) / d16;
                    if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
                        dLog = dLog2;
                    } else if (!(!((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true))) {
                        dLog = Math.max(dLog, dLog2);
                    }
                    double d20 = d19 * 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0107: ARITH (r22v0 'd20' double) = (r3v6 'd19' double) * (r28v1 double) A[DECLARE_VAR] in method: l.E.e(float, float, float):long, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r28v1 double
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 724
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p030l.E.e(float, float, float):long");
                }
            }
