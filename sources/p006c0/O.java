package p006c0;

import A.I;
import B.j;
import C.C0034x;
import V.n;
import p046r0.G;
import p046r0.J;
import p046r0.P;
import p052t0.InterfaceC0550w;
import p053t1.u;

/* JADX INFO: loaded from: classes.dex */
public final class O extends n implements InterfaceC0550w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f4414A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f4415B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f4416C;
    public float D;
    public long E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public N f4417F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f4418G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f4419H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f4420I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f4421J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public I f4422K;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4423u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4424v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f4425w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f4426x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4427y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4428z;

    @Override // p052t0.InterfaceC0550w
    public final p046r0.I d(J j2, G g2, long j3) {
        P pE = g2.e(j3);
        return j2.x(pE.f6274h, pE.f6275i, u.f6912h, new C0034x(pE, 16, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f4423u);
        sb.append(", scaleY=");
        sb.append(this.f4424v);
        sb.append(", alpha = ");
        sb.append(this.f4425w);
        sb.append(", translationX=");
        sb.append(this.f4426x);
        sb.append(", translationY=");
        sb.append(this.f4427y);
        sb.append(", shadowElevation=");
        sb.append(this.f4428z);
        sb.append(", rotationX=");
        sb.append(this.f4414A);
        sb.append(", rotationY=");
        sb.append(this.f4415B);
        sb.append(", rotationZ=");
        sb.append(this.f4416C);
        sb.append(", cameraDistance=");
        sb.append(this.D);
        sb.append(", transformOrigin=");
        sb.append((Object) S.d(this.E));
        sb.append(", shape=");
        sb.append(this.f4417F);
        sb.append(", clip=");
        sb.append(this.f4418G);
        sb.append(", renderEffect=null, ambientShadowColor=");
        j.n(this.f4419H, sb, ", spotShadowColor=");
        j.n(this.f4420I, sb, ", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f4421J + ')'));
        sb.append(')');
        return sb.toString();
    }

    @Override // V.n
    public final boolean x0() {
        return false;
    }
}
