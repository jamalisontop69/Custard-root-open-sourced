package p054u;

import E1.c;
import F1.k;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.k f6966j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(S.k kVar, int i2) {
        super(1);
        this.f6965i = i2;
        this.f6966j = kVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f6965i) {
            case 0:
                S.k kVar = this.f6966j;
                return Boolean.valueOf(kVar != null ? kVar.d(obj) : true);
            default:
                return new T(this.f6966j, (Map) obj);
        }
    }
}
