package androidx.compose.ui.graphics;

import F1.j;
import V.n;
import p006c0.C0316s;
import p006c0.I;
import p006c0.N;
import p006c0.O;
import p006c0.S;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final N f4189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f4191o;
    public final long p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4192q;

    public GraphicsLayerElement(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, long j2, N n2, boolean z2, long j3, long j4, int i2) {
        this.f4178b = f2;
        this.f4179c = f3;
        this.f4180d = f4;
        this.f4181e = f5;
        this.f4182f = f6;
        this.f4183g = f7;
        this.f4184h = f8;
        this.f4185i = f9;
        this.f4186j = f10;
        this.f4187k = f11;
        this.f4188l = j2;
        this.f4189m = n2;
        this.f4190n = z2;
        this.f4191o = j3;
        this.p = j4;
        this.f4192q = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f4178b, graphicsLayerElement.f4178b) == 0 && Float.compare(this.f4179c, graphicsLayerElement.f4179c) == 0 && Float.compare(this.f4180d, graphicsLayerElement.f4180d) == 0 && Float.compare(this.f4181e, graphicsLayerElement.f4181e) == 0 && Float.compare(this.f4182f, graphicsLayerElement.f4182f) == 0 && Float.compare(this.f4183g, graphicsLayerElement.f4183g) == 0 && Float.compare(this.f4184h, graphicsLayerElement.f4184h) == 0 && Float.compare(this.f4185i, graphicsLayerElement.f4185i) == 0 && Float.compare(this.f4186j, graphicsLayerElement.f4186j) == 0 && Float.compare(this.f4187k, graphicsLayerElement.f4187k) == 0 && S.a(this.f4188l, graphicsLayerElement.f4188l) && j.a(this.f4189m, graphicsLayerElement.f4189m) && this.f4190n == graphicsLayerElement.f4190n && j.a(null, null) && C0316s.c(this.f4191o, graphicsLayerElement.f4191o) && C0316s.c(this.p, graphicsLayerElement.p) && I.o(this.f4192q, graphicsLayerElement.f4192q);
    }

    public final int hashCode() {
        int iA = B.j.a(this.f4187k, B.j.a(this.f4186j, B.j.a(this.f4185i, B.j.a(this.f4184h, B.j.a(this.f4183g, B.j.a(this.f4182f, B.j.a(this.f4181e, B.j.a(this.f4180d, B.j.a(this.f4179c, Float.hashCode(this.f4178b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i2 = S.f4430c;
        int iD = B.j.d((this.f4189m.hashCode() + B.j.b(iA, 31, this.f4188l)) * 31, 961, this.f4190n);
        int i3 = C0316s.f4450h;
        return Integer.hashCode(this.f4192q) + B.j.b(B.j.b(iD, 31, this.f4191o), 31, this.p);
    }

    @Override // p052t0.Q
    public final n j() {
        O o2 = new O();
        o2.f4423u = this.f4178b;
        o2.f4424v = this.f4179c;
        o2.f4425w = this.f4180d;
        o2.f4426x = this.f4181e;
        o2.f4427y = this.f4182f;
        o2.f4428z = this.f4183g;
        o2.f4414A = this.f4184h;
        o2.f4415B = this.f4185i;
        o2.f4416C = this.f4186j;
        o2.D = this.f4187k;
        o2.E = this.f4188l;
        o2.f4417F = this.f4189m;
        o2.f4418G = this.f4190n;
        o2.f4419H = this.f4191o;
        o2.f4420I = this.p;
        o2.f4421J = this.f4192q;
        o2.f4422K = new A.I(o2, 14);
        return o2;
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        O o2 = (O) nVar;
        o2.f4423u = this.f4178b;
        o2.f4424v = this.f4179c;
        o2.f4425w = this.f4180d;
        o2.f4426x = this.f4181e;
        o2.f4427y = this.f4182f;
        o2.f4428z = this.f4183g;
        o2.f4414A = this.f4184h;
        o2.f4415B = this.f4185i;
        o2.f4416C = this.f4186j;
        o2.D = this.f4187k;
        o2.E = this.f4188l;
        o2.f4417F = this.f4189m;
        o2.f4418G = this.f4190n;
        o2.f4419H = this.f4191o;
        o2.f4420I = this.p;
        o2.f4421J = this.f4192q;
        Z z2 = AbstractC0534f.r(o2, 2).f6805u;
        if (z2 != null) {
            z2.m1(o2.f4422K, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f4178b);
        sb.append(", scaleY=");
        sb.append(this.f4179c);
        sb.append(", alpha=");
        sb.append(this.f4180d);
        sb.append(", translationX=");
        sb.append(this.f4181e);
        sb.append(", translationY=");
        sb.append(this.f4182f);
        sb.append(", shadowElevation=");
        sb.append(this.f4183g);
        sb.append(", rotationX=");
        sb.append(this.f4184h);
        sb.append(", rotationY=");
        sb.append(this.f4185i);
        sb.append(", rotationZ=");
        sb.append(this.f4186j);
        sb.append(", cameraDistance=");
        sb.append(this.f4187k);
        sb.append(", transformOrigin=");
        sb.append((Object) S.d(this.f4188l));
        sb.append(", shape=");
        sb.append(this.f4189m);
        sb.append(", clip=");
        sb.append(this.f4190n);
        sb.append(", renderEffect=null, ambientShadowColor=");
        B.j.n(this.f4191o, sb, ", spotShadowColor=");
        sb.append((Object) C0316s.i(this.p));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f4192q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
