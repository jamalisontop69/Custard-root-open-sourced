package p006c0;

import F1.j;
import android.graphics.Shader;
import p003b0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends AbstractC0313o {
    public Shader a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4410b = 9205357640488583168L;

    @Override // p006c0.AbstractC0313o
    public final void a(float f2, long j2, C0305g c0305g) {
        Shader shaderB = this.a;
        if (shaderB == null || !f.a(this.f4410b, j2)) {
            if (f.e(j2)) {
                shaderB = null;
                this.a = null;
                this.f4410b = 9205357640488583168L;
            } else {
                shaderB = b(j2);
                this.a = shaderB;
                this.f4410b = j2;
            }
        }
        long jC = I.c(c0305g.a.getColor());
        long j3 = C0316s.f4444b;
        if (!C0316s.c(jC, j3)) {
            c0305g.e(j3);
        }
        if (!j.a(c0305g.f4435c, shaderB)) {
            c0305g.h(shaderB);
        }
        if (c0305g.a.getAlpha() / 255.0f == f2) {
            return;
        }
        c0305g.c(f2);
    }

    public abstract Shader b(long j2);
}
