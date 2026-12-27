package p027k;

import E1.a;
import E1.c;
import F1.k;
import p006c0.K;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class B extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f4991j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(a aVar, boolean z2) {
        super(1);
        this.f4990i = z2;
        this.f4991j = aVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        ((K) obj).d(!this.f4990i && ((Boolean) this.f4991j.b()).booleanValue());
        return m.a;
    }
}
