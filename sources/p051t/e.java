package p051t;

import E1.c;
import E1.g;
import R.a;
import p054u.r;

/* JADX INFO: loaded from: classes.dex */
public final class e implements r {
    public final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.e f6514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f6515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f6516d;

    public e(c cVar, E1.e eVar, c cVar2, a aVar) {
        this.a = cVar;
        this.f6514b = eVar;
        this.f6515c = cVar2;
        this.f6516d = aVar;
    }

    @Override // p054u.r
    public final c a() {
        return this.f6515c;
    }

    @Override // p054u.r
    public final c getKey() {
        return this.a;
    }
}
