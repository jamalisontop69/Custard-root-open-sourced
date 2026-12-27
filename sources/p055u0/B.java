package p055u0;

import A0.m;
import java.util.Comparator;
import p003b0.d;
import p050s1.f;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f7053b = new B(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f7054c = new B(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f7055d = new B(2);
    public final /* synthetic */ int a;

    public /* synthetic */ B(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                d dVarF = ((m) obj).f();
                d dVarF2 = ((m) obj2).f();
                int iCompare = Float.compare(dVarF.a, dVarF2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(dVarF.f4366b, dVarF2.f4366b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(dVarF.f4368d, dVarF2.f4368d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(dVarF.f4367c, dVarF2.f4367c);
            case 1:
                d dVarF3 = ((m) obj).f();
                d dVarF4 = ((m) obj2).f();
                int iCompare4 = Float.compare(dVarF4.f4367c, dVarF3.f4367c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(dVarF3.f4366b, dVarF4.f4366b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(dVarF3.f4368d, dVarF4.f4368d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(dVarF4.a, dVarF3.a);
            default:
                f fVar = (f) obj;
                f fVar2 = (f) obj2;
                int iCompare7 = Float.compare(((d) fVar.f6499h).f4366b, ((d) fVar2.f6499h).f4366b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((d) fVar.f6499h).f4368d, ((d) fVar2.f6499h).f4368d);
        }
    }
}
