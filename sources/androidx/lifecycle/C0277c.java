package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0277c {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f4273b;

    public C0277c(int i2, Method method) {
        this.a = i2;
        this.f4273b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0277c)) {
            return false;
        }
        C0277c c0277c = (C0277c) obj;
        return this.a == c0277c.a && this.f4273b.getName().equals(c0277c.f4273b.getName());
    }

    public final int hashCode() {
        return this.f4273b.getName().hashCode() + (this.a * 31);
    }
}
