package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0125i0 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ C0125i0(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new C0127j0(parcel.readFloat());
            case 1:
                return new C0129k0(parcel.readInt());
            default:
                return new C0131l0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new C0127j0[i2];
            case 1:
                return new C0129k0[i2];
            default:
                return new C0131l0[i2];
        }
    }
}
