package O;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o[] f2353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2355j = true;

    public d(n nVar, o[] oVarArr) {
        this.f2353h = oVarArr;
        oVarArr[0].a(nVar.f2372d, Integer.bitCount(nVar.a) * 2, 0);
        this.f2354i = 0;
        a();
    }

    public final void a() {
        int i2 = this.f2354i;
        o[] oVarArr = this.f2353h;
        o oVar = oVarArr[i2];
        if (oVar.f2375j < oVar.f2374i) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1) {
                o oVar2 = oVarArr[i2];
                int i3 = oVar2.f2375j;
                Object[] objArr = oVar2.f2373h;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f2375j = i3 + 1;
                    iB = b(i2);
                }
            }
            if (iB != -1) {
                this.f2354i = iB;
                return;
            }
            if (i2 > 0) {
                o oVar3 = oVarArr[i2 - 1];
                int i4 = oVar3.f2375j;
                int length2 = oVar3.f2373h.length;
                oVar3.f2375j = i4 + 1;
            }
            oVarArr[i2].a(n.f2369e.f2372d, 0, 0);
            i2--;
        }
        this.f2355j = false;
    }

    public final int b(int i2) {
        o[] oVarArr = this.f2353h;
        o oVar = oVarArr[i2];
        int i3 = oVar.f2375j;
        if (i3 < oVar.f2374i) {
            return i2;
        }
        Object[] objArr = oVar.f2373h;
        if (i3 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i3];
        F1.j.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i2 == 6) {
            o oVar2 = oVarArr[i2 + 1];
            Object[] objArr2 = nVar.f2372d;
            oVar2.a(objArr2, objArr2.length, 0);
        } else {
            oVarArr[i2 + 1].a(nVar.f2372d, Integer.bitCount(nVar.a) * 2, 0);
        }
        return b(i2 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2355j;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f2355j) {
            throw new NoSuchElementException();
        }
        Object next = this.f2353h[this.f2354i].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
