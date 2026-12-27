package p005c;

import E1.c;
import F1.k;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k implements E1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f4378k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i2, Object obj, boolean z2) {
        super(0);
        this.f4376i = i2;
        this.f4378k = obj;
        this.f4377j = z2;
    }

    @Override // E1.a
    public final Object b() {
        switch (this.f4376i) {
            case 0:
                boolean z2 = this.f4377j;
                c cVar = (c) this.f4378k;
                cVar.a = z2;
                E1.a aVar = cVar.f4347c;
                if (aVar != null) {
                    aVar.b();
                }
                break;
            case 1:
                if (this.f4377j) {
                    ((E1.a) this.f4378k).b();
                }
                break;
            default:
                ((c) this.f4378k).k(Boolean.valueOf(!this.f4377j));
                break;
        }
        return m.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(E1.a aVar, boolean z2) {
        super(0);
        this.f4376i = 1;
        this.f4377j = z2;
        this.f4378k = aVar;
    }
}
