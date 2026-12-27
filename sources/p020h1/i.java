package p020h1;

import H0.a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p021i.C0352g;
import p023i1.b;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f4839j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile i f4840k;
    public final ReentrantReadWriteLock a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0352g f4841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f4842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f4843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f4844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f4845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f4848i;

    public i(s sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.f4842c = 3;
        h hVar = sVar.a;
        this.f4845f = hVar;
        int i2 = sVar.f4874b;
        this.f4847h = i2;
        this.f4848i = sVar.f4875c;
        this.f4843d = new Handler(Looper.getMainLooper());
        this.f4841b = new C0352g();
        this.f4846g = new a(18, false);
        e eVar = new e(this);
        this.f4844e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f4842c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.m(new d(eVar));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (f4839j) {
            try {
                iVar = f4840k;
                if (!(iVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static boolean c() {
        return f4840k != null;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.f4842c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f4847h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.f4842c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.f4842c = 0;
            this.a.writeLock().unlock();
            e eVar = this.f4844e;
            i iVar = eVar.a;
            try {
                iVar.f4845f.m(new d(eVar));
            } catch (Throwable th) {
                iVar.e(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.f4842c = 2;
            arrayList.addAll(this.f4841b);
            this.f4841b.clear();
            this.a.writeLock().unlock();
            this.f4843d.post(new g(arrayList, this.f4842c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.f4842c = 1;
            arrayList.addAll(this.f4841b);
            this.f4841b.clear();
            this.a.writeLock().unlock();
            this.f4843d.post(new g(arrayList, this.f4842c, null));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final void g(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        e eVar = this.f4844e;
        eVar.getClass();
        Bundle bundle = editorInfo.extras;
        b bVar = (b) eVar.f4836c.f3976i;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? bVar.f4982b.getInt(iA + bVar.a) : 0);
        Bundle bundle2 = editorInfo.extras;
        eVar.a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
