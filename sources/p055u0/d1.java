package p055u0;

import O1.c;
import O1.g;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends ContentObserver {
    public final /* synthetic */ g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(c cVar, Handler handler) {
        super(handler);
        this.a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2, Uri uri) {
        this.a.y(m.a);
    }
}
