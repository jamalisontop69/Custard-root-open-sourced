package p066y;

import C.U;
import C0.J;
import E1.c;
import F1.j;
import F1.k;
import I0.C0106g;
import java.util.List;
import p039o.N;
import p050s1.m;

/* JADX INFO: renamed from: y.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0634e extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0634e f7632j = new C0634e(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0634e f7633k = new C0634e(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0634e f7634l = new C0634e(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0634e f7635m = new C0634e(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0634e f7636n = new C0634e(1, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0634e f7637o = new C0634e(1, 5);
    public static final C0634e p = new C0634e(1, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0634e f7638q = new C0634e(1, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0634e f7639r = new C0634e(1, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0634e f7640s = new C0634e(1, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0634e f7641t = new C0634e(1, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7642i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0634e(int i2, int i3) {
        super(i2);
        this.f7642i = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        m mVar = m.a;
        switch (this.f7642i) {
            case 0:
                return mVar;
            case 1:
                return mVar;
            case 2:
                return mVar;
            case 3:
                return mVar;
            case 4:
                U u2 = (U) obj;
                long j2 = u2.f317f;
                int i2 = J.f524c;
                return new C0106g(((int) (j2 & 4294967295L)) - O.p(u2.f318g.a, (int) (j2 & 4294967295L)), 0);
            case 5:
                U u3 = (U) obj;
                String str = u3.f318g.a;
                long j3 = u3.f317f;
                int i3 = J.f524c;
                int iM = O.m(str, (int) (j3 & 4294967295L));
                if (iM != -1) {
                    return new C0106g(0, iM - ((int) (4294967295L & u3.f317f)));
                }
                return null;
            case 6:
                U u4 = (U) obj;
                Integer numE = u4.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j4 = u4.f317f;
                int i4 = J.f524c;
                return new C0106g(((int) (4294967295L & j4)) - iIntValue, 0);
            case 7:
                U u5 = (U) obj;
                Integer numD = u5.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j5 = u5.f317f;
                int i5 = J.f524c;
                return new C0106g(0, iIntValue2 - ((int) (4294967295L & j5)));
            case 8:
                U u6 = (U) obj;
                Integer numC = u6.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j6 = u6.f317f;
                int i6 = J.f524c;
                return new C0106g(((int) (4294967295L & j6)) - iIntValue3, 0);
            case 9:
                U u7 = (U) obj;
                Integer numB = u7.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j7 = u7.f317f;
                int i7 = J.f524c;
                return new C0106g(0, iIntValue4 - ((int) (4294967295L & j7)));
            default:
                List list = (List) obj;
                Object obj2 = list.get(1);
                j.c(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                N n2 = ((Boolean) obj2).booleanValue() ? N.f5872h : N.f5873i;
                Object obj3 = list.get(0);
                j.c(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new p0(n2, ((Float) obj3).floatValue());
        }
    }
}
