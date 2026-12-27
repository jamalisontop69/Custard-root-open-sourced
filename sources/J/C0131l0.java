package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131l0 extends T.w implements Parcelable, T.o, InterfaceC0119f0, W0 {
    public static final Parcelable.Creator<C0131l0> CREATOR = new C0125i0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O0 f1923i;

    public C0131l0(long j2) {
        O0 o2 = new O0(j2);
        if (T.n.a.c() != null) {
            O0 o3 = new O0(j2);
            o3.a = 1;
            o2.f2930b = o3;
        }
        this.f1923i = o2;
    }

    @Override // T.v
    public final T.x a() {
        return this.f1923i;
    }

    @Override // T.v
    public final void b(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f1923i = (O0) xVar;
    }

    @Override // T.o
    public final Q0 c() {
        return Z.f1892m;
    }

    @Override // T.v
    public final T.x d(T.x xVar, T.x xVar2, T.x xVar3) {
        if (((O0) xVar2).f1856c == ((O0) xVar3).f1856c) {
            return xVar2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void g(long j2) {
        T.g gVarK;
        O0 o2 = (O0) T.n.i(this.f1923i);
        if (o2.f1856c != j2) {
            O0 o3 = this.f1923i;
            synchronized (T.n.f2890b) {
                gVarK = T.n.k();
                ((O0) T.n.o(o3, this, gVarK, o2)).f1856c = j2;
            }
            T.n.n(gVarK, this);
        }
    }

    @Override // J.W0
    public Object getValue() {
        return Long.valueOf(((O0) T.n.t(this.f1923i, this)).f1856c);
    }

    @Override // J.InterfaceC0119f0
    public void setValue(Object obj) {
        g(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((O0) T.n.i(this.f1923i)).f1856c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(((O0) T.n.t(this.f1923i, this)).f1856c);
    }
}
