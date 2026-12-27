package p002b;

import E1.a;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class u extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f4351j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(A a, int i2) {
        super(0);
        this.f4350i = i2;
        this.f4351j = a;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f4350i) {
            case 0:
                this.f4351j.c();
                break;
            case 1:
                this.f4351j.b();
                break;
            default:
                this.f4351j.c();
                break;
        }
        return m.a;
    }
}
