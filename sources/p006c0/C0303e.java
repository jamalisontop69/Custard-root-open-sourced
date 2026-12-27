package p006c0;

import android.view.ViewGroup;
import p013f0.b;
import p013f0.c;

/* JADX INFO: renamed from: c0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303e implements y {
    public final ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4433b = new Object();

    public C0303e(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // p006c0.y
    public final void a(b bVar) {
        synchronized (this.f4433b) {
            if (!bVar.f4607q) {
                bVar.f4607q = true;
                bVar.b();
            }
        }
    }

    @Override // p006c0.y
    public final b b() {
        b bVar;
        synchronized (this.f4433b) {
            AbstractC0302d.a(this.a);
            bVar = new b(new c());
        }
        return bVar;
    }
}
