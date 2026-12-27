package p066y;

import E1.e;
import F1.k;
import J.C0114d;
import J.r;
import V.o;
import p050s1.m;

/* JADX INFO: renamed from: y.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0630a extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f7611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f7612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7613k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0630a(o oVar, int i2, int i3) {
        super(2);
        this.f7611i = oVar;
        this.f7612j = i2;
        this.f7613k = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iW = C0114d.W(this.f7612j | 1);
        int i2 = this.f7613k;
        AbstractC0633d.b(this.f7611i, (r) obj, iW, i2);
        return m.a;
    }
}
