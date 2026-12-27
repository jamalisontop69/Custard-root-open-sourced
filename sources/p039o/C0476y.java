package p039o;

import E1.e;
import F1.u;
import p037n0.D;
import p037n0.i;
import p050s1.m;
import p062w1.d;
import p068y1.h;

/* JADX INFO: renamed from: o.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0476y extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f6089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f6092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u f6093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u f6094o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0476y(u uVar, u uVar2, d dVar) {
        super(dVar);
        this.f6093n = uVar;
        this.f6094o = uVar2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0476y) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0476y c0476y = new C0476y(this.f6093n, this.f6094o, dVar);
        c0476y.f6092m = obj;
        return c0476y;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p039o.C0476y.o(java.lang.Object):java.lang.Object");
    }
}
