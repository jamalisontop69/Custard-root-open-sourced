package H;

import F1.v;
import J.InterfaceC0119f0;
import p055u0.C0618u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f extends F1.m implements J1.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1367o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i2, int i3, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i2);
        this.f1367o = i3;
    }

    @Override // F1.c
    public final J1.a a() {
        v.a.getClass();
        return this;
    }

    @Override // E1.a
    public final Object b() {
        return get();
    }

    @Override // J1.c
    public final Object get() {
        switch (this.f1367o) {
            case 0:
                return ((InterfaceC0119f0) this.f790i).getValue();
            default:
                return ((C0618u) this.f790i).getLayoutDirection();
        }
    }
}
