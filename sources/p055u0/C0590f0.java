package p055u0;

import E1.e;
import F1.k;
import J.r;
import android.graphics.Matrix;
import android.view.View;
import p050s1.m;

/* JADX INFO: renamed from: u0.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0590f0 extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0590f0 f7248j = new C0590f0(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0590f0 f7249k = new C0590f0(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0590f0 f7250l = new C0590f0(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7251i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0590f0(int i2, int i3) {
        super(i2);
        this.f7251i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f7251i) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                }
                break;
            case 1:
                ((C0) obj).a((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return m.a;
    }
}
