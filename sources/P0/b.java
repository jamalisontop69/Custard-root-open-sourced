package P0;

import p021i.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile I f2438b = new I();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f2439c;

    static {
        Object[] objArr = new Object[0];
        f2439c = objArr;
        synchronized (objArr) {
            f2438b.d((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f2438b.d((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f2438b.d((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f2438b.d((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f2438b.d((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f2438b.f4894h[0] / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f2) {
        float f3;
        a cVar;
        if (f2 < 1.03f) {
            return null;
        }
        int i2 = (int) (f2 * 100.0f);
        a aVar = (a) f2438b.c(i2);
        if (aVar != null) {
            return aVar;
        }
        I i3 = f2438b;
        int iA = p024j.a.a(i3.f4894h, i3.f4896j, i2);
        if (iA >= 0) {
            return (a) f2438b.f4895i[iA];
        }
        int i4 = -(iA + 1);
        int i5 = i4 - 1;
        if (i4 >= f2438b.f4896j) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f2});
            b(f2, cVar2);
            return cVar2;
        }
        float[] fArr = a;
        if (i5 < 0) {
            cVar = new c(fArr, fArr);
            f3 = 1.0f;
        } else {
            f3 = f2438b.f4894h[i5] / 100.0f;
            cVar = (a) f2438b.f4895i[i5];
        }
        float f4 = f2438b.f4894h[i4] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f3 == f4 ? 0.0f : (f2 - f3) / (f4 - f3))) * 1.0f) + 0.0f;
        a aVar2 = (a) f2438b.f4895i[i4];
        float[] fArr2 = new float[9];
        for (int i6 = 0; i6 < 9; i6++) {
            float f5 = fArr[i6];
            float fA = cVar.a(f5);
            fArr2[i6] = ((aVar2.a(f5) - fA) * fMax) + fA;
        }
        c cVar3 = new c(fArr, fArr2);
        b(f2, cVar3);
        return cVar3;
    }

    public static void b(float f2, c cVar) {
        synchronized (f2439c) {
            I iA = f2438b.clone();
            iA.d((int) (f2 * 100.0f), cVar);
            f2438b = iA;
        }
    }
}
