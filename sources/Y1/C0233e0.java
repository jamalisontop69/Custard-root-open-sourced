package Y1;

import J.C0135n0;
import android.content.Context;

/* JADX INFO: renamed from: Y1.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0233e0 implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z1.c f3592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f3593j;

    public /* synthetic */ C0233e0(Z1.c cVar, Context context, int i2) {
        this.f3591h = i2;
        this.f3592i = cVar;
        this.f3593j = context;
    }

    @Override // E1.a
    public final Object b() {
        p050s1.m mVar = p050s1.m.a;
        Context context = this.f3593j;
        Z1.c cVar = this.f3592i;
        switch (this.f3591h) {
            case 0:
                int iOrdinal = cVar.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal == 3) {
                        C0135n0 c0135n0 = Z1.d.a;
                        Z1.d.c(context);
                    } else if (iOrdinal != 4 && iOrdinal != 5) {
                        Z1.d.a(context, new V1.C(28));
                    }
                }
                break;
            default:
                int iOrdinal2 = cVar.ordinal();
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 == 3) {
                        C0135n0 c0135n1 = Z1.d.a;
                        Z1.d.c(context);
                    } else if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                        Z1.d.a(context, new V1.C(28));
                    }
                }
                break;
        }
        return mVar;
    }
}
