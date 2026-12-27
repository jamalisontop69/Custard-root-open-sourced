package p019h0;

import E1.a;
import J.C0114d;
import J.C0135n0;
import J.Z;
import K1.j;
import O0.k;
import android.graphics.Bitmap;
import p003b0.f;
import p006c0.A;
import p006c0.C0300b;
import p006c0.C0304f;
import p006c0.C0310l;
import p006c0.C0311m;
import p006c0.C0316s;
import p006c0.I;
import p006c0.InterfaceC0315q;
import p010e0.b;
import p010e0.d;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0338c f4662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0336a f4665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f4666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0135n0 f4667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0310l f4668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0135n0 f4669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4671k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final D f4673m;

    public E(C0338c c0338c) {
        this.f4662b = c0338c;
        c0338c.f4715i = new D(this, 0);
        this.f4663c = "";
        this.f4664d = true;
        this.f4665e = new C0336a();
        this.f4666f = C0342g.f4756k;
        Z z2 = Z.f1892m;
        this.f4667g = C0114d.M(null, z2);
        this.f4669i = C0114d.M(new f(0L), z2);
        this.f4670j = 9205357640488583168L;
        this.f4671k = 1.0f;
        this.f4672l = 1.0f;
        this.f4673m = new D(this, 1);
    }

    @Override // p019h0.C
    public final void a(d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    public final void e(d dVar, float f2, C0310l c0310l) {
        C0310l c0310l2;
        long jD;
        C0304f c0304fF;
        C0300b c0300bA;
        C0310l c0310l3;
        C0338c c0338c = this.f4662b;
        boolean z2 = c0338c.f4710d;
        C0135n0 c0135n0 = this.f4667g;
        int i2 = (z2 && c0338c.f4711e != 16 && G.a((C0310l) c0135n0.getValue()) && G.a(c0310l)) ? 1 : 0;
        boolean z3 = this.f4664d;
        C0336a c0336a = this.f4665e;
        if (z3 || !f.a(this.f4670j, dVar.c())) {
            if (A.a(i2, 1)) {
                long j2 = c0338c.f4711e;
                c0310l2 = new C0310l(j2, 5, C0311m.a.a(j2, 5));
            } else {
                c0310l2 = null;
            }
            this.f4668h = c0310l2;
            float fD = f.d(dVar.c());
            C0135n0 c0135n1 = this.f4669i;
            this.f4671k = fD / f.d(((f) c0135n1.getValue()).a);
            this.f4672l = f.b(dVar.c()) / f.b(((f) c0135n1.getValue()).a);
            jD = j.d((int) Math.ceil(f.d(dVar.c())), (int) Math.ceil(f.b(dVar.c())));
            k layoutDirection = dVar.getLayoutDirection();
            c0304fF = c0336a.a;
            C0300b c0300b = c0336a.f4703b;
            if (c0304fF != null || c0300b == null) {
                c0304fF = I.f((int) (jD >> 32), (int) (jD & 4294967295L), i2);
                c0300bA = I.a(c0304fF);
                c0336a.a = c0304fF;
                c0336a.f4703b = c0300bA;
                c0336a.f4705d = i2;
            } else {
                int i3 = (int) (jD >> 32);
                Bitmap bitmap = c0304fF.a;
                if (i3 > bitmap.getWidth() || ((int) (jD & 4294967295L)) > bitmap.getHeight() || !A.a(c0336a.f4705d, i2)) {
                    c0304fF = I.f((int) (jD >> 32), (int) (jD & 4294967295L), i2);
                    c0300bA = I.a(c0304fF);
                    c0336a.a = c0304fF;
                    c0336a.f4703b = c0300bA;
                    c0336a.f4705d = i2;
                } else {
                    c0300bA = c0300b;
                }
            }
            c0336a.f4704c = jD;
            long jS = j.S(jD);
            b bVar = c0336a.f4706e;
            p010e0.a aVar = bVar.f4585h;
            O0.b bVar2 = aVar.a;
            k kVar = aVar.f4582b;
            InterfaceC0315q interfaceC0315q = aVar.f4583c;
            long j3 = aVar.f4584d;
            aVar.a = dVar;
            aVar.f4582b = layoutDirection;
            aVar.f4583c = c0300bA;
            aVar.f4584d = jS;
            c0300bA.k();
            d.j0(bVar, C0316s.f4444b, 0L, 0L, 62);
            this.f4673m.k(bVar);
            c0300bA.c();
            p010e0.a aVar2 = bVar.f4585h;
            aVar2.a = bVar2;
            aVar2.f4582b = kVar;
            aVar2.f4583c = interfaceC0315q;
            aVar2.f4584d = j3;
            c0304fF.a.prepareToDraw();
            this.f4664d = false;
            this.f4670j = dVar.c();
        } else {
            C0304f c0304f = c0336a.a;
            if (!A.a(i2, c0304f != null ? c0304f.a() : 0)) {
                if (A.a(i2, 1)) {
                    long j4 = c0338c.f4711e;
                    c0310l2 = new C0310l(j4, 5, C0311m.a.a(j4, 5));
                } else {
                    c0310l2 = null;
                }
                this.f4668h = c0310l2;
                float fD2 = f.d(dVar.c());
                C0135n0 c0135n2 = this.f4669i;
                this.f4671k = fD2 / f.d(((f) c0135n2.getValue()).a);
                this.f4672l = f.b(dVar.c()) / f.b(((f) c0135n2.getValue()).a);
                jD = j.d((int) Math.ceil(f.d(dVar.c())), (int) Math.ceil(f.b(dVar.c())));
                k layoutDirection2 = dVar.getLayoutDirection();
                c0304fF = c0336a.a;
                C0300b c0300b2 = c0336a.f4703b;
                if (c0304fF != null) {
                    c0304fF = I.f((int) (jD >> 32), (int) (jD & 4294967295L), i2);
                    c0300bA = I.a(c0304fF);
                    c0336a.a = c0304fF;
                    c0336a.f4703b = c0300bA;
                    c0336a.f4705d = i2;
                } else {
                    c0304fF = I.f((int) (jD >> 32), (int) (jD & 4294967295L), i2);
                    c0300bA = I.a(c0304fF);
                    c0336a.a = c0304fF;
                    c0336a.f4703b = c0300bA;
                    c0336a.f4705d = i2;
                }
                c0336a.f4704c = jD;
                long jS2 = j.S(jD);
                b bVar3 = c0336a.f4706e;
                p010e0.a aVar3 = bVar3.f4585h;
                O0.b bVar4 = aVar3.a;
                k kVar2 = aVar3.f4582b;
                InterfaceC0315q interfaceC0315q2 = aVar3.f4583c;
                long j5 = aVar3.f4584d;
                aVar3.a = dVar;
                aVar3.f4582b = layoutDirection2;
                aVar3.f4583c = c0300bA;
                aVar3.f4584d = jS2;
                c0300bA.k();
                d.j0(bVar3, C0316s.f4444b, 0L, 0L, 62);
                this.f4673m.k(bVar3);
                c0300bA.c();
                p010e0.a aVar4 = bVar3.f4585h;
                aVar4.a = bVar4;
                aVar4.f4582b = kVar2;
                aVar4.f4583c = interfaceC0315q2;
                aVar4.f4584d = j5;
                c0304fF.a.prepareToDraw();
                this.f4664d = false;
                this.f4670j = dVar.c();
            }
        }
        if (c0310l != null) {
            c0310l3 = c0310l;
        } else {
            c0310l3 = ((C0310l) c0135n0.getValue()) != null ? (C0310l) c0135n0.getValue() : this.f4668h;
        }
        C0304f c0304f2 = c0336a.a;
        if (c0304f2 != null) {
            d.G(dVar, c0304f2, 0L, c0336a.f4704c, 0L, f2, c0310l3, 0, 858);
        } else {
            S1.b.Y("drawCachedImage must be invoked first before attempting to draw the result into another destination");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f4663c);
        sb.append("\n\tviewportWidth: ");
        C0135n0 c0135n0 = this.f4669i;
        sb.append(f.d(((f) c0135n0.getValue()).a));
        sb.append("\n\tviewportHeight: ");
        sb.append(f.b(((f) c0135n0.getValue()).a));
        sb.append("\n");
        String string = sb.toString();
        F1.j.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
