package O;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, G1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2347i;

    public a(Object obj, Object obj2) {
        this.f2346h = obj;
        this.f2347i = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && F1.j.a(entry.getKey(), this.f2346h) && F1.j.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2346h;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f2347i;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f2346h;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2346h);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
