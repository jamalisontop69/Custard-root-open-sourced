package p055u0;

import p062w1.d;
import p065x1.a;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f7175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f7176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7177m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t2, d dVar) {
        super(dVar);
        this.f7176l = t2;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f7175k = obj;
        this.f7177m |= Integer.MIN_VALUE;
        this.f7176l.a(null, this);
        return a.f7495h;
    }
}
