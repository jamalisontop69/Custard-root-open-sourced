package p037n0;

import java.util.ArrayList;
import java.util.List;
import p003b0.c;
import p053t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f5725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0425c f5727m;

    public s(long j2, long j3, long j4, boolean z2, float f2, long j5, long j6, boolean z3, boolean z4, int i2, long j7) {
        this.a = j2;
        this.f5716b = j3;
        this.f5717c = j4;
        this.f5718d = z2;
        this.f5719e = f2;
        this.f5720f = j5;
        this.f5721g = j6;
        this.f5722h = z3;
        this.f5723i = i2;
        this.f5724j = j7;
        this.f5726l = 0L;
        C0425c c0425c = new C0425c();
        c0425c.a = z4;
        c0425c.f5687b = z4;
        this.f5727m = c0425c;
    }

    public final void a() {
        C0425c c0425c = this.f5727m;
        c0425c.f5687b = true;
        c0425c.a = true;
    }

    public final boolean b() {
        C0425c c0425c = this.f5727m;
        return c0425c.f5687b || c0425c.a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) r.b(this.a));
        sb.append(", uptimeMillis=");
        sb.append(this.f5716b);
        sb.append(", position=");
        sb.append((Object) c.j(this.f5717c));
        sb.append(", pressed=");
        sb.append(this.f5718d);
        sb.append(", pressure=");
        sb.append(this.f5719e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f5720f);
        sb.append(", previousPosition=");
        sb.append((Object) c.j(this.f5721g));
        sb.append(", previousPressed=");
        sb.append(this.f5722h);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i2 = this.f5723i;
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
        sb.append(", historical=");
        Object obj = this.f5725k;
        if (obj == null) {
            obj = t.f6911h;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) c.j(this.f5724j));
        sb.append(')');
        return sb.toString();
    }

    public s(long j2, long j3, long j4, boolean z2, float f2, long j5, long j6, boolean z3, int i2, ArrayList arrayList, long j7, long j8) {
        this(j2, j3, j4, z2, f2, j5, j6, z3, false, i2, j7);
        this.f5725k = arrayList;
        this.f5726l = j8;
    }
}
