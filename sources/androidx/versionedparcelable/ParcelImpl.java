package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import e.a;
import p047r1.b;
import p047r1.c;

/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f4295h;

    public ParcelImpl(Parcel parcel) {
        this.f4295h = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        new b(parcel).i(this.f4295h);
    }
}
