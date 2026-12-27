package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements p043p1.b {
    @Override // p043p1.b
    public final List a() {
        return p053t1.t.f6911h;
    }

    @Override // p043p1.b
    public final Object b(Context context) {
        F1.j.e(context, "context");
        p043p1.a aVarC = p043p1.a.c(context);
        F1.j.d(aVarC, "getInstance(context)");
        if (!aVarC.f6121b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!AbstractC0291q.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            F1.j.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0290p());
        }
        B b2 = B.f4234o;
        b2.getClass();
        b2.f4239l = new Handler();
        b2.f4240m.d(EnumC0288n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        F1.j.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new A(b2));
        return b2;
    }
}
