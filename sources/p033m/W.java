package p033m;

import E1.a;
import F1.k;
import p003b0.c;
import p046r0.r;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class W extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y f5426j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W(Y y2, int i2) {
        super(0);
        this.f5425i = i2;
        this.f5426j = y2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f5425i) {
            case 0:
                r rVar = (r) this.f5426j.f5434H.getValue();
                return new c(rVar != null ? rVar.m(0L) : 9205357640488583168L);
            case 1:
                return new c(this.f5426j.f5436J);
            default:
                this.f5426j.K0();
                return m.a;
        }
    }
}
