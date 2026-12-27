package O;

import F1.x;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R.c f2356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f2357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2359n;

    public e(R.c cVar, o[] oVarArr) {
        super(cVar.f2598i, oVarArr);
        this.f2356k = cVar;
        this.f2359n = cVar.f2600k;
    }

    public final void c(int i2, n nVar, Object obj, int i3) {
        int i4 = i3 * 5;
        o[] oVarArr = this.f2353h;
        if (i4 <= 30) {
            int iG = 1 << H1.a.G(i2, i4);
            if (nVar.h(iG)) {
                oVarArr[i3].a(nVar.f2372d, Integer.bitCount(nVar.a) * 2, nVar.f(iG));
                this.f2354i = i3;
                return;
            } else {
                int iT = nVar.t(iG);
                n nVarS = nVar.s(iT);
                oVarArr[i3].a(nVar.f2372d, Integer.bitCount(nVar.a) * 2, iT);
                c(i2, nVarS, obj, i3 + 1);
                return;
            }
        }
        o oVar = oVarArr[i3];
        Object[] objArr = nVar.f2372d;
        oVar.a(objArr, objArr.length, 0);
        while (true) {
            o oVar2 = oVarArr[i3];
            if (F1.j.a(oVar2.f2373h[oVar2.f2375j], obj)) {
                this.f2354i = i3;
                return;
            } else {
                oVarArr[i3].f2375j += 2;
            }
        }
    }

    @Override // O.d, java.util.Iterator
    public final Object next() {
        if (this.f2356k.f2600k != this.f2359n) {
            throw new ConcurrentModificationException();
        }
        if (!this.f2355j) {
            throw new NoSuchElementException();
        }
        o oVar = this.f2353h[this.f2354i];
        this.f2357l = oVar.f2373h[oVar.f2375j];
        this.f2358m = true;
        return super.next();
    }

    @Override // O.d, java.util.Iterator
    public final void remove() {
        if (!this.f2358m) {
            throw new IllegalStateException();
        }
        boolean z2 = this.f2355j;
        R.c cVar = this.f2356k;
        if (!z2) {
            x.c(cVar).remove(this.f2357l);
        } else {
            if (!z2) {
                throw new NoSuchElementException();
            }
            o oVar = this.f2353h[this.f2354i];
            Object obj = oVar.f2373h[oVar.f2375j];
            x.c(cVar).remove(this.f2357l);
            c(obj != null ? obj.hashCode() : 0, cVar.f2598i, obj, 0);
        }
        this.f2357l = null;
        this.f2358m = false;
        this.f2359n = cVar.f2600k;
    }
}
