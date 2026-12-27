package p052t0;

import F1.j;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f6818b = new d0(0);
    public final /* synthetic */ int a;

    public /* synthetic */ d0(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                D d2 = (D) obj;
                D d3 = (D) obj2;
                int iF = j.f(d3.f6660r, d2.f6660r);
                return iF != 0 ? iF : j.f(d2.hashCode(), d3.hashCode());
            default:
                D d4 = (D) obj;
                D d5 = (D) obj2;
                int iF2 = j.f(d4.f6660r, d5.f6660r);
                return iF2 != 0 ? iF2 : j.f(d4.hashCode(), d5.hashCode());
        }
    }
}
