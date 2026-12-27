package p062w1;

import E1.e;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f7487h = new j();

    public final int hashCode() {
        return 0;
    }

    @Override // p062w1.i
    public final i j(i iVar) {
        F1.j.e(iVar, "context");
        return iVar;
    }

    @Override // p062w1.i
    public final g n(h hVar) {
        F1.j.e(hVar, "key");
        return null;
    }

    @Override // p062w1.i
    public final i q(h hVar) {
        F1.j.e(hVar, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p062w1.i
    public final Object u(Object obj, e eVar) {
        return obj;
    }
}
