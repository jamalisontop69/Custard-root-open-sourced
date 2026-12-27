package p039o;

import E1.c;
import F1.k;
import J.C0114d;
import J.InterfaceC0142r0;
import J.X0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p037n0.q;
import p037n0.s;

/* JADX INFO: renamed from: o.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0437e extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0437e f5959j = new C0437e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0437e f5960k = new C0437e(1, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5961i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0437e(int i2, int i3) {
        super(i2);
        this.f5961i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f5961i) {
            case 0:
                InterfaceC0142r0 interfaceC0142r0 = (InterfaceC0142r0) obj;
                X0 x2 = AndroidCompositionLocals_androidKt.f4208b;
                interfaceC0142r0.getClass();
                if (((Context) C0114d.N(interfaceC0142r0, x2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC0441g.f5970b;
                }
                InterfaceC0435d.a.getClass();
                return C0433c.f5953c;
            default:
                return Boolean.valueOf(!q.e(((s) obj).f5723i, 2));
        }
    }
}
