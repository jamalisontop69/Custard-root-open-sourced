package p045r;

import E1.c;
import F1.j;
import F1.k;
import p046r0.J;
import p046r0.O;
import p046r0.P;
import p050s1.m;

/* JADX INFO: renamed from: r.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0498v extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P[] f6241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0499w f6242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ J f6244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int[] f6245m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0498v(P[] pArr, C0499w c0499w, int i2, J j2, int[] iArr) {
        super(1);
        this.f6241i = pArr;
        this.f6242j = c0499w;
        this.f6243k = i2;
        this.f6244l = j2;
        this.f6245m = iArr;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        O o2 = (O) obj;
        P[] pArr = this.f6241i;
        int length = pArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            P p = pArr[i2];
            int i4 = i3 + 1;
            j.b(p);
            Object objN = p.N();
            M m2 = objN instanceof M ? (M) objN : null;
            O0.k layoutDirection = this.f6244l.getLayoutDirection();
            C0499w c0499w = this.f6242j;
            c0499w.getClass();
            C0501y c0501y = m2 != null ? m2.f6158c : null;
            int i5 = this.f6243k;
            O.d(o2, p, c0501y != null ? c0501y.a(i5 - p.f6274h, layoutDirection) : c0499w.f6246b.a(0, i5 - p.f6274h, layoutDirection), this.f6245m[i3]);
            i2++;
            i3 = i4;
        }
        return m.a;
    }
}
