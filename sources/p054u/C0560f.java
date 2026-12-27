package p054u;

import B.j;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: u.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0560f implements Parcelable {
    public static final Parcelable.Creator<C0560f> CREATOR = new C0559e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6996h;

    public C0560f(int i2) {
        this.f6996h = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0560f) && this.f6996h == ((C0560f) obj).f6996h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6996h);
    }

    public final String toString() {
        return j.i(new StringBuilder("DefaultLazyKey(index="), this.f6996h, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f6996h);
    }
}
