package androidx.compose.foundation.layout;

import B.j;
import O0.e;
import V.n;
import p045r.I;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4054e;

    public PaddingElement(float f2, float f3, float f4, float f5) {
        this.f4051b = f2;
        this.f4052c = f3;
        this.f4053d = f4;
        this.f4054e = f5;
        if ((f2 < 0.0f && !e.a(f2, Float.NaN)) || ((f3 < 0.0f && !e.a(f3, Float.NaN)) || ((f4 < 0.0f && !e.a(f4, Float.NaN)) || (f5 < 0.0f && !e.a(f5, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f4051b, paddingElement.f4051b) && e.a(this.f4052c, paddingElement.f4052c) && e.a(this.f4053d, paddingElement.f4053d) && e.a(this.f4054e, paddingElement.f4054e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + j.a(this.f4054e, j.a(this.f4053d, j.a(this.f4052c, Float.hashCode(this.f4051b) * 31, 31), 31), 31);
    }

    @Override // p052t0.Q
    public final n j() {
        I i2 = new I();
        i2.f6148u = this.f4051b;
        i2.f6149v = this.f4052c;
        i2.f6150w = this.f4053d;
        i2.f6151x = this.f4054e;
        i2.f6152y = true;
        return i2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        I i2 = (I) nVar;
        i2.f6148u = this.f4051b;
        i2.f6149v = this.f4052c;
        i2.f6150w = this.f4053d;
        i2.f6151x = this.f4054e;
        i2.f6152y = true;
    }
}
