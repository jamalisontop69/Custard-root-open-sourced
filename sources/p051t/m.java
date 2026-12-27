package p051t;

import E1.c;
import F1.k;
import java.util.List;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f6555j = new m(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f6556k = new m(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f6557l = new m(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6558i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i2, int i3) {
        super(i2);
        this.f6558i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6558i) {
            case 0:
                return p050s1.m.a;
            case 1:
                List list = (List) obj;
                return new x(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            default:
                ((Number) obj).intValue();
                return t.f6911h;
        }
    }
}
