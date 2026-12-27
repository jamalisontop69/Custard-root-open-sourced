package G;

import C0.C0038b;
import android.graphics.Matrix;
import android.graphics.Path;
import p006c0.C0307i;

/* JADX INFO: loaded from: classes.dex */
public final class O extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f947l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(int i2, p046r0.P p, int i3) {
        super(1);
        this.f944i = 0;
        this.f946k = i2;
        this.f945j = p;
        this.f947l = i3;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f944i) {
            case 0:
                p046r0.P p = (p046r0.P) this.f945j;
                p046r0.O.d((p046r0.O) obj, p, H1.a.O((this.f946k - p.f6274h) / 2.0f), H1.a.O((this.f947l - p.f6275i) / 2.0f));
                return p050s1.m.a;
            case 1:
                p046r0.O.g((p046r0.O) obj, (p046r0.P) this.f945j, this.f946k, this.f947l);
                return p050s1.m.a;
            case 2:
                p046r0.O.d((p046r0.O) obj, (p046r0.P) this.f945j, this.f946k, this.f947l);
                return p050s1.m.a;
            case 3:
                p046r0.O.d((p046r0.O) obj, (p046r0.P) this.f945j, -this.f946k, -this.f947l);
                return p050s1.m.a;
            default:
                C0.r rVar = (C0.r) obj;
                C0038b c0038b = rVar.a;
                int iB = rVar.b(this.f946k);
                int iB2 = rVar.b(this.f947l);
                CharSequence charSequence = c0038b.f533e;
                if (iB < 0 || iB > iB2 || iB2 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + iB + ") or end(" + iB2 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                D0.B b2 = c0038b.f532d;
                b2.f619f.getSelectionPath(iB, iB2, path);
                int i2 = b2.f621h;
                if (i2 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i2);
                }
                long jV = S1.b.v(0.0f, rVar.f579f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(p003b0.c.d(jV), p003b0.c.e(jV));
                path.transform(matrix);
                C0307i c0307i = (C0307i) ((p006c0.G) this.f945j);
                c0307i.getClass();
                c0307i.a.addPath(path, p003b0.c.d(0L), p003b0.c.e(0L));
                return p050s1.m.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(Object obj, int i2, int i3, int i4) {
        super(1);
        this.f944i = i4;
        this.f945j = obj;
        this.f946k = i2;
        this.f947l = i3;
    }
}
