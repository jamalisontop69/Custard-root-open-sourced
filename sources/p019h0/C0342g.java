package p019h0;

import E1.a;
import F1.k;
import android.graphics.PathMeasure;
import p006c0.C0308j;
import p050s1.m;

/* JADX INFO: renamed from: h0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0342g extends k implements a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0342g f4755j = new C0342g(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0342g f4756k = new C0342g(0, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4757i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0342g(int i2, int i3) {
        super(i2);
        this.f4757i = i3;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f4757i) {
            case 0:
                return new C0308j(new PathMeasure());
            default:
                return m.a;
        }
    }
}
