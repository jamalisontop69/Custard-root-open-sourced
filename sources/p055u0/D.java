package p055u0;

import O1.b;
import p021i.r;
import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class D extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public G f7061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f7062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f7063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f7064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G f7065o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(G g2, d dVar) {
        super(dVar);
        this.f7065o = g2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f7064n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.f7065o.e(this);
    }
}
