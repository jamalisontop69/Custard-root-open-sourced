package p021i;

import F1.j;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: i.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0349d implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4905i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0351f f4907k;

    public C0349d(C0351f c0351f) {
        this.f4907k = c0351f;
        this.f4904h = c0351f.f4893j - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f4906j) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i2 = this.f4905i;
        C0351f c0351f = this.f4907k;
        return j.a(key, c0351f.e(i2)) && j.a(entry.getValue(), c0351f.h(this.f4905i));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f4906j) {
            return this.f4907k.e(this.f4905i);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f4906j) {
            return this.f4907k.h(this.f4905i);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4905i < this.f4904h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f4906j) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i2 = this.f4905i;
        C0351f c0351f = this.f4907k;
        Object objE = c0351f.e(i2);
        Object objH = c0351f.h(this.f4905i);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f4905i++;
        this.f4906j = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f4906j) {
            throw new IllegalStateException();
        }
        this.f4907k.f(this.f4905i);
        this.f4905i--;
        this.f4904h--;
        this.f4906j = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f4906j) {
            return this.f4907k.g(this.f4905i, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
