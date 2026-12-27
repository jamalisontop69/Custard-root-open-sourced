package p002b;

import E1.a;
import F1.j;

/* JADX INFO: loaded from: classes.dex */
public final class z implements InterfaceC0296c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f4359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f4360i;

    public z(A a, s sVar) {
        j.e(sVar, "onBackPressedCallback");
        this.f4360i = a;
        this.f4359h = sVar;
    }

    @Override // p002b.InterfaceC0296c
    public final void cancel() {
        A a = this.f4360i;
        p053t1.j jVar = a.f4296b;
        s sVar = this.f4359h;
        jVar.remove(sVar);
        if (j.a(a.f4297c, sVar)) {
            sVar.getClass();
            a.f4297c = null;
        }
        sVar.getClass();
        sVar.f4346b.remove(this);
        a aVar = sVar.f4347c;
        if (aVar != null) {
            aVar.b();
        }
        sVar.f4347c = null;
    }
}
