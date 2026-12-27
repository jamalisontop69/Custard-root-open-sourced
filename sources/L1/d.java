package L1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p053t1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f2183h;

    public d(e eVar) {
        this.f2183h = eVar;
    }

    @Override // p053t1.b
    public final int a() {
        return this.f2183h.a.groupCount() + 1;
    }

    @Override // p053t1.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        String strGroup = this.f2183h.a.group(i2);
        return strGroup == null ? "" : strGroup;
    }

    @Override // p053t1.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // p053t1.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
