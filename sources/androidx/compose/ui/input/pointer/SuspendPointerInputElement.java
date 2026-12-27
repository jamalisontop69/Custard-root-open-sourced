package androidx.compose.ui.input.pointer;

import E1.e;
import F1.j;
import V.n;
import java.util.Arrays;
import p037n0.F;
import p052t0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f4201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f4202e;

    public SuspendPointerInputElement(Object obj, Object obj2, e eVar, int i2) {
        obj2 = (i2 & 2) != 0 ? null : obj2;
        this.f4199b = obj;
        this.f4200c = obj2;
        this.f4201d = null;
        this.f4202e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!j.a(this.f4199b, suspendPointerInputElement.f4199b) || !j.a(this.f4200c, suspendPointerInputElement.f4200c)) {
            return false;
        }
        Object[] objArr = this.f4201d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f4201d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f4201d != null) {
            return false;
        }
        return this.f4202e == suspendPointerInputElement.f4202e;
    }

    public final int hashCode() {
        Object obj = this.f4199b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f4200c;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f4201d;
        return this.f4202e.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // p052t0.Q
    public final n j() {
        return new F(this.f4199b, this.f4200c, this.f4201d, this.f4202e);
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        F f2 = (F) nVar;
        Object obj = f2.f5679u;
        Object obj2 = this.f4199b;
        boolean z2 = !j.a(obj, obj2);
        f2.f5679u = obj2;
        Object obj3 = f2.f5680v;
        Object obj4 = this.f4200c;
        if (!j.a(obj3, obj4)) {
            z2 = true;
        }
        f2.f5680v = obj4;
        Object[] objArr = f2.f5681w;
        Object[] objArr2 = this.f4201d;
        if (objArr != null && objArr2 == null) {
            z2 = true;
        }
        if (objArr == null && objArr2 != null) {
            z2 = true;
        }
        boolean z3 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z2 : true;
        f2.f5681w = objArr2;
        if (z3) {
            f2.K0();
        }
        f2.f5682x = this.f4202e;
    }
}
