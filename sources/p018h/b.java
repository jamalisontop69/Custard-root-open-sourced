package p018h;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f4645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4646j;

    public b(c cVar, c cVar2, int i2) {
        this.f4646j = i2;
        this.f4644h = cVar2;
        this.f4645i = cVar;
    }

    @Override // p018h.e
    public final void a(c cVar) {
        c cVarC = null;
        if (this.f4644h == cVar && cVar == this.f4645i) {
            this.f4645i = null;
            this.f4644h = null;
        }
        c cVar2 = this.f4644h;
        if (cVar2 == cVar) {
            this.f4644h = b(cVar2);
        }
        c cVar3 = this.f4645i;
        if (cVar3 == cVar) {
            c cVar4 = this.f4644h;
            if (cVar3 != cVar4 && cVar4 != null) {
                cVarC = c(cVar3);
            }
            this.f4645i = cVarC;
        }
    }

    public final c b(c cVar) {
        switch (this.f4646j) {
            case 0:
                return cVar.f4650k;
            default:
                return cVar.f4649j;
        }
    }

    public final c c(c cVar) {
        switch (this.f4646j) {
            case 0:
                return cVar.f4649j;
            default:
                return cVar.f4650k;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4645i != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f4645i;
        c cVar2 = this.f4644h;
        this.f4645i = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
        return cVar;
    }
}
