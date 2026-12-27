package p037n0;

import F1.j;

/* JADX INFO: renamed from: n0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0423a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5685b;

    public C0423a(int i2) {
        this.f5685b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0423a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.c(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f5685b == ((C0423a) obj).f5685b;
    }

    public final int hashCode() {
        return this.f5685b;
    }

    public final String toString() {
        return B.j.i(new StringBuilder("AndroidPointerIcon(type="), this.f5685b, ')');
    }
}
