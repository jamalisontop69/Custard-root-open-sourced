package androidx.compose.foundation.layout;

import B.j;
import O0.e;
import V.n;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4060f;

    public SizeElement(float f2, float f3, float f4, float f5, boolean z2) {
        this.f4056b = f2;
        this.f4057c = f3;
        this.f4058d = f4;
        this.f4059e = f5;
        this.f4060f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f4056b, sizeElement.f4056b) && e.a(this.f4057c, sizeElement.f4057c) && e.a(this.f4058d, sizeElement.f4058d) && e.a(this.f4059e, sizeElement.f4059e) && this.f4060f == sizeElement.f4060f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4060f) + j.a(this.f4059e, j.a(this.f4058d, j.a(this.f4057c, Float.hashCode(this.f4056b) * 31, 31), 31), 31);
    }

    @Override // p052t0.Q
    public final n j() {
        p045r.Q q2 = new p045r.Q();
        q2.f6160u = this.f4056b;
        q2.f6161v = this.f4057c;
        q2.f6162w = this.f4058d;
        q2.f6163x = this.f4059e;
        q2.f6164y = this.f4060f;
        return q2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        p045r.Q q2 = (p045r.Q) nVar;
        q2.f6160u = this.f4056b;
        q2.f6161v = this.f4057c;
        q2.f6162w = this.f4058d;
        q2.f6163x = this.f4059e;
        q2.f6164y = this.f4060f;
    }

    public /* synthetic */ SizeElement(float f2, float f3, float f4, float f5, int i2) {
        this((i2 & 1) != 0 ? Float.NaN : f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, true);
    }
}
