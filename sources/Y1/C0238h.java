package Y1;

import J.InterfaceC0119f0;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: Y1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0238h implements E1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f3647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3648k;

    public /* synthetic */ C0238h(Object obj, Object obj2, Object obj3, int i2) {
        this.f3645h = i2;
        this.f3646i = obj;
        this.f3647j = obj2;
        this.f3648k = obj3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f3645h) {
            case 0:
                ((SharedPreferences) this.f3646i).edit().putBoolean("paired", false).apply();
                ((InterfaceC0119f0) this.f3647j).setValue(Boolean.FALSE);
                ((InterfaceC0119f0) this.f3648k).setValue("");
                break;
            default:
                f1 f1Var = (f1) this.f3648k;
                ((E1.c) this.f3646i).k(V1.H.a((V1.H) this.f3647j, false, false, false, false, 0, f1Var.a, false, 191));
                e1.c(f1Var.a);
                break;
        }
        return p050s1.m.a;
    }
}
