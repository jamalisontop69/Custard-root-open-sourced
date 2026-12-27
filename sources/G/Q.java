package G;

import J.W0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q extends F1.p implements J1.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f948o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(int i2, int i3, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i2);
        this.f948o = i3;
    }

    @Override // F1.c
    public final J1.a a() {
        F1.v.a.getClass();
        return this;
    }

    @Override // E1.a
    public final Object b() {
        return get();
    }

    @Override // J1.c
    public final Object get() {
        switch (this.f948o) {
            case 0:
                return ((W0) this.f790i).getValue();
            case 1:
                return this.f790i.getClass().getSimpleName();
            case 2:
                return ((W0) this.f790i).getValue();
            default:
                return ((W0) this.f790i).getValue();
        }
    }
}
