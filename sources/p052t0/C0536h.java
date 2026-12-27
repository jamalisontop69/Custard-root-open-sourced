package p052t0;

import E1.e;
import F1.k;
import J.C0114d;
import J.InterfaceC0155y;
import J.X0;
import O0.b;
import R.d;
import V.n;
import V.o;
import p046r0.H;
import p050s1.m;
import p055u0.AbstractC0596i0;
import p055u0.M0;

/* JADX INFO: renamed from: t0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0536h extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0536h f6833j = new C0536h(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0536h f6834k = new C0536h(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0536h f6835l = new C0536h(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0536h f6836m = new C0536h(2, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6837i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0536h(int i2, int i3) {
        super(i2);
        this.f6837i = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [V.n] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f6837i) {
            case 0:
                ((Number) obj2).intValue();
                ((InterfaceC0538j) obj).getClass();
                break;
            case 1:
                ((D) ((InterfaceC0538j) obj)).Y((H) obj2);
                break;
            case 2:
                ((D) ((InterfaceC0538j) obj)).Z((o) obj2);
                break;
            default:
                InterfaceC0155y interfaceC0155y = (InterfaceC0155y) obj2;
                D d2 = (D) ((InterfaceC0538j) obj);
                d2.f6638B = interfaceC0155y;
                X0 x2 = AbstractC0596i0.f7264f;
                d dVar = (d) interfaceC0155y;
                dVar.getClass();
                d2.V((b) C0114d.N(dVar, x2));
                d2.W((O0.k) C0114d.N(dVar, AbstractC0596i0.f7270l));
                d2.a0((M0) C0114d.N(dVar, AbstractC0596i0.f7274q));
                n nVar = (n) d2.D.f2000f;
                if ((nVar.f3047k & 32768) != 0) {
                    while (nVar != null) {
                        if ((nVar.f3046j & 32768) != 0) {
                            ?? F2 = nVar;
                            ?? dVar2 = 0;
                            while (F2 != 0) {
                                if (F2 instanceof InterfaceC0539k) {
                                    n nVar2 = ((n) ((InterfaceC0539k) F2)).f3044h;
                                    if (nVar2.f3055t) {
                                        a0.d(nVar2);
                                    } else {
                                        nVar2.f3052q = true;
                                    }
                                } else if ((F2.f3046j & 32768) != 0 && (F2 instanceof AbstractC0541m)) {
                                    n nVar3 = ((AbstractC0541m) F2).f6854v;
                                    int i2 = 0;
                                    F2 = F2;
                                    dVar2 = dVar2;
                                    while (nVar3 != null) {
                                        if ((nVar3.f3046j & 32768) != 0) {
                                            i2++;
                                            dVar2 = dVar2;
                                            if (i2 == 1) {
                                                F2 = nVar3;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new L.d(new n[16]);
                                                }
                                                if (F2 != 0) {
                                                    dVar2.b(F2);
                                                    F2 = 0;
                                                }
                                                dVar2.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f3049m;
                                        F2 = F2;
                                        dVar2 = dVar2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                F2 = AbstractC0534f.f(dVar2);
                            }
                        }
                        if ((nVar.f3047k & 32768) != 0) {
                            nVar = nVar.f3049m;
                        }
                    }
                }
                break;
        }
        return m.a;
    }
}
