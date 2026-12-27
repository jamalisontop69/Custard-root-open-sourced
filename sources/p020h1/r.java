package p020h1;

import F.t;
import H0.a;
import O.m;
import S0.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p001a1.b;
import p001a1.c;

/* JADX INFO: loaded from: classes.dex */
public final class r implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f4865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f4867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f4868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f4869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Executor f4870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ThreadPoolExecutor f4871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public S1.b f4872o;

    public r(Context context, b bVar) {
        a aVar = s.f4873d;
        this.f4868k = new Object();
        h.q(context, "Context cannot be null");
        this.f4865h = context.getApplicationContext();
        this.f4866i = bVar;
        this.f4867j = aVar;
    }

    public final void a() {
        synchronized (this.f4868k) {
            try {
                this.f4872o = null;
                Handler handler = this.f4869l;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f4869l = null;
                ThreadPoolExecutor threadPoolExecutor = this.f4871n;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f4870m = null;
                this.f4871n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f4868k) {
            try {
                if (this.f4872o == null) {
                    return;
                }
                if (this.f4870m == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f4871n = threadPoolExecutor;
                    this.f4870m = threadPoolExecutor;
                }
                this.f4870m.execute(new t(this, 9));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final c c() {
        try {
            a aVar = this.f4867j;
            Context context = this.f4865h;
            b bVar = this.f4866i;
            aVar.getClass();
            m mVarA = p001a1.a.a(context, bVar);
            int i2 = mVarA.a;
            if (i2 != 0) {
                throw new RuntimeException("fetchFonts failed (" + i2 + ")");
            }
            c[] cVarArr = (c[]) mVarA.f2368b;
            if (cVarArr == null || cVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return cVarArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }

    @Override // p020h1.h
    public final void m(S1.b bVar) {
        synchronized (this.f4868k) {
            this.f4872o = bVar;
        }
        b();
    }
}
