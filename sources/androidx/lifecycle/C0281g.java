package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281g implements r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4276h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f4278j;

    public C0281g(InterfaceC0279e interfaceC0279e, r rVar) {
        F1.j.e(interfaceC0279e, "defaultLifecycleObserver");
        this.f4277i = interfaceC0279e;
        this.f4278j = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0293t interfaceC0293t, EnumC0288n enumC0288n) {
        switch (this.f4276h) {
            case 0:
                int i2 = AbstractC0280f.a[enumC0288n.ordinal()];
                InterfaceC0279e interfaceC0279e = (InterfaceC0279e) this.f4277i;
                switch (i2) {
                    case 1:
                        interfaceC0279e.getClass();
                        break;
                    case 2:
                        interfaceC0279e.d(interfaceC0293t);
                        break;
                    case 3:
                        interfaceC0279e.b(interfaceC0293t);
                        break;
                    case 4:
                        interfaceC0279e.getClass();
                        break;
                    case 5:
                        interfaceC0279e.c(interfaceC0293t);
                        break;
                    case 6:
                        interfaceC0279e.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                r rVar = (r) this.f4278j;
                if (rVar != null) {
                    rVar.f(interfaceC0293t, enumC0288n);
                    return;
                }
                return;
            case 1:
                if (enumC0288n == EnumC0288n.ON_START) {
                    ((v) this.f4277i).f(this);
                    ((p041o1.e) this.f4278j).d();
                    return;
                }
                return;
            default:
                HashMap map = ((C0276b) this.f4278j).a;
                List list = (List) map.get(enumC0288n);
                Object obj = this.f4277i;
                C0276b.a(list, interfaceC0293t, enumC0288n, obj);
                C0276b.a((List) map.get(EnumC0288n.ON_ANY), interfaceC0293t, enumC0288n, obj);
                return;
        }
    }

    public C0281g(Object obj) {
        this.f4277i = obj;
        C0278d c0278d = C0278d.f4274c;
        Class<?> cls = obj.getClass();
        C0276b c0276b = (C0276b) c0278d.a.get(cls);
        this.f4278j = c0276b == null ? c0278d.a(cls, null) : c0276b;
    }

    public C0281g(v vVar, p041o1.e eVar) {
        this.f4277i = vVar;
        this.f4278j = eVar;
    }
}
