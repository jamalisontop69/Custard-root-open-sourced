package androidx.compose.ui.draw;

import A.I;
import F1.j;
import O0.e;
import V.n;
import p006c0.C0312n;
import p006c0.C0316s;
import p006c0.N;
import p036n.k;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p052t0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class ShadowGraphicsLayerElement extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4158b = k.f5647d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f4159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4162f;

    public ShadowGraphicsLayerElement(N n2, boolean z2, long j2, long j3) {
        this.f4159c = n2;
        this.f4160d = z2;
        this.f4161e = j2;
        this.f4162f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return e.a(this.f4158b, shadowGraphicsLayerElement.f4158b) && j.a(this.f4159c, shadowGraphicsLayerElement.f4159c) && this.f4160d == shadowGraphicsLayerElement.f4160d && C0316s.c(this.f4161e, shadowGraphicsLayerElement.f4161e) && C0316s.c(this.f4162f, shadowGraphicsLayerElement.f4162f);
    }

    public final int hashCode() {
        int iD = B.j.d((this.f4159c.hashCode() + (Float.hashCode(this.f4158b) * 31)) * 31, 31, this.f4160d);
        int i2 = C0316s.f4450h;
        return Long.hashCode(this.f4162f) + B.j.b(iD, 31, this.f4161e);
    }

    @Override // p052t0.Q
    public final n j() {
        return new C0312n(new I(this, 13));
    }

    @Override // p052t0.Q
    public final void k(n nVar) {
        C0312n c0312n = (C0312n) nVar;
        c0312n.f4442u = new I(this, 13);
        Z z2 = AbstractC0534f.r(c0312n, 2).f6805u;
        if (z2 != null) {
            z2.m1(c0312n.f4442u, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) e.b(this.f4158b));
        sb.append(", shape=");
        sb.append(this.f4159c);
        sb.append(", clip=");
        sb.append(this.f4160d);
        sb.append(", ambientColor=");
        B.j.n(this.f4161e, sb, ", spotColor=");
        sb.append((Object) C0316s.i(this.f4162f));
        sb.append(')');
        return sb.toString();
    }
}
