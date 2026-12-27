package p054u;

import java.util.Comparator;
import p056u1.c;

/* JADX INFO: renamed from: u.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0574u implements Comparator {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f7036b;

    public /* synthetic */ C0574u(A a, int i2) {
        this.a = i2;
        this.f7036b = a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object key = ((C) obj).getKey();
                A a = this.f7036b;
                return c.c(Integer.valueOf(a.c(key)), Integer.valueOf(a.c(((C) obj2).getKey())));
            case 1:
                Object key2 = ((C) obj).getKey();
                A a2 = this.f7036b;
                return c.c(Integer.valueOf(a2.c(key2)), Integer.valueOf(a2.c(((C) obj2).getKey())));
            case 2:
                Object key3 = ((C) obj2).getKey();
                A a3 = this.f7036b;
                return c.c(Integer.valueOf(a3.c(key3)), Integer.valueOf(a3.c(((C) obj).getKey())));
            default:
                Object key4 = ((C) obj2).getKey();
                A a4 = this.f7036b;
                return c.c(Integer.valueOf(a4.c(key4)), Integer.valueOf(a4.c(((C) obj).getKey())));
        }
    }
}
