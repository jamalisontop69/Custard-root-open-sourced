package Y1;

import J.C0135n0;
import M1.C0183q;

/* JADX INFO: renamed from: Y1.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0235f0 implements E1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z1.c f3619i;

    public /* synthetic */ C0235f0(Z1.c cVar, int i2) {
        this.f3618h = i2;
        this.f3619i = cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // E1.f
    public final Object g(Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        String str3;
        p050s1.m mVar = p050s1.m.a;
        String strConcat = "check for updates";
        String str4 = "";
        Z1.c cVar = this.f3619i;
        switch (this.f3618h) {
            case 0:
                J.r rVar = (J.r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue & 17) == 16 && rVar.A()) {
                    rVar.P();
                } else {
                    switch (cVar.ordinal()) {
                        case 0:
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 1:
                            strConcat = "checking...";
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 2:
                            strConcat = "up to date";
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 3:
                            C0135n0 c0135n0 = Z1.d.a;
                            Z1.b bVar = (Z1.b) Z1.d.f3933d.getValue();
                            if (bVar != null && (str = bVar.f3920b) != null) {
                                str4 = str;
                            }
                            strConcat = "install ".concat(str4);
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 4:
                            strConcat = "downloading...";
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 5:
                            strConcat = "installing...";
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        case 6:
                            strConcat = "retry";
                            G.G0.b(strConcat, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((G.M0) rVar.l(G.N0.a)).f942n, rVar, 0, 0, 65534);
                            break;
                        default:
                            throw new C0183q();
                    }
                }
                return mVar;
            default:
                J.r rVar2 = (J.r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                F1.j.e((p045r.P) obj, "$this$Button");
                if ((iIntValue2 & 17) == 16 && rVar2.A()) {
                    rVar2.P();
                } else {
                    switch (cVar.ordinal()) {
                        case 0:
                            str2 = strConcat;
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 1:
                            str2 = "checking...";
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 2:
                            strConcat = "up to date, check again";
                            str2 = strConcat;
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 3:
                            C0135n0 c0135n1 = Z1.d.a;
                            Z1.b bVar2 = (Z1.b) Z1.d.f3933d.getValue();
                            if (bVar2 != null && (str3 = bVar2.f3920b) != null) {
                                str4 = str3;
                            }
                            strConcat = "download and install ".concat(str4);
                            str2 = strConcat;
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 4:
                            str2 = "downloading...";
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 5:
                            str2 = "installing...";
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        case 6:
                            str2 = "retry";
                            G.G0.b(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, rVar2, 0, 0, 131070);
                            break;
                        default:
                            throw new C0183q();
                    }
                }
                return mVar;
        }
    }
}
