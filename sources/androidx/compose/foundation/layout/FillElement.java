package androidx.compose.foundation.layout;

import V.n;
import p030l.AbstractC0382j;
import p045r.A;
import p052t0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4046c;

    public FillElement(float f2, int i2) {
        this.f4045b = i2;
        this.f4046c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f4045b == fillElement.f4045b && this.f4046c == fillElement.f4046c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4046c) + (AbstractC0382j.c(this.f4045b) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        A a = new A();
        a.f6126u = this.f4045b;
        a.f6127v = this.f4046c;
        return a;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        A a = (A) nVar;
        a.f6126u = this.f4045b;
        a.f6127v = this.f4046c;
    }
}
