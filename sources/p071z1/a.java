package p071z1;

import F1.j;
import java.io.Serializable;
import p053t1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a extends e implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Enum[] f7906h;

    public a(Enum[] enumArr) {
        this.f7906h = enumArr;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f7906h.length;
    }

    @Override // p053t1.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r4 = (Enum) obj;
        j.e(r4, "element");
        int iOrdinal = r4.ordinal();
        Enum[] enumArr = this.f7906h;
        j.e(enumArr, "<this>");
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r4;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Enum[] enumArr = this.f7906h;
        int length = enumArr.length;
        if (i2 < 0 || i2 >= length) {
            throw new IndexOutOfBoundsException(B.j.g("index: ", i2, ", size: ", length));
        }
        return enumArr[i2];
    }

    @Override // p053t1.e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r4 = (Enum) obj;
        j.e(r4, "element");
        int iOrdinal = r4.ordinal();
        Enum[] enumArr = this.f7906h;
        j.e(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r4) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p053t1.e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r2 = (Enum) obj;
        j.e(r2, "element");
        return indexOf(r2);
    }
}
