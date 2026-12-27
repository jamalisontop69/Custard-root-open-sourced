package C;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements p046r0.H {
    public static final Q a = new Q();

    @Override // p046r0.H
    public final p046r0.I d(p046r0.J j2, List list, long j3) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer numValueOf = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((p046r0.G) list.get(i2)).e(j3));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i3 = 0; i3 < size2; i3++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((p046r0.P) arrayList.get(i3)).f6274h));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((p046r0.P) arrayList.get(i4)).f6275i));
        }
        return j2.x(iIntValue, numValueOf.intValue(), p053t1.u.f6912h, new P(0, arrayList));
    }
}
