package p048s;

import J.C0114d;
import J.C0129k0;
import p054u.E;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0129k0 f6444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0129k0 f6445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E f6448f;

    public q(int i2, int i3, int i4) {
        this.a = i4;
        switch (i4) {
            case 1:
                this.f6444b = C0114d.L(i2);
                this.f6445c = C0114d.L(i3);
                this.f6448f = new E(i2, 90, 200);
                break;
            default:
                this.f6444b = C0114d.L(i2);
                this.f6445c = C0114d.L(i3);
                this.f6448f = new E(i2, 30, 100);
                break;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6444b.g();
    }

    public final int b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.f6445c.g();
    }

    public final void c(int i2, int i3) {
        switch (this.a) {
            case 0:
                if (i2 >= 0.0f) {
                    this.f6444b.h(i2);
                    this.f6448f.a(i2);
                    this.f6445c.h(i3);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i2 + ')').toString());
                }
            default:
                if (i2 >= 0.0f) {
                    this.f6444b.h(i2);
                    this.f6448f.a(i2);
                    this.f6445c.h(i3);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i2 + ')').toString());
                }
        }
    }
}
