package W1;

import C.P;
import J.C0135n0;
import V1.D;
import Y1.N0;
import Y1.S;
import android.content.Context;
import android.graphics.Movie;
import android.net.nsd.NsdServiceInfo;
import android.os.Handler;
import android.os.Looper;
import java.text.SimpleDateFormat;
import java.util.List;
import t1ramisu.app.root.BootRootService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements E1.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3209i;

    public /* synthetic */ d(Object obj, int i2) {
        this.f3208h = i2;
        this.f3209i = obj;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean z2 = false;
        int i2 = 1;
        switch (this.f3208h) {
            case 0:
                return Boolean.valueOf(((h) obj).f3215b == ((NsdServiceInfo) this.f3209i).getPort());
            case 1:
                h hVar = (h) obj;
                String str = hVar.a;
                h hVar2 = (h) this.f3209i;
                if (F1.j.a(str, hVar2.a) && hVar.f3216c == hVar2.f3216c) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 2:
                String str2 = (String) obj;
                boolean z3 = BootRootService.f6927l;
                F1.j.e(str2, "p");
                ((r) this.f3209i).w("WARN", str2);
                return p050s1.m.a;
            case 3:
                p048s.h hVar3 = (p048s.h) obj;
                F1.j.e(hVar3, "$this$LazyColumn");
                List list = (List) this.f3209i;
                hVar3.a.a(list.size(), new p048s.g(new P(4, list), new R.a(-632812321, new K0.c(list, i2), true)));
                return p050s1.m.a;
            case 4:
                Context context = (Context) obj;
                F1.j.e(context, "ctx");
                return new S(context, (Movie) this.f3209i);
            case 5:
                Context context2 = (Context) obj;
                F1.j.e(context2, "app");
                SimpleDateFormat simpleDateFormat = D.a;
                return D.c(context2, ((N0) this.f3209i).a);
            default:
                Z1.b bVar = (Z1.b) obj;
                if (bVar != null) {
                    C0135n0 c0135n0 = Z1.d.a;
                    if (((Z1.c) Z1.d.a.getValue()) == Z1.c.f3926k) {
                        new Handler(Looper.getMainLooper()).post(new Z1.a((Context) this.f3209i, bVar, 0));
                    }
                }
                return p050s1.m.a;
        }
    }
}
