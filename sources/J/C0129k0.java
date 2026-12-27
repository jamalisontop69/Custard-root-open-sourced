package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0129k0 extends T.w implements Parcelable, T.o, InterfaceC0119f0, W0 {
    public static final Parcelable.Creator<C0129k0> CREATOR = new C0125i0(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N0 f1921i;

    public C0129k0(int i2) {
        N0 n2 = new N0(i2);
        if (T.n.a.c() != null) {
            N0 n3 = new N0(i2);
            n3.a = 1;
            n2.f2930b = n3;
        }
        this.f1921i = n2;
    }

    @Override // T.v
    public final T.x a() {
        return this.f1921i;
    }

    @Override // T.v
    public final void b(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f1921i = (N0) xVar;
    }

    @Override // T.o
    public final Q0 c() {
        return Z.f1892m;
    }

    @Override // T.v
    public final T.x d(T.x xVar, T.x xVar2, T.x xVar3) {
        if (((N0) xVar2).f1850c == ((N0) xVar3).f1850c) {
            return xVar2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int g() {
        return ((N0) T.n.t(this.f1921i, this)).f1850c;
    }

    @Override // J.W0
    public Object getValue() {
        return Integer.valueOf(g());
    }

    public final void h(int i2) {
        T.g gVarK;
        N0 n2 = (N0) T.n.i(this.f1921i);
        if (n2.f1850c != i2) {
            N0 n3 = this.f1921i;
            synchronized (T.n.f2890b) {
                gVarK = T.n.k();
                ((N0) T.n.o(n3, this, gVarK, n2)).f1850c = i2;
            }
            T.n.n(gVarK, this);
        }
    }

    @Override // J.InterfaceC0119f0
    public void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((N0) T.n.i(this.f1921i)).f1850c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(g());
    }
}
