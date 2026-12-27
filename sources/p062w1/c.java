package p062w1;

import E1.e;
import F1.j;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f7483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f7484i;

    public c(g gVar, i iVar) {
        j.e(iVar, "left");
        j.e(gVar, "element");
        this.f7483h = iVar;
        this.f7484i = gVar;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i2 = 2;
            c cVar2 = cVar;
            int i3 = 2;
            while (true) {
                i iVar = cVar2.f7483h;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i3++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f7483h;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i2++;
            }
            if (i3 != i2) {
                return false;
            }
            while (true) {
                g gVar = this.f7484i;
                if (!j.a(cVar.n(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = this.f7483h;
                if (!(iVar3 instanceof c)) {
                    j.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    g gVar2 = (g) iVar3;
                    zA = j.a(cVar.n(gVar2.getKey()), gVar2);
                    break;
                }
                this = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f7484i.hashCode() + this.f7483h.hashCode();
    }

    @Override // p062w1.i
    public final i j(i iVar) {
        j.e(iVar, "context");
        return iVar == j.f7487h ? this : (i) iVar.u(this, b.f7481k);
    }

    @Override // p062w1.i
    public final g n(h hVar) {
        j.e(hVar, "key");
        while (true) {
            g gVarN = this.f7484i.n(hVar);
            if (gVarN != null) {
                return gVarN;
            }
            i iVar = this.f7483h;
            if (!(iVar instanceof c)) {
                return iVar.n(hVar);
            }
            this = (c) iVar;
        }
    }

    @Override // p062w1.i
    public final i q(h hVar) {
        j.e(hVar, "key");
        g gVar = this.f7484i;
        g gVarN = gVar.n(hVar);
        i iVar = this.f7483h;
        if (gVarN != null) {
            return iVar;
        }
        i iVarQ = iVar.q(hVar);
        if (iVarQ == iVar) {
            return this;
        }
        return iVarQ == j.f7487h ? gVar : new c(gVar, iVarQ);
    }

    public final String toString() {
        return "[" + ((String) u("", b.f7480j)) + ']';
    }

    @Override // p062w1.i
    public final Object u(Object obj, e eVar) {
        return eVar.i(this.f7483h.u(obj, eVar), this.f7484i);
    }
}
