package androidx.emoji2.text;

import A.F;
import android.content.Context;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.v;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p020h1.i;
import p020h1.j;
import p020h1.s;
import p043p1.a;
import p043p1.b;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // p043p1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p043p1.b
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object objB;
        s sVar = new s(new F(context));
        sVar.f4874b = 1;
        if (i.f4840k == null) {
            synchronized (i.f4839j) {
                try {
                    if (i.f4840k == null) {
                        i.f4840k = new i(sVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f6120e) {
            try {
                objB = aVarC.a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        v vVarC = ((InterfaceC0293t) objB).c();
        vVarC.a(new j(this, vVarC));
    }
}
