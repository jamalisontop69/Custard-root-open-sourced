package p002b;

import E1.a;
import E1.c;
import F1.j;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class w implements OnBackAnimationCallback {
    public final /* synthetic */ c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f4352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f4353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f4354d;

    public w(c cVar, c cVar2, a aVar, a aVar2) {
        this.a = cVar;
        this.f4352b = cVar2;
        this.f4353c = aVar;
        this.f4354d = aVar2;
    }

    public final void onBackCancelled() {
        this.f4354d.b();
    }

    public final void onBackInvoked() {
        this.f4353c.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        j.e(backEvent, "backEvent");
        this.f4352b.k(new C0295b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        j.e(backEvent, "backEvent");
        this.a.k(new C0295b(backEvent));
    }
}
