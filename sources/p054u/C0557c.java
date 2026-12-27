package p054u;

import p062w1.d;
import p068y1.c;

/* JADX INFO: renamed from: u.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0557c extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f6990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f6991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0558d f6992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6993n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0557c(C0558d c0558d, d dVar) {
        super(dVar);
        this.f6992m = c0558d;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f6991l = obj;
        this.f6993n |= Integer.MIN_VALUE;
        return this.f6992m.j(this);
    }
}
