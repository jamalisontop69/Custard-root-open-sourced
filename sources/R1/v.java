package R1;

import M1.r0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f2717j = new v(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final v f2718k = new v(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final v f2719l = new v(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2720i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(int i2, int i3) {
        super(i2);
        this.f2720i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f2720i) {
            case 0:
                p062w1.g gVar = (p062w1.g) obj2;
                if (!(gVar instanceof r0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar : Integer.valueOf(iIntValue + 1);
            case 1:
                r0 r0Var = (r0) obj;
                p062w1.g gVar2 = (p062w1.g) obj2;
                if (r0Var != null) {
                    return r0Var;
                }
                if (gVar2 instanceof r0) {
                    return (r0) gVar2;
                }
                return null;
            default:
                return (x) obj;
        }
    }
}
