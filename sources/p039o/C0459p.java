package p039o;

/* JADX INFO: renamed from: o.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0459p implements U {
    public final /* synthetic */ C0461q a;

    public C0459p(C0461q c0461q) {
        this.a = c0461q;
    }

    @Override // p039o.U
    public final float a(float f2) {
        if (Float.isNaN(f2)) {
            return 0.0f;
        }
        C0461q c0461q = this.a;
        float fFloatValue = ((Number) c0461q.a.k(Float.valueOf(f2))).floatValue();
        c0461q.f6046e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        c0461q.f6047f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
