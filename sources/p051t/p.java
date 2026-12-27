package p051t;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o[] f6589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f6590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f6591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6595h;

    public p(int i2, o[] oVarArr, q qVar, List list, boolean z2, int i3) {
        this.a = i2;
        this.f6589b = oVarArr;
        this.f6590c = qVar;
        this.f6591d = list;
        this.f6592e = z2;
        this.f6593f = i3;
        int iMax = 0;
        for (o oVar : oVarArr) {
            iMax = Math.max(iMax, oVar.f6583m);
        }
        this.f6594g = iMax;
        int i4 = iMax + this.f6593f;
        this.f6595h = i4 >= 0 ? i4 : 0;
    }

    public final o[] a(int i2, int i3, int i4) {
        o[] oVarArr = this.f6589b;
        int length = oVarArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            o oVar = oVarArr[i5];
            int i8 = i6 + 1;
            int i9 = (int) ((b) this.f6591d.get(i6)).a;
            int i10 = this.f6590c.f6596b[i7];
            int i11 = this.a;
            boolean z2 = this.f6592e;
            oVar.h(i2, i10, i3, i4, z2 ? i11 : i7, z2 ? i7 : i11);
            i7 += i9;
            i5++;
            i6 = i8;
        }
        return oVarArr;
    }
}
