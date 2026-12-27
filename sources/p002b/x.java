package p002b;

import E1.a;
import E1.c;
import F1.j;
import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final x a = new x();

    public final OnBackInvokedCallback a(c cVar, c cVar2, a aVar, a aVar2) {
        j.e(cVar, "onBackStarted");
        j.e(cVar2, "onBackProgressed");
        j.e(aVar, "onBackInvoked");
        j.e(aVar2, "onBackCancelled");
        return new w(cVar, cVar2, aVar, aVar2);
    }
}
