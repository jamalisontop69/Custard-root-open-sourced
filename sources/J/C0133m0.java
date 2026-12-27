package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0133m0 implements Parcelable.ClassLoaderCreator {
    public static C0135n0 a(Parcel parcel, ClassLoader classLoader) {
        Z z2;
        if (classLoader == null) {
            classLoader = C0133m0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i2 = parcel.readInt();
        if (i2 == 0) {
            z2 = Z.f1889j;
        } else if (i2 == 1) {
            z2 = Z.f1892m;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("Unsupported MutableState policy " + i2 + " was restored");
            }
            z2 = Z.f1890k;
        }
        return new C0135n0(value, z2);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new C0135n0[i2];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
