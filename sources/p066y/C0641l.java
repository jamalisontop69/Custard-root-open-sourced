package p066y;

import C.Y;
import E1.c;
import F1.k;
import S0.C0204a;
import p050s1.m;

/* JADX INFO: renamed from: y.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0641l extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f7715j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0641l(Y y2, int i2) {
        super(1);
        this.f7714i = i2;
        this.f7715j = y2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f7714i) {
            case 0:
                return new C0204a(this.f7715j, 9);
            default:
                long j2 = ((p003b0.c) obj).a;
                this.f7715j.t();
                return m.a;
        }
    }
}
