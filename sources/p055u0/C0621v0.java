package p055u0;

import E1.e;
import android.graphics.Matrix;
import p006c0.B;
import p006c0.I;

/* JADX INFO: renamed from: u0.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0621v0 {
    public final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f7412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f7413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f7414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f7415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7416f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7417g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7418h = true;

    public C0621v0(e eVar) {
        this.a = eVar;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.f7415e;
        if (fArrA == null) {
            fArrA = B.a();
            this.f7415e = fArrA;
        }
        if (this.f7417g) {
            this.f7418h = M.q(b(obj), fArrA);
            this.f7417g = false;
        }
        if (this.f7418h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.f7414d;
        if (fArrA == null) {
            fArrA = B.a();
            this.f7414d = fArrA;
        }
        if (!this.f7416f) {
            return fArrA;
        }
        Matrix matrix = this.f7412b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f7412b = matrix;
        }
        this.a.i(obj, matrix);
        Matrix matrix2 = this.f7413c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            I.w(matrix, fArrA);
            this.f7412b = matrix2;
            this.f7413c = matrix;
        }
        this.f7416f = false;
        return fArrA;
    }

    public final void c() {
        this.f7416f = true;
        this.f7417g = true;
    }
}
