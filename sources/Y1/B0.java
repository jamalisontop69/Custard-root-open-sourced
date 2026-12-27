package Y1;

import J.InterfaceC0119f0;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3330j;

    public /* synthetic */ B0(Object obj, int i2, Object obj2) {
        this.f3328h = i2;
        this.f3329i = obj;
        this.f3330j = obj2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3328h) {
            case 0:
                ((E1.c) this.f3329i).k(V1.H.a((V1.H) this.f3330j, false, ((Boolean) obj).booleanValue(), false, false, 0, null, false, 253));
                break;
            case 1:
                ((E1.c) this.f3329i).k(V1.H.a((V1.H) this.f3330j, false, false, ((Boolean) obj).booleanValue(), false, 0, null, false, 251));
                break;
            case 2:
                ((E1.c) this.f3329i).k(V1.H.a((V1.H) this.f3330j, false, false, false, false, 0, null, ((Boolean) obj).booleanValue(), 127));
                break;
            default:
                W1.c cVar = (W1.c) obj;
                F1.j.e(cVar, "upd");
                S1.b.e((Handler) this.f3330j, new W1.m(cVar, 4, (InterfaceC0119f0) this.f3329i));
                break;
        }
        return p050s1.m.a;
    }
}
