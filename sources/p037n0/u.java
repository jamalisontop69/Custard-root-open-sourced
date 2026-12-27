package p037n0;

import F1.j;
import java.util.ArrayList;
import java.util.List;
import p003b0.c;
import p030l.AbstractC0382j;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5739k;

    public u(long j2, long j3, long j4, long j5, boolean z2, float f2, int i2, boolean z3, ArrayList arrayList, long j6, long j7) {
        this.a = j2;
        this.f5730b = j3;
        this.f5731c = j4;
        this.f5732d = j5;
        this.f5733e = z2;
        this.f5734f = f2;
        this.f5735g = i2;
        this.f5736h = z3;
        this.f5737i = arrayList;
        this.f5738j = j6;
        this.f5739k = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return r.a(this.a, uVar.a) && this.f5730b == uVar.f5730b && c.b(this.f5731c, uVar.f5731c) && c.b(this.f5732d, uVar.f5732d) && this.f5733e == uVar.f5733e && Float.compare(this.f5734f, uVar.f5734f) == 0 && q.e(this.f5735g, uVar.f5735g) && this.f5736h == uVar.f5736h && j.a(this.f5737i, uVar.f5737i) && c.b(this.f5738j, uVar.f5738j) && c.b(this.f5739k, uVar.f5739k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f5739k) + B.j.b((this.f5737i.hashCode() + B.j.d(AbstractC0382j.a(this.f5735g, B.j.a(this.f5734f, B.j.d(B.j.b(B.j.b(B.j.b(Long.hashCode(this.a) * 31, 31, this.f5730b), 31, this.f5731c), 31, this.f5732d), 31, this.f5733e), 31), 31), 31, this.f5736h)) * 31, 31, this.f5738j);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) r.b(this.a));
        sb.append(", uptime=");
        sb.append(this.f5730b);
        sb.append(", positionOnScreen=");
        sb.append((Object) c.j(this.f5731c));
        sb.append(", position=");
        sb.append((Object) c.j(this.f5732d));
        sb.append(", down=");
        sb.append(this.f5733e);
        sb.append(", pressure=");
        sb.append(this.f5734f);
        sb.append(", type=");
        int i2 = this.f5735g;
        if (i2 == 1) {
            str = "Touch";
        } else if (i2 == 2) {
            str = "Mouse";
        } else if (i2 != 3) {
            str = i2 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", activeHover=");
        sb.append(this.f5736h);
        sb.append(", historical=");
        sb.append(this.f5737i);
        sb.append(", scrollDelta=");
        sb.append((Object) c.j(this.f5738j));
        sb.append(", originalEventPosition=");
        sb.append((Object) c.j(this.f5739k));
        sb.append(')');
        return sb.toString();
    }
}
