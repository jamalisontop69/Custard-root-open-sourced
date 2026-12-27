package A0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f129j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k() {
        super(1);
        this.f128i = 4;
        this.f129j = "Tiramisu";
    }

    @Override // E1.c
    public final Object k(Object obj) {
        p050s1.m mVar = p050s1.m.a;
        String str = this.f129j;
        switch (this.f128i) {
            case 0:
                J1.d[] dVarArr = s.a;
                ((i) obj).c(p.a, S1.a.F(str));
                break;
            case 1:
                J1.d[] dVarArr2 = s.a;
                t tVar = p.f157d;
                J1.d dVar = s.a[2];
                tVar.a((i) obj, str);
                break;
            case 2:
                i iVar = (i) obj;
                J1.d[] dVarArr3 = s.a;
                iVar.c(p.a, S1.a.F(str));
                s.d(iVar, 5);
                break;
            case 3:
                J1.d[] dVarArr4 = s.a;
                ((i) obj).c(p.D, str);
                break;
            default:
                i iVar2 = (i) obj;
                J1.d[] dVarArr5 = s.a;
                iVar2.c(p.a, S1.a.F(str));
                s.d(iVar2, 5);
                break;
        }
        return mVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, int i2) {
        super(1);
        this.f128i = i2;
        this.f129j = str;
    }
}
