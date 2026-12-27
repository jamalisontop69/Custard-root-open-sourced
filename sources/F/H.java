package F;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import p006c0.C0316s;

/* JADX INFO: loaded from: classes.dex */
public final class H extends RippleDrawable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0316s f684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f686k;

    public H(boolean z2) {
        super(ColorStateList.valueOf(-16777216), null, z2 ? new ColorDrawable(-1) : null);
        this.f683h = z2;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f683h) {
            this.f686k = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f686k = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f686k;
    }
}
