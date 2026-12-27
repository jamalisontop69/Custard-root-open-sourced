package C;

import J.InterfaceC0119f0;
import androidx.compose.foundation.MagnifierElement;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends F1.k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O0.b f379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0119f0 f380k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(O0.b bVar, InterfaceC0119f0 interfaceC0119f0, int i2) {
        super(1);
        this.f378i = i2;
        this.f379j = bVar;
        this.f380k = interfaceC0119f0;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        InterfaceC0119f0 interfaceC0119f0 = this.f380k;
        O0.b bVar = this.f379j;
        switch (this.f378i) {
            case 0:
                long j2 = ((O0.g) obj).a;
                interfaceC0119f0.setValue(new O0.j(K1.j.d(bVar.q(Float.intBitsToFloat((int) (j2 >> 32))), bVar.q(Float.intBitsToFloat((int) (j2 & 4294967295L))))));
                return p050s1.m.a;
            default:
                A0.r rVar = new A0.r((E1.a) obj, 1);
                e0 e0Var = new e0(bVar, interfaceC0119f0, 0);
                A0.t tVar = p033m.Z.a;
                return new MagnifierElement(rVar, null, e0Var, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, p033m.e0.f5480k);
        }
    }
}
