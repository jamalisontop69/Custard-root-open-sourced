package p054u;

import E1.e;
import F1.q;
import F1.s;
import F1.u;
import O0.b;
import p039o.U;
import p050s1.m;
import p062w1.d;
import p068y1.i;

/* JADX INFO: renamed from: u.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0565k extends i implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f7012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f7013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f7014n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7015o;
    public float p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7017r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f7019t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f7020u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b f7021v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ p048s.e f7022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f7023x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0565k(int i2, b bVar, p048s.e eVar, int i3, d dVar) {
        super(2, dVar);
        this.f7020u = i2;
        this.f7021v = bVar;
        this.f7022w = eVar;
        this.f7023x = i3;
    }

    public static final boolean q(boolean z2, p048s.e eVar, int i2, int i3) {
        if (z2) {
            if (eVar.b() <= i2 && (eVar.b() != i2 || eVar.a.f6467d.b() <= i3)) {
                return false;
            }
        } else if (eVar.b() >= i2 && (eVar.b() != i2 || eVar.a.f6467d.b() >= i3)) {
            return false;
        }
        return true;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0565k) l((U) obj, (d) obj2)).o(m.a);
    }

    @Override // p068y1.a
    public final d l(Object obj, d dVar) {
        C0565k c0565k = new C0565k(this.f7020u, this.f7021v, this.f7022w, this.f7023x, dVar);
        c0565k.f7019t = obj;
        return c0565k;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca A[Catch: i -> 0x01e5, TRY_LEAVE, TryCatch #1 {i -> 0x01e5, blocks: (B:27:0x00c0, B:29:0x00ca), top: B:126:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0183 -> B:149:0x018a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p068y1.a
    public final java.lang.Object o(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p054u.C0565k.o(java.lang.Object):java.lang.Object");
    }
}
