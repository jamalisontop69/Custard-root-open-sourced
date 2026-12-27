package N;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Collection f2293j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, Collection collection) {
        super(1);
        this.f2292i = i2;
        this.f2293j = collection;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f2292i) {
            case 0:
                return Boolean.valueOf(this.f2293j.contains(obj));
            case 1:
                return Boolean.valueOf(this.f2293j.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f2293j));
        }
    }
}
