package p006c0;

import F1.j;
import android.graphics.Path;
import android.graphics.RectF;
import p003b0.d;

/* JADX INFO: renamed from: c0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0307i implements G {
    public final Path a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f4438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f4439c;

    public C0307i(Path path) {
        this.a = path;
    }

    public final d c() {
        if (this.f4438b == null) {
            this.f4438b = new RectF();
        }
        RectF rectF = this.f4438b;
        j.b(rectF);
        this.a.computeBounds(rectF, true);
        return new d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean d(G g2, G g3, int i2) {
        Path.Op op;
        if (i2 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i2 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i2 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i2 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0307i) g2).a;
        if (g3 instanceof C0307i) {
            return this.a.op(path, ((C0307i) g3).a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.a.reset();
    }

    public final void f(int i2) {
        this.a.setFillType(i2 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
