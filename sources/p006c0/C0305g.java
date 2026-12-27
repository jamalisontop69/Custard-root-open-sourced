package p006c0;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: c0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0305g {
    public final Paint a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4434b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f4435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0310l f4436d;

    public C0305g(Paint paint) {
        this.a = paint;
    }

    public final int a() {
        Paint.Cap strokeCap = this.a.getStrokeCap();
        int i2 = strokeCap == null ? -1 : AbstractC0306h.a[strokeCap.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int b() {
        Paint.Join strokeJoin = this.a.getStrokeJoin();
        int i2 = strokeJoin == null ? -1 : AbstractC0306h.f4437b[strokeJoin.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void c(float f2) {
        this.a.setAlpha((int) Math.rint(f2 * 255.0f));
    }

    public final void d(int i2) {
        if (I.n(this.f4434b, i2)) {
            return;
        }
        this.f4434b = i2;
        T.a.a(this.a, i2);
    }

    public final void e(long j2) {
        this.a.setColor(I.B(j2));
    }

    public final void f(C0310l c0310l) {
        this.f4436d = c0310l;
        this.a.setColorFilter(c0310l != null ? c0310l.a : null);
    }

    public final void g(int i2) {
        this.a.setFilterBitmap(!I.p(i2, 0));
    }

    public final void h(Shader shader) {
        this.f4435c = shader;
        this.a.setShader(shader);
    }

    public final void i(int i2) {
        Paint.Cap cap;
        if (I.q(i2, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (I.q(i2, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = I.q(i2, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.a.setStrokeCap(cap);
    }

    public final void j(int i2) {
        Paint.Join join;
        if (I.r(i2, 0)) {
            join = Paint.Join.MITER;
        } else if (I.r(i2, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = I.r(i2, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.a.setStrokeJoin(join);
    }

    public final void k(float f2) {
        this.a.setStrokeWidth(f2);
    }

    public final void l(int i2) {
        this.a.setStyle(i2 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
