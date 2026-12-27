package p038n1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f5750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5752f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f5753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f5754h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        this.a = executor;
        this.f5748b = eVar;
        this.f5751e = str;
        this.f5750d = file;
        int i2 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i2 <= 34) {
            switch (i2) {
                case 29:
                case 30:
                    bArr = f.f5766e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = f.f5765d;
                    break;
            }
        }
        this.f5749c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5748b.j();
            }
            return null;
        }
    }

    public final void b(final int i2, final Serializable serializable) {
        this.a.execute(new Runnable() { // from class: n1.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f5745h.f5748b.f(i2, (Serializable) serializable);
            }
        });
    }
}
