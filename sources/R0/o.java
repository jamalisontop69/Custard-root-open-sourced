package R0;

import J.AbstractC0145t;
import J.C0136o;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import p052t0.f0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f2671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f2672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC0145t f2673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.k f2674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2675m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ View f2676n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, E1.c cVar, C0136o c0136o, S.k kVar, int i2, View view) {
        super(0);
        this.f2671i = context;
        this.f2672j = cVar;
        this.f2673k = c0136o;
        this.f2674l = kVar;
        this.f2675m = i2;
        this.f2676n = view;
    }

    @Override // E1.a
    public final Object b() {
        KeyEvent.Callback callback = this.f2676n;
        F1.j.c(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        f0 f0Var = (f0) callback;
        return new s(this.f2671i, this.f2672j, (C0136o) this.f2673k, this.f2674l, this.f2675m, f0Var).getLayoutNode();
    }
}
