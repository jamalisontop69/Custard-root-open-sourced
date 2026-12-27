package p038n1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5774d;

    public j(int i2, int i3, long j2, long j3) {
        this.a = i2;
        this.f5772b = i3;
        this.f5773c = j2;
        this.f5774d = j3;
    }

    public static j a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            j jVar = new j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return jVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.a);
            dataOutputStream.writeInt(this.f5772b);
            dataOutputStream.writeLong(this.f5773c);
            dataOutputStream.writeLong(this.f5774d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f5772b == jVar.f5772b && this.f5773c == jVar.f5773c && this.a == jVar.a && this.f5774d == jVar.f5774d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f5772b), Long.valueOf(this.f5773c), Integer.valueOf(this.a), Long.valueOf(this.f5774d));
    }
}
