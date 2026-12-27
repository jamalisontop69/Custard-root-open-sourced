package V1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import Y1.A1;
import Y1.w1;
import android.content.Context;

/* JADX INFO: renamed from: V1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0217i implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f3120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f3121m;

    public /* synthetic */ C0217i(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, int i2) {
        this.f3116h = i2;
        this.f3117i = interfaceC0119f0;
        this.f3118j = interfaceC0119f1;
        this.f3119k = interfaceC0119f2;
        this.f3120l = interfaceC0119f3;
        this.f3121m = interfaceC0119f4;
    }

    @Override // E1.a
    public final Object b() {
        InterfaceC0119f0 interfaceC0119f0 = this.f3117i;
        p050s1.m mVar = p050s1.m.a;
        Object obj = this.f3118j;
        Object obj2 = this.f3119k;
        Object obj3 = this.f3121m;
        Object obj4 = this.f3120l;
        switch (this.f3116h) {
            case 0:
                s.a(interfaceC0119f0, (InterfaceC0119f0) obj, (InterfaceC0119f0) obj2, (InterfaceC0119f0) obj4, (InterfaceC0119f0) obj3);
                break;
            case 1:
                s.a(interfaceC0119f0, (InterfaceC0119f0) obj, (InterfaceC0119f0) obj2, (InterfaceC0119f0) obj4, (InterfaceC0119f0) obj3);
                break;
            default:
                float f2 = A1.a;
                InterfaceC0119f0 interfaceC0119f1 = this.f3117i;
                if (!((Boolean) interfaceC0119f1.getValue()).booleanValue()) {
                    interfaceC0119f1.setValue(Boolean.TRUE);
                    InterfaceC0190y interfaceC0190y = (InterfaceC0190y) obj;
                    M1.A.p(interfaceC0190y, null, null, new w1((E1.e) obj2, (Context) obj4, (I) obj3, interfaceC0119f1, null), 3);
                }
                break;
        }
        return mVar;
    }

    public /* synthetic */ C0217i(R1.d dVar, InterfaceC0119f0 interfaceC0119f0, E1.e eVar, Context context, I i2) {
        this.f3116h = 2;
        this.f3118j = dVar;
        this.f3117i = interfaceC0119f0;
        this.f3119k = eVar;
        this.f3120l = context;
        this.f3121m = i2;
    }
}
