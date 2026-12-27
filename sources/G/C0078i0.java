package G;

import java.util.Collection;
import java.util.List;
import p048s.C0528a;

/* JADX INFO: renamed from: G.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0078i0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1143k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0078i0(int i2, int i3, Object obj) {
        super(1);
        this.f1141i = i3;
        this.f1143k = obj;
        this.f1142j = i2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f1141i) {
            case 0:
                p046r0.O.d((p046r0.O) obj, (p046r0.P) this.f1143k, 0, -this.f1142j);
                return p050s1.m.a;
            case 1:
                return Boolean.valueOf(((List) obj).addAll(this.f1142j, (Collection) this.f1143k));
            case 2:
                Boolean boolC = p000a0.d.C((p000a0.t) obj, this.f1142j);
                ((F1.u) this.f1143k).f805h = boolC;
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            case 3:
                p054u.H h2 = (p054u.H) obj;
                C0528a c0528a = ((p048s.x) this.f1143k).a;
                T.g gVarC = T.r.c();
                T.r.f(gVarC, T.r.d(gVarC), gVarC != null ? gVarC.f() : null);
                for (int i2 = 0; i2 < c0528a.a; i2++) {
                    int i3 = this.f1142j + i2;
                    h2.getClass();
                    long j2 = p054u.K.a;
                    p054u.J j3 = h2.f6946b;
                    I0.n nVar = j3.f6948c;
                    if (nVar != null) {
                        h2.a.add(new p054u.U(nVar, i3, j2, j3.f6947b));
                    }
                }
                return p050s1.m.a;
            default:
                p054u.H h3 = (p054u.H) obj;
                C0528a c0528a2 = ((p051t.x) this.f1143k).a;
                T.g gVarC2 = T.r.c();
                T.r.f(gVarC2, T.r.d(gVarC2), gVarC2 != null ? gVarC2.f() : null);
                for (int i4 = 0; i4 < c0528a2.a; i4++) {
                    int i5 = this.f1142j + i4;
                    h3.getClass();
                    long j4 = p054u.K.a;
                    p054u.J j5 = h3.f6946b;
                    I0.n nVar2 = j5.f6948c;
                    if (nVar2 != null) {
                        h3.a.add(new p054u.U(nVar2, i5, j4, j5.f6947b));
                    }
                }
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0078i0(int i2, Collection collection) {
        super(1);
        this.f1141i = 1;
        this.f1142j = i2;
        this.f1143k = collection;
    }
}
