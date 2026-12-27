package R0;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class r extends F1.k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s f2679j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(s sVar, int i2) {
        super(0);
        this.f2678i = i2;
        this.f2679j = sVar;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f2678i) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f2679j.D.saveHierarchyState(sparseArray);
                return sparseArray;
            case 1:
                s sVar = this.f2679j;
                sVar.getReleaseBlock().k(sVar.D);
                s.f(sVar);
                return p050s1.m.a;
            case 2:
                s sVar2 = this.f2679j;
                sVar2.getResetBlock().k(sVar2.D);
                return p050s1.m.a;
            default:
                s sVar3 = this.f2679j;
                sVar3.getUpdateBlock().k(sVar3.D);
                return p050s1.m.a;
        }
    }
}
