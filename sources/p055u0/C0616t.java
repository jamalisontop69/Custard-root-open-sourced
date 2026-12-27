package p055u0;

import p062w1.d;
import p065x1.a;
import p068y1.c;

/* JADX INFO: renamed from: u0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0616t extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f7333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0618u f7334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7335m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0616t(C0618u c0618u, d dVar) {
        super(dVar);
        this.f7334l = c0618u;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f7333k = obj;
        this.f7335m |= Integer.MIN_VALUE;
        this.f7334l.I(null, this);
        return a.f7495h;
    }
}
