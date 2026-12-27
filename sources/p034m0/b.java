package p034m0;

import p062w1.d;
import p068y1.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f5590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5591m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, d dVar2) {
        super(dVar2);
        this.f5590l = dVar;
    }

    @Override // p068y1.a
    public final Object o(Object obj) {
        this.f5589k = obj;
        this.f5591m |= Integer.MIN_VALUE;
        return this.f5590l.a(0L, 0L, this);
    }
}
