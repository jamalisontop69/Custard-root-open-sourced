package p048s;

import E1.c;
import M1.InterfaceC0190y;
import O0.b;
import R1.d;
import java.util.List;
import java.util.Map;
import p039o.N;
import p046r0.I;
import p053t1.l;

/* JADX INFO: loaded from: classes.dex */
public final class o implements I {
    public final p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0190y f6418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f6419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f6421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final N f6425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f6426o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f6427q;

    public o(p pVar, int i2, boolean z2, float f2, I i3, float f3, boolean z3, d dVar, b bVar, long j2, List list, int i4, int i5, int i6, N n2, int i7, int i8) {
        this.a = pVar;
        this.f6413b = i2;
        this.f6414c = z2;
        this.f6415d = f2;
        this.f6416e = f3;
        this.f6417f = z3;
        this.f6418g = dVar;
        this.f6419h = bVar;
        this.f6420i = j2;
        this.f6421j = list;
        this.f6422k = i4;
        this.f6423l = i5;
        this.f6424m = i6;
        this.f6425n = n2;
        this.f6426o = i7;
        this.p = i8;
        this.f6427q = i3;
    }

    @Override // p046r0.I
    public final Map a() {
        return this.f6427q.a();
    }

    @Override // p046r0.I
    public final c b() {
        return this.f6427q.b();
    }

    @Override // p046r0.I
    public final void c() {
        this.f6427q.c();
    }

    @Override // p046r0.I
    public final int d() {
        return this.f6427q.d();
    }

    @Override // p046r0.I
    public final int e() {
        return this.f6427q.e();
    }

    public final boolean f(int i2, boolean z2) {
        p pVar;
        int i3;
        if (this.f6417f) {
            return false;
        }
        List list = this.f6421j;
        if (list.isEmpty() || (pVar = this.a) == null || (i3 = this.f6413b - i2) < 0 || i3 >= pVar.f6441o) {
            return false;
        }
        p pVar2 = (p) l.k0(list);
        p pVar3 = (p) l.p0(list);
        pVar2.getClass();
        pVar3.getClass();
        int i4 = this.f6423l;
        int i5 = this.f6422k;
        if (i2 < 0) {
            if (Math.min((pVar2.f6439m + pVar2.f6441o) - i5, (pVar3.f6439m + pVar3.f6441o) - i4) <= (-i2)) {
                return false;
            }
        } else if (Math.min(i5 - pVar2.f6439m, i4 - pVar3.f6439m) <= i2) {
            return false;
        }
        this.f6413b -= i2;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            p pVar4 = (p) list.get(i6);
            pVar4.getClass();
            pVar4.f6439m += i2;
            int[] iArr = pVar4.f6443r;
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                boolean z3 = pVar4.f6429c;
                if ((z3 && i7 % 2 == 1) || (!z3 && i7 % 2 == 0)) {
                    iArr[i7] = iArr[i7] + i2;
                }
            }
            if (z2) {
                int size2 = pVar4.f6428b.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    pVar4.f6438l.a(i8, pVar4.f6436j);
                }
            }
        }
        this.f6415d = i2;
        if (!this.f6414c && i2 > 0) {
            this.f6414c = true;
        }
        return true;
    }
}
