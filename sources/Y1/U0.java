package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0190y f3494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3500o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3501q;

    public /* synthetic */ U0(int i2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6, InterfaceC0190y interfaceC0190y, Context context) {
        this.f3493h = i2;
        this.f3494i = interfaceC0190y;
        this.f3495j = interfaceC0119f0;
        this.f3496k = interfaceC0119f1;
        this.f3497l = interfaceC0119f2;
        this.f3498m = context;
        this.f3499n = interfaceC0119f3;
        this.f3500o = interfaceC0119f4;
        this.p = interfaceC0119f5;
        this.f3501q = interfaceC0119f6;
    }

    @Override // E1.a
    public final Object b() {
        p050s1.m mVar = p050s1.m.a;
        switch (this.f3493h) {
            case 0:
                AbstractC0225a1.e(this.f3494i, this.f3495j, this.f3496k, this.f3497l, this.f3498m, this.f3499n, this.f3500o, this.p, this.f3501q, "Reloading SystemUX…", new V1.C(15));
                break;
            case 1:
                AbstractC0225a1.e(this.f3494i, this.f3495j, this.f3496k, this.f3497l, this.f3498m, this.f3499n, this.f3500o, this.p, this.f3501q, "Remounting SystemUX…", new V1.C(16));
                break;
            case 2:
                List list = AbstractC0225a1.a;
                InterfaceC0119f0 interfaceC0119f0 = this.f3495j;
                boolean zBooleanValue = ((Boolean) interfaceC0119f0.getValue()).booleanValue();
                InterfaceC0119f0 interfaceC0119f1 = this.f3496k;
                InterfaceC0119f0 interfaceC0119f2 = this.f3497l;
                if (!zBooleanValue) {
                    interfaceC0119f0.setValue(Boolean.TRUE);
                    interfaceC0119f1.setValue(Boolean.FALSE);
                    interfaceC0119f2.setValue("Tap again to restore the stock SystemUX shell.");
                } else {
                    V1.C c2 = new V1.C(17);
                    AbstractC0225a1.e(this.f3494i, this.f3499n, interfaceC0119f2, interfaceC0119f0, this.f3498m, interfaceC0119f1, this.f3500o, this.p, this.f3501q, "Restoring stock SystemUX…", c2);
                }
                break;
            default:
                AbstractC0225a1.e(this.f3494i, this.f3495j, this.f3496k, this.f3497l, this.f3498m, this.f3499n, this.f3500o, this.p, this.f3501q, "Mounting custom SystemUX…", new V1.C(18));
                break;
        }
        return mVar;
    }

    public /* synthetic */ U0(InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, InterfaceC0119f0 interfaceC0119f3, InterfaceC0119f0 interfaceC0119f4, InterfaceC0119f0 interfaceC0119f5, InterfaceC0119f0 interfaceC0119f6, InterfaceC0190y interfaceC0190y, Context context) {
        this.f3493h = 2;
        this.f3495j = interfaceC0119f0;
        this.f3496k = interfaceC0119f1;
        this.f3497l = interfaceC0119f2;
        this.f3494i = interfaceC0190y;
        this.f3499n = interfaceC0119f3;
        this.f3498m = context;
        this.f3500o = interfaceC0119f4;
        this.p = interfaceC0119f5;
        this.f3501q = interfaceC0119f6;
    }
}
