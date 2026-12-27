package p048s;

import L.d;
import p054u.I;

/* JADX INFO: renamed from: s.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0528a {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6350d;

    public C0528a(int i2, int i3) {
        switch (i3) {
            case 1:
                this.a = i2;
                this.f6348b = -1;
                this.f6350d = new d(new I[16]);
                break;
            default:
                this.a = i2;
                this.f6348b = -1;
                break;
        }
    }
}
