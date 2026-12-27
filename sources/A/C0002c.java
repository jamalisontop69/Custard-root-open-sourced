package A;

import P1.InterfaceC0197f;
import android.os.Build;
import android.view.View;
import p055u0.C0623w0;

/* JADX INFO: renamed from: A.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0002c implements InterfaceC0197f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f58h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f59i;

    public /* synthetic */ C0002c(Object obj, int i2) {
        this.f58h = i2;
        this.f59i = obj;
    }

    @Override // P1.InterfaceC0197f
    public final Object a(Object obj, p062w1.d dVar) {
        switch (this.f58h) {
            case 0:
                z zVar = (z) this.f59i;
                if (Build.VERSION.SDK_INT >= 34) {
                    C0011l.a.a(zVar.r(), (View) zVar.f88i);
                } else {
                    zVar.getClass();
                }
                break;
            case 1:
                p044q.i iVar = (p044q.i) obj;
                boolean z2 = iVar instanceof p044q.g;
                T.q qVar = (T.q) this.f59i;
                if (z2) {
                    qVar.add(iVar);
                } else if (iVar instanceof p044q.h) {
                    qVar.remove(((p044q.h) iVar).a);
                } else if (iVar instanceof p044q.d) {
                    qVar.add(iVar);
                } else if (iVar instanceof p044q.e) {
                    qVar.remove(((p044q.e) iVar).a);
                } else if (iVar instanceof p044q.l) {
                    qVar.add(iVar);
                } else if (iVar instanceof p044q.m) {
                    qVar.remove(((p044q.m) iVar).a);
                } else if (iVar instanceof p044q.k) {
                    qVar.remove(((p044q.k) iVar).a);
                }
                break;
            default:
                ((C0623w0) this.f59i).f7419h.h(((Number) obj).floatValue());
                break;
        }
        return p050s1.m.a;
    }
}
