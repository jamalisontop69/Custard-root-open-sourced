package p002b;

import E1.a;
import F.t;
import F1.j;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.M;
import p050s1.m;
import t1ramisu.app.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class k extends F1.k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l f4325j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(MainActivity mainActivity, int i2) {
        super(0);
        this.f4324i = i2;
        this.f4325j = mainActivity;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f4324i) {
            case 0:
                l lVar = this.f4325j;
                return new M(lVar.getApplication(), (MainActivity) lVar, lVar.getIntent() != null ? lVar.getIntent().getExtras() : null);
            case 1:
                this.f4325j.reportFullyDrawn();
                return m.a;
            case 2:
                l lVar2 = this.f4325j;
                return new r(lVar2.f4332m, new k((MainActivity) lVar2, 1));
            default:
                MainActivity mainActivity = (MainActivity) this.f4325j;
                A a = new A(new t(mainActivity, 6));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (j.a(Looper.myLooper(), Looper.getMainLooper())) {
                        mainActivity.f4327h.a(new f(a, mainActivity));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new V1.M(mainActivity, 5, a));
                    }
                }
                return a;
        }
    }
}
