package p039o;

import E1.e;
import p037n0.D;
import p050s1.m;
import p062w1.d;
import p062w1.i;
import p068y1.h;

/* JADX INFO: loaded from: classes.dex */
public final class M extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f5868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e f5869m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(i iVar, e eVar, d dVar) {
        super(dVar);
        this.f5868l = iVar;
        this.f5869m = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((M) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        M m2 = new M(this.f5868l, this.f5869m, dVar);
        m2.f5867k = obj;
        return m2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, n0.D] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, n0.D] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [E1.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            x1.a r0 = p065x1.a.f7495h
            int r1 = r8.f5866j
            w1.i r2 = r8.f5868l
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f5867k
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            java.lang.Object r1 = r8.f5867k
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f5867k
            n0.D r1 = (p037n0.D) r1
            S0.h.R(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            S0.h.R(r9)
            java.lang.Object r9 = r8.f5867k
            n0.D r9 = (p037n0.D) r9
        L3b:
            boolean r1 = M1.A.n(r2)
            if (r1 == 0) goto L70
            E1.e r1 = r8.f5869m     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f5867k = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f5866j = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.i(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f5867k = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f5866j = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = S1.a.p(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = M1.A.n(r2)
            if (r6 == 0) goto L6f
            r8.f5867k = r1
            r8.f5866j = r3
            java.lang.Object r9 = S1.a.p(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            s1.m r8 = p050s1.m.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p039o.M.o(java.lang.Object):java.lang.Object");
    }
}
