package W1;

import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q extends F1.h implements E1.e {
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(i2, i3, cls, obj, str, str2);
        this.p = i4;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.p) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                F1.j.e(str, "p0");
                F1.j.e(str2, "p1");
                ((r) this.f790i).w(str, str2);
                return p050s1.m.a;
            case 1:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                F1.j.e(str3, "p0");
                F1.j.e(str4, "p1");
                ((r) this.f790i).w(str3, str4);
                return p050s1.m.a;
            default:
                return Boolean.valueOf(C0618u.h((C0618u) this.f790i, (p000a0.b) obj, (p003b0.d) obj2));
        }
    }
}
