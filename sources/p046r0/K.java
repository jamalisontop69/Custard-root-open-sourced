package p046r0;

import p003b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class K implements b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final K f6269i = new K(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6270h;

    public /* synthetic */ K(int i2) {
        this.f6270h = i2;
    }

    public long a(long j2, long j3) {
        switch (this.f6270h) {
            case 1:
                float fMin = Math.min(f.d(j3) / f.d(j2), f.b(j3) / f.b(j2));
                return V.a(fMin, fMin);
            default:
                if (f.d(j2) <= f.d(j3) && f.b(j2) <= f.b(j3)) {
                    return V.a(1.0f, 1.0f);
                }
                float fMin2 = Math.min(f.d(j3) / f.d(j2), f.b(j3) / f.b(j2));
                return V.a(fMin2, fMin2);
        }
    }

    @Override // p046r0.b0
    public boolean f(Object obj, Object obj2) {
        return false;
    }

    @Override // p046r0.b0
    public void j(a0 a0Var) {
        a0Var.clear();
    }

    public String toString() {
        switch (this.f6270h) {
            case 3:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
