package A;

/* JADX INFO: renamed from: A.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0004e extends F1.h implements E1.c {
    public final /* synthetic */ B p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0004e(B b2) {
        super(1, F1.i.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.p = b2;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        float[] fArr = ((p006c0.B) obj).a;
        p046r0.r rVar = (p046r0.r) this.p.f6x.getValue();
        if (rVar != null) {
            if (!rVar.M()) {
                rVar = null;
            }
            if (rVar != null) {
                rVar.O(fArr);
            }
        }
        return p050s1.m.a;
    }
}
