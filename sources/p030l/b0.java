package p030l;

import E1.a;
import E1.c;
import F1.k;
import O0.e;
import O0.f;
import O0.h;
import O0.j;
import S1.b;
import p003b0.d;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b0 f5182j = new b0(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b0 f5183k = new b0(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b0 f5184l = new b0(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b0 f5185m = new b0(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b0 f5186n = new b0(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b0 f5187o = new b0(1, 5);
    public static final b0 p = new b0(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b0 f5188q = new b0(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b0 f5189r = new b0(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b0 f5190s = new b0(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b0 f5191t = new b0(1, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b0 f5192u = new b0(1, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b0 f5193v = new b0(1, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b0 f5194w = new b0(1, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b0 f5195x = new b0(1, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b0 f5196y = new b0(1, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b0 f5197z = new b0(1, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final b0 f5179A = new b0(1, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final b0 f5180B = new b0(1, 18);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final b0 f5181C = new b0(1, 19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(int i2, int i3) {
        super(i2);
        this.f5198i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f5198i) {
            case 0:
                return m.a;
            case 1:
                ((a) obj).b();
                return m.a;
            case 2:
                long j2 = ((f) obj).a;
                return new C0388p(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            case 3:
                C0388p c0388p = (C0388p) obj;
                return new f((((long) Float.floatToRawIntBits(c0388p.f5287b)) & 4294967295L) | (((long) Float.floatToRawIntBits(c0388p.a)) << 32));
            case 4:
                return new C0387o(((e) obj).f2383h);
            case 5:
                return new e(((C0387o) obj).a);
            case 6:
                return new C0387o(((Number) obj).floatValue());
            case 7:
                return Float.valueOf(((C0387o) obj).a);
            case 8:
                long j3 = ((h) obj).a;
                return new C0388p((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case 9:
                C0388p c0388p2 = (C0388p) obj;
                return new h(H1.a.b(Math.round(c0388p2.a), Math.round(c0388p2.f5287b)));
            case 10:
                long j4 = ((j) obj).a;
                return new C0388p((int) (j4 >> 32), (int) (j4 & 4294967295L));
            case 11:
                C0388p c0388p3 = (C0388p) obj;
                int iRound = Math.round(c0388p3.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c0388p3.f5287b);
                return new j(K1.j.d(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 12:
                return new C0387o(((Number) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((C0387o) obj).a);
            case 14:
                long j5 = ((p003b0.c) obj).a;
                return new C0388p(p003b0.c.d(j5), p003b0.c.e(j5));
            case 15:
                C0388p c0388p4 = (C0388p) obj;
                return new p003b0.c(b.v(c0388p4.a, c0388p4.f5287b));
            case 16:
                d dVar = (d) obj;
                return new r(dVar.a, dVar.f4366b, dVar.f4367c, dVar.f4368d);
            case 17:
                r rVar = (r) obj;
                return new d(rVar.a, rVar.f5298b, rVar.f5299c, rVar.f5300d);
            case 18:
                long j6 = ((p003b0.f) obj).a;
                return new C0388p(p003b0.f.d(j6), p003b0.f.b(j6));
            default:
                C0388p c0388p5 = (C0388p) obj;
                return new p003b0.f(b.y(c0388p5.a, c0388p5.f5287b));
        }
    }
}
