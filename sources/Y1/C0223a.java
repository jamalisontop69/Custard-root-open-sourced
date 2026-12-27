package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import android.os.Handler;

/* JADX INFO: renamed from: Y1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0223a implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3542h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f3544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f3548n;

    public /* synthetic */ C0223a(R1.d dVar, InterfaceC0119f0 interfaceC0119f0, E1.e eVar, Context context, V1.I i2, InterfaceC0119f0 interfaceC0119f1) {
        this.f3546l = dVar;
        this.f3543i = interfaceC0119f0;
        this.f3547m = eVar;
        this.f3544j = context;
        this.f3548n = i2;
        this.f3545k = interfaceC0119f1;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        Object obj2 = this.f3546l;
        int i2 = 3;
        Object obj3 = this.f3547m;
        Object obj4 = this.f3548n;
        switch (this.f3542h) {
            case 0:
                F1.j.e((J.L) obj, "$this$DisposableEffect");
                Handler handler = (Handler) obj4;
                B0 b2 = new B0(this.f3543i, i2, handler);
                W1.g gVar = (W1.g) obj2;
                gVar.getClass();
                gVar.f3213c.add(b2);
                b2.k(new W1.c(p053t1.l.w0(gVar.f3212b), gVar.f3214d == 0));
                gVar.b("_adb-tls-connect._tcp.");
                gVar.b("_adb-tls-pairing._tcp.");
                new Thread(new V1.B(this.f3544j, this.f3545k, handler, (InterfaceC0119f0) obj3)).start();
                return new C0250n(gVar, 0, b2);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                float f2 = A1.a;
                InterfaceC0119f0 interfaceC0119f0 = this.f3543i;
                if (!((Boolean) interfaceC0119f0.getValue()).booleanValue()) {
                    interfaceC0119f0.setValue(Boolean.TRUE);
                    InterfaceC0190y interfaceC0190y = (InterfaceC0190y) obj2;
                    M1.A.p(interfaceC0190y, null, null, new u1(zBooleanValue, (E1.e) obj3, this.f3544j, (V1.I) obj4, this.f3545k, interfaceC0119f0, null), 3);
                }
                return p050s1.m.a;
        }
    }

    public /* synthetic */ C0223a(W1.g gVar, InterfaceC0119f0 interfaceC0119f0, Handler handler, Context context, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2) {
        this.f3546l = gVar;
        this.f3543i = interfaceC0119f0;
        this.f3548n = handler;
        this.f3544j = context;
        this.f3545k = interfaceC0119f1;
        this.f3547m = interfaceC0119f2;
    }
}
