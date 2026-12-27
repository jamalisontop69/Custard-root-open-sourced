package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import android.os.Handler;

/* JADX INFO: renamed from: Y1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0236g implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f3637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3639m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3640n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f3641o;

    public /* synthetic */ C0236g(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, R1.d dVar, Context context) {
        this.f3634h = 2;
        this.f3639m = dVar;
        this.f3635i = interfaceC0119f0;
        this.f3636j = interfaceC0119f1;
        this.f3638l = interfaceC0119f2;
        this.f3640n = interfaceC0119f3;
        this.f3637k = context;
        this.f3641o = interfaceC0119f4;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3634h) {
            case 0:
                S1.b.c(this.f3635i, this.f3636j, this.f3638l, this.f3640n, (T.q) this.f3641o, this.f3637k, (Handler) this.f3639m);
                break;
            case 1:
                S1.b.c(this.f3635i, this.f3636j, this.f3638l, this.f3640n, (T.q) this.f3641o, this.f3637k, (Handler) this.f3639m);
                break;
            default:
                InterfaceC0119f0 interfaceC0119f0 = this.f3635i;
                if (!A1.c(interfaceC0119f0)) {
                    InterfaceC0119f0 interfaceC0119f1 = this.f3636j;
                    if (((Boolean) interfaceC0119f1.getValue()) != null) {
                        Boolean bool = (Boolean) interfaceC0119f1.getValue();
                        Boolean bool2 = Boolean.TRUE;
                        boolean z2 = !F1.j.a(bool, bool2);
                        interfaceC0119f0.setValue(bool2);
                        this.f3638l.setValue(Boolean.valueOf(z2));
                        InterfaceC0119f0 interfaceC0119f2 = this.f3640n;
                        interfaceC0119f2.setValue(null);
                        M1.A.p((InterfaceC0190y) this.f3639m, null, null, new s1(z2, this.f3637k, interfaceC0119f0, interfaceC0119f1, (InterfaceC0119f0) this.f3641o, interfaceC0119f2, null), 3);
                    }
                }
                break;
        }
        return p050s1.m.a;
    }

    public /* synthetic */ C0236g(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, Context context, InterfaceC0119f0 interfaceC0119f2, Handler handler, InterfaceC0119f0 interfaceC0119f3, T.q qVar, int i2) {
        this.f3634h = i2;
        this.f3635i = interfaceC0119f0;
        this.f3636j = interfaceC0119f1;
        this.f3637k = context;
        this.f3638l = interfaceC0119f2;
        this.f3639m = handler;
        this.f3640n = interfaceC0119f3;
        this.f3641o = qVar;
    }
}
