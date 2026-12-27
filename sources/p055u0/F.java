package p055u0;

import A0.m;
import java.util.Comparator;
import p052t0.D;
import p056u1.c;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Comparator {
    public final /* synthetic */ int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f7080b;

    public F(Comparator comparator) {
        this.f7080b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iCompare = this.f7080b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return D.f6636S.compare(((m) obj).f132c, ((m) obj2).f132c);
            default:
                int iCompare2 = this.f7080b.compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : c.c(Integer.valueOf(((m) obj).f136g), Integer.valueOf(((m) obj2).f136g));
        }
    }

    public F(F f2) {
        this.f7080b = f2;
    }
}
