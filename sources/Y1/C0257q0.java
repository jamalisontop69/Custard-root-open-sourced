package Y1;

import android.content.Context;

/* JADX INFO: renamed from: Y1.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0257q0 implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W1.r f3771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f3772j;

    public /* synthetic */ C0257q0(W1.r rVar, Context context, int i2) {
        this.f3770h = i2;
        this.f3771i = rVar;
        this.f3772j = context;
    }

    @Override // E1.a
    public final Object b() {
        p050s1.m mVar = p050s1.m.a;
        Context context = this.f3772j;
        W1.r rVar = this.f3771i;
        switch (this.f3770h) {
            case 0:
                W1.r rVar2 = W1.r.f3242o;
                rVar.I(context, false);
                break;
            case 1:
                rVar.getClass();
                rVar.a.setValue(W1.o.f3234h);
                rVar.D(null);
                rVar.f3245d.setValue("");
                rVar.F("");
                rVar.E(null);
                rVar.I(context, false);
                break;
            case 2:
                S1.b.z(rVar, context);
                break;
            case 3:
                S1.b.z(rVar, context);
                break;
            default:
                rVar.E(null);
                rVar.I(context, true);
                break;
        }
        return mVar;
    }
}
