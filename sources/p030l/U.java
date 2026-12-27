package p030l;

import A.F;
import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class U implements C {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5144c;

    public U(float f2, float f3, Object obj) {
        this.a = f2;
        this.f5143b = f3;
        this.f5144c = obj;
    }

    @Override // p030l.InterfaceC0385m
    public final q0 a(o0 o0Var) {
        Object obj = this.f5144c;
        return new F(this.a, this.f5143b, obj == null ? null : (AbstractC0390s) o0Var.a.k(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof U)) {
            return false;
        }
        U u2 = (U) obj;
        return u2.a == this.a && u2.f5143b == this.f5143b && j.a(u2.f5144c, this.f5144c);
    }

    public final int hashCode() {
        Object obj = this.f5144c;
        return Float.hashCode(this.f5143b) + B.j.a(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ U(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
