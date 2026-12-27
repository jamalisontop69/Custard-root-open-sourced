package F1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements J1.a, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient J1.a f789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Class f791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f794m;

    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f790i = obj;
        this.f791j = cls;
        this.f792k = str;
        this.f793l = str2;
        this.f794m = z2;
    }

    public abstract J1.a a();

    public final d c() {
        Class cls = this.f791j;
        if (cls == null) {
            return null;
        }
        if (!this.f794m) {
            return v.a(cls);
        }
        v.a.getClass();
        return new n(cls);
    }
}
