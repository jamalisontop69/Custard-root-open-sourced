package p039o;

import p030l.AbstractC0377e;
import p030l.C0394w;
import p030l.InterfaceC0385m;
import p030l.n0;

/* JADX INFO: renamed from: o.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0439f implements InterfaceC0435d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f5966b = AbstractC0377e.m(125, 0, new C0394w(0.25f, 0.1f, 0.25f), 2);

    @Override // p039o.InterfaceC0435d
    public final float a(float f2, float f3, float f4) {
        float fAbs = Math.abs((f3 + f2) - f2);
        float f5 = (0.3f * f4) - (0.0f * fAbs);
        float f6 = f4 - f5;
        if ((fAbs <= f4) && f6 < fAbs) {
            f5 = f4 - fAbs;
        }
        return f2 - f5;
    }

    @Override // p039o.InterfaceC0435d
    public final InterfaceC0385m b() {
        return this.f5966b;
    }
}
