package p006c0;

import F1.j;
import M1.C0183q;
import android.graphics.Path;
import android.graphics.RectF;
import p003b0.a;
import p003b0.d;
import p003b0.e;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public interface G {
    static void a(G g2, d dVar) {
        Path.Direction direction;
        C0307i c0307i = (C0307i) g2;
        float f2 = dVar.a;
        if (!Float.isNaN(f2)) {
            float f3 = dVar.f4366b;
            if (!Float.isNaN(f3)) {
                float f4 = dVar.f4367c;
                if (!Float.isNaN(f4)) {
                    float f5 = dVar.f4368d;
                    if (!Float.isNaN(f5)) {
                        if (c0307i.f4438b == null) {
                            c0307i.f4438b = new RectF();
                        }
                        RectF rectF = c0307i.f4438b;
                        j.b(rectF);
                        rectF.set(f2, f3, f4, f5);
                        RectF rectF2 = c0307i.f4438b;
                        j.b(rectF2);
                        int iC = AbstractC0382j.c(1);
                        if (iC == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (iC != 1) {
                                throw new C0183q();
                            }
                            direction = Path.Direction.CW;
                        }
                        c0307i.a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void b(G g2, e eVar) {
        Path.Direction direction;
        C0307i c0307i = (C0307i) g2;
        if (c0307i.f4438b == null) {
            c0307i.f4438b = new RectF();
        }
        RectF rectF = c0307i.f4438b;
        j.b(rectF);
        rectF.set(eVar.a, eVar.f4369b, eVar.f4370c, eVar.f4371d);
        if (c0307i.f4439c == null) {
            c0307i.f4439c = new float[8];
        }
        float[] fArr = c0307i.f4439c;
        j.b(fArr);
        long j2 = eVar.f4372e;
        fArr[0] = a.b(j2);
        fArr[1] = a.c(j2);
        long j3 = eVar.f4373f;
        fArr[2] = a.b(j3);
        fArr[3] = a.c(j3);
        long j4 = eVar.f4374g;
        fArr[4] = a.b(j4);
        fArr[5] = a.c(j4);
        long j5 = eVar.f4375h;
        fArr[6] = a.b(j5);
        fArr[7] = a.c(j5);
        RectF rectF2 = c0307i.f4438b;
        j.b(rectF2);
        float[] fArr2 = c0307i.f4439c;
        j.b(fArr2);
        int iC = AbstractC0382j.c(1);
        if (iC == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (iC != 1) {
                throw new C0183q();
            }
            direction = Path.Direction.CW;
        }
        c0307i.a.addRoundRect(rectF2, fArr2, direction);
    }
}
