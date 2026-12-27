package androidx.compose.foundation.layout;

import O0.e;
import V.n;
import p045r.T;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4062c;

    public UnspecifiedConstraintsElement(float f2, float f3) {
        this.f4061b = f2;
        this.f4062c = f3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f4061b, unspecifiedConstraintsElement.f4061b) && e.a(this.f4062c, unspecifiedConstraintsElement.f4062c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4062c) + (Float.hashCode(this.f4061b) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        T t2 = new T();
        t2.f6166u = this.f4061b;
        t2.f6167v = this.f4062c;
        return t2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        T t2 = (T) nVar;
        t2.f6166u = this.f4061b;
        t2.f6167v = this.f4062c;
    }
}
