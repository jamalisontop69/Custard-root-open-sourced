package Y1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List f3375k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G0(E1.c cVar, List list, int i2) {
        super(1);
        this.f3373i = i2;
        this.f3374j = cVar;
        this.f3375k = list;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3373i) {
            case 0:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
            case 1:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
            case 2:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
            case 3:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
            case 4:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
            default:
                return this.f3374j.k(this.f3375k.get(((Number) obj).intValue()));
        }
    }
}
