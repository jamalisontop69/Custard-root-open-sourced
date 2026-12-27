package S0;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class l extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f2794j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(z zVar, int i2) {
        super(1);
        this.f2793i = i2;
        this.f2794j = zVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2793i) {
            case 0:
                p046r0.r rVarT = ((p046r0.r) obj).T();
                F1.j.b(rVarT);
                this.f2794j.k(rVarT);
                break;
            case 1:
                O0.j jVar = new O0.j(((O0.j) obj).a);
                z zVar = this.f2794j;
                zVar.m1setPopupContentSizefhxjrPA(jVar);
                zVar.l();
                break;
            default:
                E1.a aVar = (E1.a) obj;
                z zVar2 = this.f2794j;
                Handler handler = zVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.b();
                } else {
                    Handler handler2 = zVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new R0.a(aVar, 2));
                    }
                }
                break;
        }
        return p050s1.m.a;
    }
}
