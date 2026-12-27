package U1;

import F1.k;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements E1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ d f3001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f3002k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(d dVar, c cVar, int i2) {
        super(1);
        this.f3000i = i2;
        this.f3001j = dVar;
        this.f3002k = cVar;
    }

    @Override // E1.c
    public final Object k(Object obj) {
        switch (this.f3000i) {
            case 0:
                this.f3001j.d(this.f3002k.f3004i);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f3006h;
                c cVar = this.f3002k;
                Object obj2 = cVar.f3004i;
                d dVar = this.f3001j;
                atomicReferenceFieldUpdater.set(dVar, obj2);
                dVar.d(cVar.f3004i);
                break;
        }
        return m.a;
    }
}
