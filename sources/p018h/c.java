package p018h;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f4647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f4649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f4650k;

    public c(Object obj, Object obj2) {
        this.f4647h = obj;
        this.f4648i = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f4647h.equals(cVar.f4647h) && this.f4648i.equals(cVar.f4648i);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4647h;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4648i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f4648i.hashCode() ^ this.f4647h.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f4647h + "=" + this.f4648i;
    }
}
