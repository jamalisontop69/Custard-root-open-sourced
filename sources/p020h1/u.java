package p020h1;

import java.nio.ByteBuffer;
import p001a1.b;
import p023i1.a;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f4877d = new ThreadLocal();
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f4879c = 0;

    public u(b bVar, int i2) {
        this.f4878b = bVar;
        this.a = i2;
    }

    public final int a(int i2) {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarC.f4982b;
        int i3 = iA + aVarC.a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final int b() {
        a aVarC = c();
        int iA = aVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i2 = iA + aVarC.a;
        return aVarC.f4982b.getInt(aVarC.f4982b.getInt(i2) + i2);
    }

    public final a c() {
        ThreadLocal threadLocal = f4877d;
        a aVar = (a) threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        p023i1.b bVar = (p023i1.b) this.f4878b.f3976i;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i2 = iA + bVar.a;
            int i3 = (this.a * 4) + bVar.f4982b.getInt(i2) + i2 + 4;
            int i4 = bVar.f4982b.getInt(i3) + i3;
            ByteBuffer byteBuffer = bVar.f4982b;
            aVar.f4982b = byteBuffer;
            if (byteBuffer != null) {
                aVar.a = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                aVar.f4983c = i5;
                aVar.f4984d = aVar.f4982b.getShort(i5);
            } else {
                aVar.a = 0;
                aVar.f4983c = 0;
                aVar.f4984d = 0;
            }
        }
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        a aVarC = c();
        int iA = aVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarC.f4982b.getInt(iA + aVarC.a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i2 = 0; i2 < iB; i2++) {
            sb.append(Integer.toHexString(a(i2)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
