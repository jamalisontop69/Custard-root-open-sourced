package A0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.a f180j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(E1.a aVar, int i2) {
        super(1);
        this.f179i = i2;
        this.f180j = aVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        boolean z2 = true;
        p050s1.m mVar = p050s1.m.a;
        E1.a aVar = this.f180j;
        switch (this.f179i) {
            case 0:
                List list = (List) obj;
                Float f2 = (Float) aVar.b();
                if (f2 == null) {
                    z2 = false;
                } else {
                    list.add(f2);
                }
                return Boolean.valueOf(z2);
            case 1:
                return new p003b0.c(((p003b0.c) aVar.b()).a);
            case 2:
                e eVar = new e(((Number) aVar.b()).floatValue(), new I1.a(0.0f, 1.0f));
                J1.d[] dVarArr = s.a;
                t tVar = p.f156c;
                J1.d dVar = s.a[1];
                tVar.a((i) obj, eVar);
                return mVar;
            default:
                aVar.b();
                return mVar;
        }
    }
}
