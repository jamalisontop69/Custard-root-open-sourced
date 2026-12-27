package p007c1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class w extends AnimatorListenerAdapter {
    public final /* synthetic */ C a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4492b;

    public w(View view, C c2) {
        this.a = c2;
        this.f4492b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C c2 = this.a;
        c2.a.c(1.0f);
        y.d(this.f4492b, c2);
    }
}
