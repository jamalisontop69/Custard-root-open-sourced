package p050s1;

import E1.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f6503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Object f6504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f6505j;

    public j(a aVar) {
        F1.j.e(aVar, "initializer");
        this.f6503h = aVar;
        this.f6504i = l.a;
        this.f6505j = this;
    }

    @Override // p050s1.d
    public final Object getValue() {
        Object objB;
        Object obj = this.f6504i;
        l lVar = l.a;
        if (obj != lVar) {
            return obj;
        }
        synchronized (this.f6505j) {
            objB = this.f6504i;
            if (objB == lVar) {
                a aVar = this.f6503h;
                F1.j.b(aVar);
                objB = aVar.b();
                this.f6504i = objB;
                this.f6503h = null;
            }
        }
        return objB;
    }

    public final String toString() {
        return this.f6504i != l.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
