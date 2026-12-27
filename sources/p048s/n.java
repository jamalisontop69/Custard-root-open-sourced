package p048s;

import E1.c;
import F1.k;
import java.util.List;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class n extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f6410j = new n(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f6411k = new n(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6412i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i2, int i3) {
        super(i2);
        this.f6412i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6412i) {
            case 0:
                return m.a;
            default:
                List list = (List) obj;
                return new x(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }
}
