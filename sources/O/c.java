package O;

/* JADX INFO: loaded from: classes.dex */
public class c extends p053t1.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f2350j = new c(n.f2369e, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f2351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2352i;

    public c(n nVar, int i2) {
        this.f2351h = nVar;
        this.f2352i = i2;
    }

    public final c a(Object obj, P.a aVar) {
        m mVarU = this.f2351h.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return mVarU == null ? this : new c((n) mVarU.f2368b, this.f2352i + mVarU.a);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f2351h.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f2351h.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
