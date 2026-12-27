package p027k;

import E1.c;
import F1.k;
import M1.C0183q;
import p030l.C;
import p030l.f0;

/* JADX INFO: loaded from: classes.dex */
public final class z extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H f5098j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I f5099k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(H h2, I i2, int i3) {
        super(1);
        this.f5097i = i3;
        this.f5098j = h2;
        this.f5099k = i2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        C c2;
        C c3;
        switch (this.f5097i) {
            case 0:
                f0 f0Var = (f0) obj;
                x xVar = x.f5088h;
                x xVar2 = x.f5089i;
                if (f0Var.b(xVar, xVar2)) {
                    J j2 = this.f5098j.a.a;
                    return (j2 == null || (c3 = j2.f5018b) == null) ? C.f4992b : c3;
                }
                if (!f0Var.b(xVar2, x.f5090j)) {
                    return C.f4992b;
                }
                J j3 = this.f5099k.a.a;
                return (j3 == null || (c2 = j3.f5018b) == null) ? C.f4992b : c2;
            case 1:
                int iOrdinal = ((x) obj).ordinal();
                float f2 = 1.0f;
                if (iOrdinal == 0) {
                    J j4 = this.f5098j.a.a;
                    if (j4 != null) {
                        f2 = j4.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C0183q();
                    }
                    J j5 = this.f5099k.a.a;
                    if (j5 != null) {
                        f2 = j5.a;
                    }
                }
                return Float.valueOf(f2);
            case 2:
                f0 f0Var2 = (f0) obj;
                x xVar3 = x.f5088h;
                x xVar4 = x.f5089i;
                if (f0Var2.b(xVar3, xVar4)) {
                    this.f5098j.a.getClass();
                    return C.f4992b;
                }
                if (!f0Var2.b(xVar4, x.f5090j)) {
                    return C.f4992b;
                }
                this.f5099k.a.getClass();
                return C.f4992b;
            default:
                int iOrdinal2 = ((x) obj).ordinal();
                if (iOrdinal2 == 0) {
                    this.f5098j.a.getClass();
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C0183q();
                    }
                    this.f5099k.a.getClass();
                }
                return Float.valueOf(1.0f);
        }
    }
}
