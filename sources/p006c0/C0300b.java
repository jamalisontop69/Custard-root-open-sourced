package p006c0;

import F1.j;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import p003b0.c;
import p003b0.d;

/* JADX INFO: renamed from: c0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300b implements InterfaceC0315q {
    public Canvas a = AbstractC0301c.a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f4431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f4432c;

    @Override // p006c0.InterfaceC0315q
    public final void a(long j2, long j3, C0305g c0305g) {
        this.a.drawLine(c.d(j2), c.e(j2), c.d(j3), c.e(j3), c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void b(C0304f c0304f, long j2, C0305g c0305g) {
        this.a.drawBitmap(I.k(c0304f), c.d(j2), c.e(j2), c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void c() {
        this.a.restore();
    }

    @Override // p006c0.InterfaceC0315q
    public final void d(float f2, long j2, C0305g c0305g) {
        this.a.drawCircle(c.d(j2), c.e(j2), f2, c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void f(C0304f c0304f, long j2, long j3, long j4, long j5, C0305g c0305g) {
        if (this.f4431b == null) {
            this.f4431b = new Rect();
            this.f4432c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapK = I.k(c0304f);
        Rect rect = this.f4431b;
        j.b(rect);
        int i2 = (int) (j2 >> 32);
        rect.left = i2;
        int i3 = (int) (j2 & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j3 >> 32));
        rect.bottom = i3 + ((int) (j3 & 4294967295L));
        Rect rect2 = this.f4432c;
        j.b(rect2);
        int i4 = (int) (j4 >> 32);
        rect2.left = i4;
        int i5 = (int) (j4 & 4294967295L);
        rect2.top = i5;
        rect2.right = i4 + ((int) (j5 >> 32));
        rect2.bottom = i5 + ((int) (j5 & 4294967295L));
        canvas.drawBitmap(bitmapK, rect, rect2, c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void g(G g2, int i2) {
        Canvas canvas = this.a;
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0307i) g2).a, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p006c0.InterfaceC0315q
    public final void h(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                if (fArr[(i2 * 4) + i3] != (i2 == i3 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    I.v(matrix, fArr);
                    this.a.concat(matrix);
                    return;
                }
                i3++;
            }
            i2++;
        }
    }

    @Override // p006c0.InterfaceC0315q
    public final void i() {
        r.a.a(this.a, true);
    }

    @Override // p006c0.InterfaceC0315q
    public final void j(float f2, float f3) {
        this.a.scale(f2, f3);
    }

    @Override // p006c0.InterfaceC0315q
    public final void k() {
        this.a.save();
    }

    @Override // p006c0.InterfaceC0315q
    public final void l(d dVar, C0305g c0305g) {
        Canvas canvas = this.a;
        Paint paint = c0305g.a;
        canvas.saveLayer(dVar.a, dVar.f4366b, dVar.f4367c, dVar.f4368d, paint, 31);
    }

    @Override // p006c0.InterfaceC0315q
    public final void m(G g2, C0305g c0305g) {
        Canvas canvas = this.a;
        if (!(g2 instanceof C0307i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0307i) g2).a, c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void n(float f2, float f3, float f4, float f5, float f6, float f7, C0305g c0305g) {
        this.a.drawArc(f2, f3, f4, f5, f6, f7, false, c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void o() {
        r.a.a(this.a, false);
    }

    @Override // p006c0.InterfaceC0315q
    public final void p(float f2, float f3, float f4, float f5, int i2) {
        this.a.clipRect(f2, f3, f4, f5, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p006c0.InterfaceC0315q
    public final void q(float f2, float f3) {
        this.a.translate(f2, f3);
    }

    @Override // p006c0.InterfaceC0315q
    public final void r() {
        this.a.rotate(45.0f);
    }

    @Override // p006c0.InterfaceC0315q
    public final void s(float f2, float f3, float f4, float f5, C0305g c0305g) {
        this.a.drawRect(f2, f3, f4, f5, c0305g.a);
    }

    @Override // p006c0.InterfaceC0315q
    public final void t(float f2, float f3, float f4, float f5, float f6, float f7, C0305g c0305g) {
        this.a.drawRoundRect(f2, f3, f4, f5, f6, f7, c0305g.a);
    }
}
