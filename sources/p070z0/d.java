package p070z0;

import E1.c;
import F1.k;
import O0.i;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f7885j = new d(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f7886k = new d(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f7887l = new d(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7888i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, int i3) {
        super(i2);
        this.f7888i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7888i) {
            case 0:
                ((Number) obj).longValue();
                return m.a;
            case 1:
                return Integer.valueOf(((k) obj).f7903b);
            default:
                i iVar = ((k) obj).f7904c;
                return Integer.valueOf(iVar.f2387d - iVar.f2385b);
        }
    }
}
