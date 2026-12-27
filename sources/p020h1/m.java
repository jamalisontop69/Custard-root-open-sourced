package p020h1;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (i.c()) {
                i.a().d();
            }
        } finally {
            Trace.endSection();
        }
    }
}
