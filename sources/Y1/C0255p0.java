package Y1;

import M1.InterfaceC0190y;
import android.app.Activity;
import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: Y1.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0255p0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f3756m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W1.r f3757n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0255p0(W1.r rVar, Context context, p062w1.d dVar) {
        super(2, dVar);
        this.f3756m = context;
        this.f3757n = rVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0255p0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0255p0(this.f3757n, this.f3756m, dVar);
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3755l;
        if (i2 == 0) {
            S0.h.R(obj);
            int i3 = Build.VERSION.SDK_INT;
            Context context = this.f3756m;
            if (i3 >= 33 && context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 42);
                }
            }
            T1.d dVar = M1.G.f2211b;
            C0253o0 c0253o0 = new C0253o0(this.f3757n, context, null);
            this.f3755l = 1;
            if (M1.A.w(dVar, c0253o0, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S0.h.R(obj);
        }
        return p050s1.m.a;
    }
}
