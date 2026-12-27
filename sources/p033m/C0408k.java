package p033m;

import E1.e;
import p037n0.D;
import p050s1.m;
import p062w1.d;
import p068y1.h;

/* JADX INFO: renamed from: m.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0408k extends h implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0410m f5501l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0408k(C0410m c0410m, d dVar) {
        super(dVar);
        this.f5501l = c0410m;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0408k) l((D) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0408k c0408k = new C0408k(this.f5501l, dVar);
        c0408k.f5500k = obj;
        return c0408k;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0057 -> B:17:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x006f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p033m.C0408k.o(java.lang.Object):java.lang.Object");
    }
}
