package p039o;

import F1.t;
import p062w1.d;
import p068y1.c;

/* JADX INFO: renamed from: o.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0458o0 extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f6038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f6039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0469u0 f6040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6041n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0458o0(C0469u0 c0469u0, d dVar) {
        super(dVar);
        this.f6040m = c0469u0;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f6039l = obj;
        this.f6041n |= Integer.MIN_VALUE;
        return this.f6040m.b(0L, this);
    }
}
