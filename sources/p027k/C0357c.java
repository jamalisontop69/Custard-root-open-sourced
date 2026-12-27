package p027k;

import E1.c;
import F1.k;
import p006c0.C0316s;
import p006c0.S;
import p008d0.d;
import p030l.AbstractC0377e;
import p030l.C0388p;
import p030l.r;

/* JADX INFO: renamed from: k.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0357c extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0357c f5028j = new C0357c(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0357c f5029k = new C0357c(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0357c f5030l = new C0357c(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0357c f5031m = new C0357c(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0357c f5032n = new C0357c(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0357c f5033o = new C0357c(1, 5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5034i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0357c(int i2, int i3) {
        super(i2);
        this.f5034i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f5034i) {
            case 0:
                return obj;
            case 1:
                long jA = C0316s.a(((C0316s) obj).a, d.f4524t);
                return new r(C0316s.d(jA), C0316s.h(jA), C0316s.g(jA), C0316s.e(jA));
            case 2:
                long j2 = ((S) obj).a;
                return new C0388p(S.b(j2), S.c(j2));
            case 3:
                C0388p c0388p = (C0388p) obj;
                float f2 = c0388p.a;
                return new S((((long) Float.floatToRawIntBits(c0388p.f5287b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
            case 4:
                return AbstractC0377e.l(0.0f, null, 7);
            default:
                return C.f4993c;
        }
    }
}
