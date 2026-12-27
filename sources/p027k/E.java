package p027k;

import E1.c;
import F1.k;
import M1.C0183q;
import O0.h;
import O0.j;

/* JADX INFO: loaded from: classes.dex */
public final class E extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f5001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f5002k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(G g2, long j2, int i2) {
        super(1);
        this.f5000i = i2;
        this.f5001j = g2;
        this.f5002k = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        c cVar;
        c cVar2;
        switch (this.f5000i) {
            case 0:
                G g2 = this.f5001j;
                g2.getClass();
                int iOrdinal = ((x) obj).ordinal();
                if (iOrdinal == 0) {
                    g2.f5013y.a.getClass();
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C0183q();
                    }
                    g2.f5014z.a.getClass();
                }
                return new j(this.f5002k);
            default:
                x xVar = (x) obj;
                G g3 = this.f5001j;
                P p = g3.f5013y.a.f5024b;
                long j2 = this.f5002k;
                long j3 = 0;
                long j4 = (p == null || (cVar2 = p.a) == null) ? 0L : ((h) cVar2.k(new j(j2))).a;
                P p2 = g3.f5014z.a.f5024b;
                long j5 = (p2 == null || (cVar = p2.a) == null) ? 0L : ((h) cVar.k(new j(j2))).a;
                int iOrdinal2 = xVar.ordinal();
                if (iOrdinal2 == 0) {
                    j3 = j4;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C0183q();
                    }
                    j3 = j5;
                }
                return new h(j3);
        }
    }
}
