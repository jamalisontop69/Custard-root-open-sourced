package F;

import J.C0114d;
import J.C0135n0;
import J.E0;
import J.InterfaceC0119f0;
import J.W0;
import J.Z;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import p006c0.AbstractC0301c;
import p006c0.C0316s;
import p006c0.InterfaceC0315q;

/* JADX INFO: renamed from: F.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0053a extends v implements E0, s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final W0 f689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W0 f690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewGroup f691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f692o;
    public final C0135n0 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0135n0 f693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f695s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.y f696t;

    public C0053a(boolean z2, float f2, InterfaceC0119f0 interfaceC0119f0, InterfaceC0119f0 interfaceC0119f1, ViewGroup viewGroup) {
        super(z2, interfaceC0119f1);
        this.f687j = z2;
        this.f688k = f2;
        this.f689l = interfaceC0119f0;
        this.f690m = interfaceC0119f1;
        this.f691n = viewGroup;
        Z z3 = Z.f1892m;
        this.p = C0114d.M(null, z3);
        this.f693q = C0114d.M(Boolean.TRUE, z3);
        this.f694r = 0L;
        this.f695s = -1;
        this.f696t = new A.y(this, 4);
    }

    @Override // p033m.Q
    public final void a(p052t0.F f2) {
        int iQ;
        float fT0;
        this.f694r = f2.f6678h.c();
        float f3 = this.f688k;
        if (Float.isNaN(f3)) {
            iQ = H1.a.O(q.a(f2, this.f687j, f2.f6678h.c()));
        } else {
            iQ = f2.f6678h.q(f3);
        }
        this.f695s = iQ;
        long j2 = ((C0316s) this.f689l.getValue()).a;
        float f4 = ((C0060h) this.f690m.getValue()).f710d;
        f2.a();
        if (Float.isNaN(f3)) {
            fT0 = q.a(f2, this.f751h, f2.f6678h.c());
        } else {
            fT0 = f2.t0(f3);
        }
        this.f752i.a(f2, fT0, j2);
        InterfaceC0315q interfaceC0315qD = f2.f6678h.f4586i.d();
        ((Boolean) this.f693q.getValue()).booleanValue();
        u uVar = (u) this.p.getValue();
        if (uVar != null) {
            uVar.e(f2.f6678h.c(), j2, f4);
            uVar.draw(AbstractC0301c.a(interfaceC0315qD));
        }
    }

    @Override // J.E0
    public final void b() {
        r rVar = this.f692o;
        if (rVar != null) {
            z();
            A.z zVar = rVar.f740k;
            u uVar = (u) ((LinkedHashMap) zVar.f88i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) zVar.f88i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f739j.add(uVar);
            }
        }
    }

    @Override // J.E0
    public final void c() {
    }

    @Override // J.E0
    public final void d() {
        r rVar = this.f692o;
        if (rVar != null) {
            z();
            A.z zVar = rVar.f740k;
            u uVar = (u) ((LinkedHashMap) zVar.f88i).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) zVar.f88i;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f739j.add(uVar);
            }
        }
    }

    @Override // F.s
    public final void z() {
        this.p.setValue(null);
    }
}
