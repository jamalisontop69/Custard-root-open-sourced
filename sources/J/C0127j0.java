package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0127j0 extends T.w implements Parcelable, T.o, InterfaceC0119f0, W0 {
    public static final Parcelable.Creator<C0127j0> CREATOR = new C0125i0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public M0 f1920i;

    public C0127j0(float f2) {
        M0 m2 = new M0(f2);
        if (T.n.a.c() != null) {
            M0 m3 = new M0(f2);
            m3.a = 1;
            m2.f2930b = m3;
        }
        this.f1920i = m2;
    }

    @Override // T.v
    public final T.x a() {
        return this.f1920i;
    }

    @Override // T.v
    public final void b(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f1920i = (M0) xVar;
    }

    @Override // T.o
    public final Q0 c() {
        return Z.f1892m;
    }

    @Override // T.v
    public final T.x d(T.x xVar, T.x xVar2, T.x xVar3) {
        if (((M0) xVar2).f1847c == ((M0) xVar3).f1847c) {
            return xVar2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float g() {
        return ((M0) T.n.t(this.f1920i, this)).f1847c;
    }

    @Override // J.W0
    public Object getValue() {
        return Float.valueOf(g());
    }

    public final void h(float f2) {
        T.g gVarK;
        M0 m2 = (M0) T.n.i(this.f1920i);
        if (m2.f1847c == f2) {
            return;
        }
        M0 m3 = this.f1920i;
        synchronized (T.n.f2890b) {
            gVarK = T.n.k();
            ((M0) T.n.o(m3, this, gVarK, m2)).f1847c = f2;
        }
        T.n.n(gVarK, this);
    }

    @Override // J.InterfaceC0119f0
    public void setValue(Object obj) {
        h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((M0) T.n.i(this.f1920i)).f1847c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(g());
    }
}
