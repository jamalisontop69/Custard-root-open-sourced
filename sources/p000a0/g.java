package p000a0;

import E1.a;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class g extends k implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f3941j = new g(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f3942k = new g(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3943i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i2, int i3) {
        super(i2);
        this.f3943i = i3;
    }

    @Override // E1.a
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.f3943i) {
            case 0:
                return Boolean.FALSE;
            default:
                return m.a;
        }
    }
}
