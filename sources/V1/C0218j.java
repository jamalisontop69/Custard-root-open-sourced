package V1;

import J.InterfaceC0119f0;
import android.content.Context;

/* JADX INFO: renamed from: V1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0218j implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f3123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3124j;

    public /* synthetic */ C0218j(Context context, InterfaceC0119f0 interfaceC0119f0, int i2) {
        this.f3122h = i2;
        this.f3123i = context;
        this.f3124j = interfaceC0119f0;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        H h2 = (H) obj;
        switch (this.f3122h) {
            case 0:
                F1.j.e(h2, "s2");
                this.f3124j.setValue(h2);
                h2.b(this.f3123i);
                break;
            case 1:
                F1.j.e(h2, "it");
                this.f3124j.setValue(h2);
                h2.b(this.f3123i);
                break;
            case 2:
                F1.j.e(h2, "it");
                this.f3124j.setValue(h2);
                h2.b(this.f3123i);
                break;
            default:
                F1.j.e(h2, "it");
                this.f3124j.setValue(h2);
                h2.b(this.f3123i);
                break;
        }
        return p050s1.m.a;
    }
}
