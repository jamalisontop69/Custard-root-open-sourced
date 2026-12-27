package Y1;

import J.InterfaceC0119f0;
import M1.InterfaceC0190y;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: Y1.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0241i0 extends p068y1.i implements E1.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p050s1.f f3663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f3665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3666o;
    public final /* synthetic */ InterfaceC0119f0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f3667q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0241i0(boolean z2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, InterfaceC0119f0 interfaceC0119f2, p062w1.d dVar) {
        super(2, dVar);
        this.f3665n = z2;
        this.f3666o = interfaceC0119f0;
        this.p = interfaceC0119f1;
        this.f3667q = interfaceC0119f2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        return ((C0241i0) l((InterfaceC0190y) obj, (p062w1.d) obj2)).o(p050s1.m.a);
    }

    @Override // p068y1.a
    public final p062w1.d l(Object obj, p062w1.d dVar) {
        return new C0241i0(this.f3665n, this.f3666o, this.p, this.f3667q, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    @Override // p068y1.a
    public final Object o(Object obj) throws Throwable {
        p050s1.f fVar;
        Object objPrevious;
        p050s1.f fVar2;
        boolean z2;
        String str;
        p065x1.a aVar = p065x1.a.f7495h;
        int i2 = this.f3664m;
        if (i2 != 0) {
            if (i2 == 1) {
                S0.h.R(obj);
            } else if (i2 == 2) {
                fVar = this.f3663l;
                S0.h.R(obj);
                this.f3663l = fVar;
                this.f3664m = 3;
                obj = M1.A.w(M1.G.f2211b, new C0243j0(null), this);
                if (obj == aVar) {
                    return aVar;
                }
                fVar2 = fVar;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar2 = this.f3663l;
                S0.h.R(obj);
            }
            Boolean bool = (Boolean) obj;
            boolean zBooleanValue = bool.booleanValue();
            if (((Boolean) fVar2.f6499h).booleanValue() && zBooleanValue != (z2 = this.f3665n)) {
                InterfaceC0119f0 interfaceC0119f0 = this.f3666o;
                if (z2) {
                    str = "frida helper did not stay up";
                } else {
                    str = "frida helper is still running";
                }
                interfaceC0119f0.setValue(str);
            }
            this.p.setValue(bool);
            this.f3667q.setValue(Boolean.FALSE);
            return p050s1.m.a;
        }
        S0.h.R(obj);
        T1.d dVar = M1.G.f2211b;
        C0239h0 c0239h0 = new C0239h0(this.f3665n, null);
        this.f3664m = 1;
        obj = M1.A.w(dVar, c0239h0, this);
        if (obj == aVar) {
            return aVar;
        }
        fVar = (p050s1.f) obj;
        if (((Boolean) fVar.f6499h).booleanValue()) {
            this.f3663l = fVar;
            this.f3664m = 2;
            if (M1.A.e(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            List listI0 = L1.i.i0(L1.i.r0((String) fVar.f6500i).toString());
            ListIterator listIterator = listI0.listIterator(listI0.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!(!L1.i.g0((String) objPrevious)));
            String str2 = (String) objPrevious;
            if (str2 == null && (str2 = S0.h.f2782b) == null) {
                str2 = "root command failed";
            }
            this.f3666o.setValue(this.f3665n ? "could not start frida: ".concat(str2) : "could not stop frida: ".concat(str2));
        }
        this.f3663l = fVar;
        this.f3664m = 3;
        obj = M1.A.w(M1.G.f2211b, new C0243j0(null), this);
        if (obj == aVar) {
            return aVar;
        }
        fVar2 = fVar;
        Boolean bool2 = (Boolean) obj;
        boolean zBooleanValue2 = bool2.booleanValue();
        if (((Boolean) fVar2.f6499h).booleanValue()) {
            InterfaceC0119f0 interfaceC0119f1 = this.f3666o;
            if (z2) {
                str = "frida helper did not stay up";
            } else {
                str = "frida helper is still running";
            }
            interfaceC0119f1.setValue(str);
        }
        this.p.setValue(bool2);
        this.f3667q.setValue(Boolean.FALSE);
        return p050s1.m.a;
    }
}
