package p046r0;

import E1.c;
import F1.j;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: r0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0527z implements I {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f6333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f6334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f6336e;

    public /* synthetic */ C0527z(I i2, D d2, int i3, I i4, int i5) {
        this.a = i5;
        this.f6334c = d2;
        this.f6335d = i3;
        this.f6336e = i4;
        this.f6333b = i2;
    }

    @Override // p046r0.I
    public final Map a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6333b.a();
    }

    @Override // p046r0.I
    public final c b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6333b.b();
    }

    @Override // p046r0.I
    public final void c() {
        boolean z2;
        switch (this.a) {
            case 0:
                int i2 = this.f6335d;
                D d2 = this.f6334c;
                d2.f6255l = i2;
                this.f6336e.c();
                Set setEntrySet = d2.f6261s.entrySet();
                j.e(setEntrySet, "<this>");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    W w2 = (W) entry.getValue();
                    int iJ = d2.f6262t.j(key);
                    if (iJ < 0 || iJ >= d2.f6255l) {
                        w2.a();
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (Boolean.valueOf(z2).booleanValue()) {
                        it.remove();
                    }
                }
                break;
            default:
                D d3 = this.f6334c;
                d3.f6254k = this.f6335d;
                this.f6336e.c();
                d3.d(d3.f6254k);
                break;
        }
    }

    @Override // p046r0.I
    public final int d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6333b.d();
    }

    @Override // p046r0.I
    public final int e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6333b.e();
    }
}
