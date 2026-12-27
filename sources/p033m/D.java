package p033m;

import O0.j;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class D {
    public final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5384c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EdgeEffect f5385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EdgeEffect f5386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f5387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EdgeEffect f5388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EdgeEffect f5389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f5390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f5391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EdgeEffect f5392k;

    public D(Context context, int i2) {
        this.a = context;
        this.f5383b = i2;
    }

    public static boolean f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    public static boolean g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? C0411n.a.b(edgeEffect) : 0.0f) == 0.0f);
    }

    public final EdgeEffect a() {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.a;
        EdgeEffect edgeEffectA = i2 >= 31 ? C0411n.a.a(context, null) : new M(context);
        edgeEffectA.setColor(this.f5383b);
        if (!j.a(this.f5384c, 0L)) {
            long j2 = this.f5384c;
            edgeEffectA.setSize((int) (j2 >> 32), (int) (j2 & 4294967295L));
        }
        return edgeEffectA;
    }

    public final EdgeEffect b() {
        EdgeEffect edgeEffect = this.f5386e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f5386e = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect c() {
        EdgeEffect edgeEffect = this.f5387f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f5387f = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect d() {
        EdgeEffect edgeEffect = this.f5388g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f5388g = edgeEffectA;
        return edgeEffectA;
    }

    public final EdgeEffect e() {
        EdgeEffect edgeEffect = this.f5385d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectA = a();
        this.f5385d = edgeEffectA;
        return edgeEffectA;
    }
}
