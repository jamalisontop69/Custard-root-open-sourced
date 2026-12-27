package p070z0;

import E1.c;
import F1.g;
import F1.j;
import F1.v;
import F1.w;
import L.d;
import java.io.Serializable;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements c, g, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f7902h;

    public i(d dVar) {
        this.f7902h = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        iVar.getClass();
        return j.a(this.f7902h, iVar.f7902h) && d.class.equals(d.class);
    }

    public final int hashCode() {
        Object obj = this.f7902h;
        return ((((((((((d.class.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31) + 96417) * 31) + 1636195860) * 31) + 1237) * 31) + 1) * 31) + 4;
    }

    @Override // F1.g
    public final int j() {
        return 1;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        ((d) this.f7902h).b((k) obj);
        return m.a;
    }

    public final String toString() {
        v.a.getClass();
        return w.a(this);
    }
}
