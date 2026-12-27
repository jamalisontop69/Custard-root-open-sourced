package p048s;

import E1.e;
import p033m.a0;
import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class t extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x f6452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a0 f6453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f6454m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f6455n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ x f6456o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, d dVar) {
        super(dVar);
        this.f6456o = xVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f6455n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.f6456o.c(null, null, this);
    }
}
