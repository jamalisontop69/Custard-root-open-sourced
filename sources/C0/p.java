package C0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f570j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i2) {
        super(0);
        this.f569i = i2;
        this.f570j = qVar;
    }

    @Override // E1.a
    public final Object b() {
        Object obj;
        t tVar;
        Object obj2;
        t tVar2;
        switch (this.f569i) {
            case 0:
                ArrayList arrayList = this.f570j.a;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fC = ((s) obj3).a.c();
                    int iZ = p053t1.m.Z(arrayList);
                    int i2 = 1;
                    if (1 <= iZ) {
                        while (true) {
                            Object obj4 = arrayList.get(i2);
                            float fC2 = ((s) obj4).a.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj3 = obj4;
                                fC = fC2;
                            }
                            if (i2 != iZ) {
                                i2++;
                            }
                        }
                    }
                    obj = obj3;
                }
                s sVar = (s) obj;
                return Float.valueOf((sVar == null || (tVar = sVar.a) == null) ? 0.0f : tVar.c());
            default:
                ArrayList arrayList2 = this.f570j.a;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fA = ((s) obj5).a.a();
                    int iZ2 = p053t1.m.Z(arrayList2);
                    int i3 = 1;
                    if (1 <= iZ2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i3);
                            float fA2 = ((s) obj6).a.a();
                            if (Float.compare(fA, fA2) < 0) {
                                obj5 = obj6;
                                fA = fA2;
                            }
                            if (i3 != iZ2) {
                                i3++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                s sVar2 = (s) obj2;
                return Float.valueOf((sVar2 == null || (tVar2 = sVar2.a) == null) ? 0.0f : tVar2.a());
        }
    }
}
