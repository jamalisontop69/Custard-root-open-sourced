package Y;

import A.F;
import F1.k;
import F1.q;
import p037n0.m;
import p052t0.o0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3310i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f3311j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(F f2, d dVar, q qVar) {
        super(1);
        this.f3311j = qVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3310i) {
            case 0:
                d dVar = (d) obj;
                if (!dVar.f3055t) {
                    return o0.f6860i;
                }
                if (!(dVar.f3313v == null)) {
                    S1.b.Y("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    throw null;
                }
                dVar.f3313v = null;
                q qVar = this.f3311j;
                qVar.f801h = qVar.f801h;
                return o0.f6859h;
            default:
                if (!((m) obj).f5714w) {
                    return o0.f6859h;
                }
                this.f3311j.f801h = false;
                return o0.f6861j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q qVar) {
        super(1);
        this.f3311j = qVar;
    }
}
