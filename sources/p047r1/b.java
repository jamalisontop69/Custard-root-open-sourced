package p047r1;

import android.os.Parcel;
import android.util.SparseIntArray;
import p021i.C0351f;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f6339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f6340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f6343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6346k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0351f(), new C0351f(), new C0351f());
    }

    @Override // p047r1.a
    public final b a() {
        Parcel parcel = this.f6340e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f6345j;
        if (i2 == this.f6341f) {
            i2 = this.f6342g;
        }
        return new b(parcel, iDataPosition, i2, this.f6343h + "  ", this.a, this.f6337b, this.f6338c);
    }

    @Override // p047r1.a
    public final boolean e(int i2) {
        while (this.f6345j < this.f6342g) {
            int i3 = this.f6346k;
            if (i3 == i2) {
                return true;
            }
            if (String.valueOf(i3).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i4 = this.f6345j;
            Parcel parcel = this.f6340e;
            parcel.setDataPosition(i4);
            int i5 = parcel.readInt();
            this.f6346k = parcel.readInt();
            this.f6345j += i5;
        }
        return this.f6346k == i2;
    }

    @Override // p047r1.a
    public final void h(int i2) {
        int i3 = this.f6344i;
        SparseIntArray sparseIntArray = this.f6339d;
        Parcel parcel = this.f6340e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f6344i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, C0351f c0351f, C0351f c0351f2, C0351f c0351f3) {
        super(c0351f, c0351f2, c0351f3);
        this.f6339d = new SparseIntArray();
        this.f6344i = -1;
        this.f6346k = -1;
        this.f6340e = parcel;
        this.f6341f = i2;
        this.f6342g = i3;
        this.f6345j = i2;
        this.f6343h = str;
    }
}
