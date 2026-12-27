package p070z0;

import O0.i;
import p062w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p068y1.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f7878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f7879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f7880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7882o;
    public /* synthetic */ Object p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ f f7883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7884r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, d dVar) {
        super(dVar);
        this.f7883q = fVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.p = obj;
        this.f7884r |= Integer.MIN_VALUE;
        return f.a(this.f7883q, null, null, this);
    }
}
