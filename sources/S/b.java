package S;

import A.y;
import J.E0;
import J.Z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f2729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f2730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f2732k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object[] f2733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f2734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y f2735n = new y(this, 14);

    public b(n nVar, k kVar, String str, Object obj, Object[] objArr) {
        this.f2729h = nVar;
        this.f2730i = kVar;
        this.f2731j = str;
        this.f2732k = obj;
        this.f2733l = objArr;
    }

    public final void a() {
        String strW;
        k kVar = this.f2730i;
        if (this.f2734m != null) {
            throw new IllegalArgumentException(("entry(" + this.f2734m + ") is not null").toString());
        }
        if (kVar != null) {
            y yVar = this.f2735n;
            Object objB = yVar.b();
            if (objB == null || kVar.d(objB)) {
                this.f2734m = kVar.a(this.f2731j, yVar);
                return;
            }
            if (objB instanceof T.o) {
                T.o oVar = (T.o) objB;
                if (oVar.c() == Z.f1889j || oVar.c() == Z.f1892m || oVar.c() == Z.f1890k) {
                    strW = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strW = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strW = p031l0.c.w(objB);
            }
            throw new IllegalArgumentException(strW);
        }
    }

    @Override // J.E0
    public final void b() {
        j jVar = this.f2734m;
        if (jVar != null) {
            ((I0.n) jVar).q();
        }
    }

    @Override // J.E0
    public final void c() {
        a();
    }

    @Override // J.E0
    public final void d() {
        j jVar = this.f2734m;
        if (jVar != null) {
            ((I0.n) jVar).q();
        }
    }
}
