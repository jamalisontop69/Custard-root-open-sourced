package p045r;

import E1.c;
import E1.e;
import F1.k;
import O0.h;
import O0.j;
import p046r0.J;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f6193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f6195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ J f6197m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, int i2, P p, int i3, J j2) {
        super(1);
        this.f6193i = b0Var;
        this.f6194j = i2;
        this.f6195k = p;
        this.f6196l = i3;
        this.f6197m = j2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        e eVar = this.f6193i.f6200w;
        P p = this.f6195k;
        O.e((O) obj, p, ((h) eVar.i(new j(K1.j.d(this.f6194j - p.f6274h, this.f6196l - p.f6275i)), this.f6197m.getLayoutDirection())).a);
        return m.a;
    }
}
