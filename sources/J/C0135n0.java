package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0135n0 extends T.w implements Parcelable, T.o {
    public static final Parcelable.Creator<C0135n0> CREATOR = new C0133m0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Q0 f1925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public P0 f1926j;

    public C0135n0(Object obj, Q0 q0) {
        this.f1925i = q0;
        P0 p2 = new P0(obj);
        if (T.n.a.c() != null) {
            P0 p3 = new P0(obj);
            p3.a = 1;
            p2.f2930b = p3;
        }
        this.f1926j = p2;
    }

    @Override // T.v
    public final T.x a() {
        return this.f1926j;
    }

    @Override // T.v
    public final void b(T.x xVar) {
        F1.j.c(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f1926j = (P0) xVar;
    }

    @Override // T.o
    public final Q0 c() {
        return this.f1925i;
    }

    @Override // T.v
    public final T.x d(T.x xVar, T.x xVar2, T.x xVar3) {
        if (this.f1925i.a(((P0) xVar2).f1857c, ((P0) xVar3).f1857c)) {
            return xVar2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // J.W0
    public final Object getValue() {
        return ((P0) T.n.t(this.f1926j, this)).f1857c;
    }

    @Override // J.InterfaceC0119f0
    public final void setValue(Object obj) {
        T.g gVarK;
        P0 p2 = (P0) T.n.i(this.f1926j);
        if (this.f1925i.a(p2.f1857c, obj)) {
            return;
        }
        P0 p3 = this.f1926j;
        synchronized (T.n.f2890b) {
            gVarK = T.n.k();
            ((P0) T.n.o(p3, this, gVarK, p2)).f1857c = obj;
        }
        T.n.n(gVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((P0) T.n.i(this.f1926j)).f1857c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3;
        parcel.writeValue(getValue());
        Z z2 = Z.f1889j;
        Q0 q0 = this.f1925i;
        if (F1.j.a(q0, z2)) {
            i3 = 0;
        } else if (F1.j.a(q0, Z.f1892m)) {
            i3 = 1;
        } else {
            if (!F1.j.a(q0, Z.f1890k)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i3 = 2;
        }
        parcel.writeInt(i3);
    }
}
