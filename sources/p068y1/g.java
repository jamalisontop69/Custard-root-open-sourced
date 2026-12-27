package p068y1;

import p062w1.d;
import p062w1.i;
import p062w1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends a {
    public g(d dVar) {
        super(dVar);
        if (dVar != null && dVar.v() != j.f7487h) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // p062w1.d
    public final i v() {
        return j.f7487h;
    }
}
