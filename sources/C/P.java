package C;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f305j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(int i2, List list) {
        super(1);
        this.f304i = i2;
        this.f305j = list;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f304i) {
            case 0:
                p046r0.O o2 = (p046r0.O) obj;
                List list = this.f305j;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    p046r0.O.d(o2, (p046r0.P) list.get(i2), 0, 0);
                }
                return p050s1.m.a;
            case 1:
                p046r0.O o3 = (p046r0.O) obj;
                List list2 = this.f305j;
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    p046r0.O.f(o3, (p046r0.P) list2.get(i3), 0, 0);
                }
                return p050s1.m.a;
            case 2:
                p046r0.O o4 = (p046r0.O) obj;
                List list3 = this.f305j;
                int iZ = p053t1.m.Z(list3);
                if (iZ >= 0) {
                    int i4 = 0;
                    while (true) {
                        p046r0.O.f(o4, (p046r0.P) list3.get(i4), 0, 0);
                        if (i4 != iZ) {
                            i4++;
                        }
                    }
                }
                return p050s1.m.a;
            case 3:
                List list4 = this.f305j;
                int size3 = list4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    ((E1.c) list4.get(i5)).k(obj);
                }
                return p050s1.m.a;
            case 4:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 5:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 6:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 7:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 8:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 9:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 10:
                this.f305j.get(((Number) obj).intValue());
                return null;
            case 11:
                p046r0.O o5 = (p046r0.O) obj;
                List list5 = this.f305j;
                int size4 = list5.size();
                for (int i6 = 0; i6 < size4; i6++) {
                    p046r0.O.d(o5, (p046r0.P) list5.get(i6), 0, 0);
                }
                return p050s1.m.a;
            default:
                p046r0.O o6 = (p046r0.O) obj;
                List list6 = this.f305j;
                int size5 = list6.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    p046r0.O.g(o6, (p046r0.P) list6.get(i7), 0, 0);
                }
                return p050s1.m.a;
        }
    }
}
