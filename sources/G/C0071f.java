package G;

import java.util.ArrayList;
import java.util.List;
import p045r.AbstractC0488k;
import p045r.C0479b;

/* JADX INFO: renamed from: G.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0071f extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f1106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p046r0.J f1107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f1108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f1109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f1110m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0071f(ArrayList arrayList, p046r0.J j2, float f2, int i2, ArrayList arrayList2) {
        super(1);
        this.f1106i = arrayList;
        this.f1107j = j2;
        this.f1108k = f2;
        this.f1109l = i2;
        this.f1110m = arrayList2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p046r0.J j2;
        p046r0.O o2 = (p046r0.O) obj;
        List list = this.f1106i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) list.get(i2);
            int size2 = list2.size();
            int[] iArr = new int[size2];
            int i3 = 0;
            while (true) {
                j2 = this.f1107j;
                if (i3 >= size2) {
                    break;
                }
                iArr[i3] = ((p046r0.P) list2.get(i3)).f6274h + (i3 < p053t1.m.Z(list2) ? j2.q(this.f1108k) : 0);
                i3++;
            }
            C0479b c0479b = AbstractC0488k.f6209b;
            int[] iArr2 = new int[size2];
            for (int i4 = 0; i4 < size2; i4++) {
                iArr2[i4] = 0;
            }
            c0479b.c(j2, this.f1109l, iArr, j2.getLayoutDirection(), iArr2);
            int size3 = list2.size();
            for (int i5 = 0; i5 < size3; i5++) {
                p046r0.O.d(o2, (p046r0.P) list2.get(i5), iArr2[i5], ((Number) this.f1110m.get(i2)).intValue());
            }
        }
        return p050s1.m.a;
    }
}
