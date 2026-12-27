package p020h1;

import S1.b;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class l extends b {
    public final /* synthetic */ b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f4854b;

    public l(b bVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = bVar;
        this.f4854b = threadPoolExecutor;
    }

    @Override // S1.b
    public final void N(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f4854b;
        try {
            this.a.N(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // S1.b
    public final void O(p001a1.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f4854b;
        try {
            this.a.O(bVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
