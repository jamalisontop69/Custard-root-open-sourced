package p055u0;

import A.F;
import A.I;
import F1.q;
import V.n;
import Y.a;
import Y.c;
import Y.d;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p021i.C0347b;
import p021i.C0352g;
import p052t0.AbstractC0534f;
import p052t0.Q;
import p052t0.o0;

/* JADX INFO: renamed from: u0.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC0606n0 implements View.OnDragListener, a {
    public final d a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0352g f7297b = new C0352g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DragAndDropModifierOnDragListener$modifier$1 f7298c = new Q() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f4213b.a.hashCode();
        }

        @Override // p052t0.Q
        public final n j() {
            return this.f4213b.a;
        }

        @Override // p052t0.Q
        public final /* bridge */ /* synthetic */ void k(n nVar) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        F f2 = new F(dragEvent, 10);
        int action = dragEvent.getAction();
        o0 o0Var = o0.f6859h;
        d dVar = this.a;
        switch (action) {
            case 1:
                dVar.getClass();
                q qVar = new q();
                c cVar = new c(f2, dVar, qVar);
                if (cVar.k(dVar) == o0Var) {
                    AbstractC0534f.x(dVar, cVar);
                }
                boolean z2 = qVar.f801h;
                C0352g c0352g = this.f7297b;
                c0352g.getClass();
                C0347b c0347b = new C0347b(c0352g);
                while (c0347b.hasNext()) {
                    ((d) c0347b.next()).M0(f2);
                }
                return z2;
            case 2:
                dVar.L0(f2);
                return false;
            case 3:
                return dVar.I0(f2);
            case 4:
                dVar.getClass();
                I i2 = new I(f2, 12);
                if (i2.k(dVar) != o0Var) {
                    return false;
                }
                AbstractC0534f.x(dVar, i2);
                return false;
            case 5:
                dVar.J0(f2);
                return false;
            case 6:
                dVar.K0(f2);
                return false;
            default:
                return false;
        }
    }
}
