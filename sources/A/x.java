package A;

/* JADX INFO: loaded from: classes.dex */
public final class x implements I0.i {
    public final /* synthetic */ I0.i[] a;

    public x(I0.i[] iVarArr) {
        this.a = iVarArr;
    }

    @Override // I0.i
    public final void a(I0.j jVar) {
        for (I0.i iVar : this.a) {
            iVar.a(jVar);
        }
    }
}
