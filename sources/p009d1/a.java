package p009d1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f4567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4568c;

    public a(int i2, h hVar, int i3) {
        this.a = i2;
        this.f4567b = hVar;
        this.f4568c = i3;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.a);
        this.f4567b.a.performAction(this.f4568c, bundle);
    }
}
