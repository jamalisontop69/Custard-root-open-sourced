package p019h0;

import S1.b;
import java.util.ArrayList;
import p006c0.C0316s;
import p006c0.P;

/* JADX INFO: renamed from: h0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340e {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f4741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0339d f4742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4743k;

    public C0340e(String str, float f2, float f3, float f4, float f5, long j2, int i2, boolean z2, int i3) {
        String str2 = (i3 & 1) != 0 ? "" : str;
        long j3 = (i3 & 32) != 0 ? C0316s.f4449g : j2;
        int i4 = (i3 & 64) != 0 ? 5 : i2;
        this.a = str2;
        this.f4734b = f2;
        this.f4735c = f3;
        this.f4736d = f4;
        this.f4737e = f5;
        this.f4738f = j3;
        this.f4739g = i4;
        this.f4740h = z2;
        ArrayList arrayList = new ArrayList();
        this.f4741i = arrayList;
        C0339d c0339d = new C0339d(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f4742j = c0339d;
        arrayList.add(c0339d);
    }

    public static void a(C0340e c0340e, ArrayList arrayList, P p) {
        c0340e.c();
        ArrayList arrayList2 = c0340e.f4741i;
        ((C0339d) arrayList2.get(arrayList2.size() - 1)).f4733j.add(new J("", arrayList, 0, p, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final C0341f b() {
        c();
        while (true) {
            ArrayList arrayList = this.f4741i;
            if (arrayList.size() <= 1) {
                C0339d c0339d = this.f4742j;
                C0341f c0341f = new C0341f(this.a, this.f4734b, this.f4735c, this.f4736d, this.f4737e, new F(c0339d.a, c0339d.f4725b, c0339d.f4726c, c0339d.f4727d, c0339d.f4728e, c0339d.f4729f, c0339d.f4730g, c0339d.f4731h, c0339d.f4732i, c0339d.f4733j), this.f4738f, this.f4739g, this.f4740h);
                this.f4743k = true;
                return c0341f;
            }
            c();
            C0339d c0339d2 = (C0339d) arrayList.remove(arrayList.size() - 1);
            ((C0339d) arrayList.get(arrayList.size() - 1)).f4733j.add(new F(c0339d2.a, c0339d2.f4725b, c0339d2.f4726c, c0339d2.f4727d, c0339d2.f4728e, c0339d2.f4729f, c0339d2.f4730g, c0339d2.f4731h, c0339d2.f4732i, c0339d2.f4733j));
        }
    }

    public final void c() {
        if (!this.f4743k) {
            return;
        }
        b.Y("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}
