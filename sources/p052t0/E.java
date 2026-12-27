package p052t0;

import A.I;
import F1.j;
import S1.b;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import p003b0.c;
import p006c0.K;
import p046r0.AbstractC0505c;
import p046r0.C0516n;

/* JADX INFO: loaded from: classes.dex */
public final class E {
    public final InterfaceC0529a a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0529a f6675h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f6677j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6669b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f6676i = new HashMap();

    public E(InterfaceC0529a interfaceC0529a, int i2) {
        this.f6677j = i2;
        this.a = interfaceC0529a;
    }

    public static final void a(E e2, C0516n c0516n, int i2, Z z2) {
        e2.getClass();
        float f2 = i2;
        long jV = b.v(f2, f2);
        while (true) {
            jV = e2.b(z2, jV);
            z2 = z2.f6806v;
            j.b(z2);
            if (z2.equals(e2.a.F())) {
                break;
            } else if (e2.c(z2).containsKey(c0516n)) {
                float fD = e2.d(z2, c0516n);
                jV = b.v(fD, fD);
            }
        }
        int iRound = Math.round(c0516n instanceof C0516n ? c.e(jV) : c.d(jV));
        HashMap map = e2.f6676i;
        if (map.containsKey(c0516n)) {
            j.e(map, "<this>");
            Object obj = map.get(c0516n);
            if (obj == null && !map.containsKey(c0516n)) {
                throw new NoSuchElementException("Key " + c0516n + " is missing in the map.");
            }
            int iIntValue = ((Number) obj).intValue();
            C0516n c0516n2 = AbstractC0505c.a;
            iRound = ((Number) c0516n.a.i(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(c0516n, Integer.valueOf(iRound));
    }

    public final long b(Z z2, long j2) {
        switch (this.f6677j) {
            case 0:
                K k2 = Z.f6787N;
                return z2.j1(j2, true);
            default:
                N nO0 = z2.O0();
                j.b(nO0);
                long j3 = nO0.f6750t;
                return c.h(b.v((int) (j3 >> 32), (int) (j3 & 4294967295L)), j2);
        }
    }

    public final Map c(Z z2) {
        switch (this.f6677j) {
            case 0:
                return z2.z0().a();
            default:
                N nO0 = z2.O0();
                j.b(nO0);
                return nO0.z0().a();
        }
    }

    public final int d(Z z2, C0516n c0516n) {
        switch (this.f6677j) {
            case 0:
                return z2.m0(c0516n);
            default:
                N nO0 = z2.O0();
                j.b(nO0);
                return nO0.m0(c0516n);
        }
    }

    public final boolean e() {
        return this.f6670c || this.f6672e || this.f6673f || this.f6674g;
    }

    public final boolean f() {
        i();
        return this.f6675h != null;
    }

    public final void g() {
        this.f6669b = true;
        InterfaceC0529a interfaceC0529a = this.a;
        InterfaceC0529a interfaceC0529aR = interfaceC0529a.r();
        if (interfaceC0529aR == null) {
            return;
        }
        if (this.f6670c) {
            interfaceC0529aR.L();
        } else if (this.f6672e || this.f6671d) {
            interfaceC0529aR.requestLayout();
        }
        if (this.f6673f) {
            interfaceC0529a.L();
        }
        if (this.f6674g) {
            interfaceC0529a.requestLayout();
        }
        interfaceC0529aR.a().g();
    }

    public final void h() {
        HashMap map = this.f6676i;
        map.clear();
        I i2 = new I(this, 28);
        InterfaceC0529a interfaceC0529a = this.a;
        interfaceC0529a.w(i2);
        map.putAll(c(interfaceC0529a.F()));
        this.f6669b = false;
    }

    public final void i() {
        E eA;
        E eA2;
        boolean zE = e();
        InterfaceC0529a interfaceC0529a = this.a;
        if (!zE) {
            InterfaceC0529a interfaceC0529aR = interfaceC0529a.r();
            if (interfaceC0529aR == null) {
                return;
            }
            interfaceC0529a = interfaceC0529aR.a().f6675h;
            if (interfaceC0529a == null || !interfaceC0529a.a().e()) {
                InterfaceC0529a interfaceC0529a2 = this.f6675h;
                if (interfaceC0529a2 == null || interfaceC0529a2.a().e()) {
                    return;
                }
                InterfaceC0529a interfaceC0529aR2 = interfaceC0529a2.r();
                if (interfaceC0529aR2 != null && (eA2 = interfaceC0529aR2.a()) != null) {
                    eA2.i();
                }
                InterfaceC0529a interfaceC0529aR3 = interfaceC0529a2.r();
                interfaceC0529a = (interfaceC0529aR3 == null || (eA = interfaceC0529aR3.a()) == null) ? null : eA.f6675h;
            }
        }
        this.f6675h = interfaceC0529a;
    }
}
