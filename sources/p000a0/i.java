package p000a0;

import E1.c;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f3944j = new i(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f3945k = new i(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f3946l = new i(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f3947m = new i(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f3948n = new i(1, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3949i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i2, int i3) {
        super(i2);
        this.f3949i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3949i) {
            case 0:
                ((k) obj).b(false);
                return m.a;
            case 1:
                int i2 = ((b) obj).a;
                return p.f3963b;
            case 2:
                int i3 = ((b) obj).a;
                return p.f3963b;
            case 3:
                return Boolean.valueOf(d.B((t) obj));
            default:
                return Boolean.valueOf(d.B((t) obj));
        }
    }
}
