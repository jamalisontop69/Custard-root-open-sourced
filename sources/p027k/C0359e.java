package p027k;

import E1.c;
import F1.j;
import F1.k;

/* JADX INFO: renamed from: k.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0359e extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f5043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f5044j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0359e(Object obj, int i2) {
        super(1);
        this.f5043i = i2;
        this.f5044j = obj;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f5043i) {
            case 0:
                return Boolean.valueOf(j.a(obj, this.f5044j));
            case 1:
                ((Number) obj).intValue();
                return this.f5044j;
            default:
                ((Number) obj).intValue();
                return this.f5044j;
        }
    }
}
