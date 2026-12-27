package p008d0;

import K1.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements i {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f4541b;

    public /* synthetic */ m(q qVar, int i2) {
        this.a = i2;
        this.f4541b = qVar;
    }

    @Override // p008d0.i
    public final double a(double d2) {
        switch (this.a) {
            case 0:
                q qVar = this.f4541b;
                return j.r(qVar.f4554k.a(d2), qVar.f4548e, qVar.f4549f);
            default:
                q qVar2 = this.f4541b;
                return qVar2.f4557n.a(j.r(d2, qVar2.f4548e, qVar2.f4549f));
        }
    }
}
