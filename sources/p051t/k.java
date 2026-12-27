package p051t;

import O.m;
import java.util.List;
import p031l0.c;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f6541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f6544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f6545f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f6547h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f6546g = true;
    public final boolean a = true;

    public k(q qVar, int i2, int i3, j jVar, t tVar) {
        this.f6547h = qVar;
        this.f6541b = qVar;
        this.f6542c = i2;
        this.f6543d = i3;
        this.f6544e = jVar;
        this.f6545f = tVar;
    }

    public final long a(int i2, int i3) {
        int i4;
        q qVar = this.f6541b;
        if (i3 == 1) {
            i4 = qVar.a[i2];
        } else {
            int i5 = (i3 + i2) - 1;
            int[] iArr = qVar.f6596b;
            i4 = (iArr[i5] + qVar.a[i5]) - iArr[i2];
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (this.a) {
            if (i4 >= 0) {
                return c.p(i4, i4, 0, Integer.MAX_VALUE);
            }
            c.R("width(" + i4 + ") must be >= 0");
            throw null;
        }
        if (i4 >= 0) {
            return c.p(0, Integer.MAX_VALUE, i4, i4);
        }
        c.R("height(" + i4 + ") must be >= 0");
        throw null;
    }

    public final p b(int i2) {
        m mVarB = this.f6545f.b(i2);
        List list = (List) mVarB.f2368b;
        int size = list.size();
        int i3 = mVarB.a;
        int i4 = (size == 0 || i3 + size == this.f6542c) ? 0 : this.f6543d;
        o[] oVarArr = new o[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = (int) ((b) list.get(i6)).a;
            o oVarA = this.f6544e.a(i3 + i6, a(i5, i7), i5, i7, i4);
            i5 += i7;
            oVarArr[i6] = oVarA;
        }
        return new p(i2, oVarArr, this.f6547h, (List) mVarB.f2368b, this.f6546g, i4);
    }
}
