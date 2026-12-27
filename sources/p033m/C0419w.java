package p033m;

import A.y;
import A0.f;
import A0.i;
import A0.p;
import E1.a;
import M1.A;
import S1.b;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p000a0.c;
import p000a0.s;
import p031l0.d;
import p037n0.F;
import p037n0.q;
import p037n0.z;
import p044q.g;
import p044q.h;
import p044q.j;
import p044q.k;
import p044q.l;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p052t0.InterfaceC0540l;
import p052t0.k0;
import p052t0.m0;
import p052t0.p0;

/* JADX INFO: renamed from: m.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0419w extends AbstractC0541m implements k0, d, c, m0, p0 {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final e0 f5568N = new e0(3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f5569A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public a f5570B;
    public final I D;
    public F E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public InterfaceC0540l f5572F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public l f5573G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public g f5574H;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public j f5577K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f5578L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final e0 f5579M;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public j f5580w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public V f5581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f5582y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public f f5583z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final E f5571C = new E();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final LinkedHashMap f5575I = new LinkedHashMap();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f5576J = 0;

    public C0419w(j jVar, V v2, boolean z2, String str, f fVar, a aVar) {
        this.f5580w = jVar;
        this.f5581x = v2;
        this.f5582y = str;
        this.f5583z = fVar;
        this.f5569A = z2;
        this.f5570B = aVar;
        this.D = new I(jVar);
        j jVar2 = this.f5580w;
        this.f5577K = jVar2;
        this.f5578L = jVar2 == null && this.f5581x != null;
        this.f5579M = f5568N;
    }

    @Override // p052t0.m0
    public final boolean A() {
        return true;
    }

    @Override // V.n
    public final void A0() {
        if (!this.f5578L) {
            N0();
        }
        if (this.f5569A) {
            I0(this.f5571C);
            I0(this.D);
        }
    }

    @Override // V.n
    public final void B0() {
        M0();
        if (this.f5577K == null) {
            this.f5580w = null;
        }
        InterfaceC0540l interfaceC0540l = this.f5572F;
        if (interfaceC0540l != null) {
            J0(interfaceC0540l);
        }
        this.f5572F = null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p031l0.d
    public final boolean F(KeyEvent keyEvent) {
        int iZ;
        l lVar;
        int iZ2;
        N0();
        boolean z2 = this.f5569A;
        LinkedHashMap linkedHashMap = this.f5575I;
        if (z2) {
            int i2 = AbstractC0420x.f5584b;
            if (S1.a.w(p031l0.c.G(keyEvent), 2) && ((iZ2 = (int) (p031l0.c.z(keyEvent) >> 32)) == 23 || iZ2 == 66 || iZ2 == 160)) {
                if (linkedHashMap.containsKey(new p031l0.a(b.p(keyEvent.getKeyCode())))) {
                    return false;
                }
                l lVar2 = new l(this.f5576J);
                linkedHashMap.put(new p031l0.a(b.p(keyEvent.getKeyCode())), lVar2);
                if (this.f5580w != null) {
                    A.p(w0(), null, null, new C0402e(this, lVar2, null), 3);
                }
            } else {
                if (this.f5569A) {
                    return false;
                }
                int i3 = AbstractC0420x.f5584b;
                if (S1.a.w(p031l0.c.G(keyEvent), 1)) {
                    return false;
                }
                iZ = (int) (p031l0.c.z(keyEvent) >> 32);
                if (iZ == 23 && iZ != 66 && iZ != 160) {
                    return false;
                }
                lVar = (l) linkedHashMap.remove(new p031l0.a(b.p(keyEvent.getKeyCode())));
                if (lVar != null && this.f5580w != null) {
                    A.p(w0(), null, null, new C0403f(this, lVar, null), 3);
                }
                this.f5570B.b();
            }
        } else {
            if (this.f5569A) {
                return false;
            }
            int i4 = AbstractC0420x.f5584b;
            if (S1.a.w(p031l0.c.G(keyEvent), 1)) {
                return false;
            }
            iZ = (int) (p031l0.c.z(keyEvent) >> 32);
            if (iZ == 23) {
            }
            lVar = (l) linkedHashMap.remove(new p031l0.a(b.p(keyEvent.getKeyCode())));
            if (lVar != null) {
                A.p(w0(), null, null, new C0403f(this, lVar, null), 3);
            }
            this.f5570B.b();
        }
        return true;
    }

    public void L0(i iVar) {
    }

    public final void M0() {
        j jVar = this.f5580w;
        LinkedHashMap linkedHashMap = this.f5575I;
        if (jVar != null) {
            l lVar = this.f5573G;
            if (lVar != null) {
                jVar.b(new k(lVar));
            }
            g gVar = this.f5574H;
            if (gVar != null) {
                jVar.b(new h(gVar));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                jVar.b(new k((l) it.next()));
            }
        }
        this.f5573G = null;
        this.f5574H = null;
        linkedHashMap.clear();
    }

    public final void N0() {
        V v2;
        if (this.f5572F == null && (v2 = this.f5581x) != null) {
            if (this.f5580w == null) {
                this.f5580w = new j();
            }
            this.D.L0(this.f5580w);
            j jVar = this.f5580w;
            F1.j.b(jVar);
            InterfaceC0540l interfaceC0540lB = v2.b(jVar);
            I0(interfaceC0540lB);
            this.f5572F = interfaceC0540lB;
        }
    }

    @Override // p052t0.p0
    public final Object O() {
        return this.f5579M;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void O0(j jVar, V v2, boolean z2, String str, f fVar, a aVar) {
        boolean z3;
        boolean z4;
        InterfaceC0540l interfaceC0540l;
        boolean z5 = false;
        if (F1.j.a(this.f5577K, jVar)) {
            z3 = false;
        } else {
            M0();
            this.f5577K = jVar;
            this.f5580w = jVar;
            z3 = true;
        }
        if (!F1.j.a(this.f5581x, v2)) {
            this.f5581x = v2;
            z3 = true;
        }
        boolean z6 = this.f5569A;
        I i2 = this.D;
        if (z6 != z2) {
            InterfaceC0540l interfaceC0540l2 = this.f5571C;
            if (z2) {
                I0(interfaceC0540l2);
                I0(i2);
            } else {
                J0(interfaceC0540l2);
                J0(i2);
                M0();
            }
            AbstractC0534f.o(this);
            this.f5569A = z2;
        }
        if (!F1.j.a(this.f5582y, str)) {
            this.f5582y = str;
            AbstractC0534f.o(this);
        }
        if (!F1.j.a(this.f5583z, fVar)) {
            this.f5583z = fVar;
            AbstractC0534f.o(this);
        }
        this.f5570B = aVar;
        boolean z7 = this.f5578L;
        j jVar2 = this.f5577K;
        if (z7 != (jVar2 == null && this.f5581x != null)) {
            if (jVar2 == null && this.f5581x != null) {
                z5 = true;
            }
            this.f5578L = z5;
            z4 = (z5 || this.f5572F != null) ? z3 : true;
        }
        if (z4 && ((interfaceC0540l = this.f5572F) != null || !this.f5578L)) {
            if (interfaceC0540l != null) {
                J0(interfaceC0540l);
            }
            this.f5572F = null;
            N0();
        }
        i2.L0(this.f5580w);
    }

    @Override // p000a0.c
    public final void V(s sVar) {
        if (sVar.a()) {
            N0();
        }
        if (this.f5569A) {
            this.D.V(sVar);
        }
    }

    @Override // p052t0.k0
    public final void i0(p037n0.i iVar, p037n0.j jVar, long j2) {
        long j3 = ((j2 >> 33) << 32) | (((j2 << 32) >> 33) & 4294967295L);
        this.f5576J = b.v((int) (j3 >> 32), (int) (j3 & 4294967295L));
        N0();
        if (this.f5569A && jVar == p037n0.j.f5707i) {
            int i2 = iVar.f5705d;
            if (q.d(i2, 4)) {
                A.p(w0(), null, null, new C0404g(this, null), 3);
            } else if (q.d(i2, 5)) {
                A.p(w0(), null, null, new C0405h(this, null), 3);
            }
        }
        if (this.E == null) {
            C0406i c0406i = new C0406i(this, null);
            p037n0.i iVar2 = z.a;
            F f2 = new F(null, null, null, c0406i);
            I0(f2);
            this.E = f2;
        }
        F f3 = this.E;
        if (f3 != null) {
            f3.i0(iVar, jVar, j2);
        }
    }

    @Override // p052t0.m0
    public final void o(i iVar) {
        f fVar = this.f5583z;
        if (fVar != null) {
            A0.s.d(iVar, fVar.a);
        }
        String str = this.f5582y;
        y yVar = new y(this, 20);
        J1.d[] dVarArr = A0.s.a;
        iVar.c(A0.h.f101b, new A0.a(str, yVar));
        if (this.f5569A) {
            this.D.o(iVar);
        } else {
            iVar.c(p.f162i, m.a);
        }
        L0(iVar);
    }

    @Override // p052t0.k0
    public final void t() {
        g gVar;
        j jVar = this.f5580w;
        if (jVar != null && (gVar = this.f5574H) != null) {
            jVar.b(new h(gVar));
        }
        this.f5574H = null;
        F f2 = this.E;
        if (f2 != null) {
            f2.t();
        }
    }

    @Override // p031l0.d
    public final boolean v(KeyEvent keyEvent) {
        return false;
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
