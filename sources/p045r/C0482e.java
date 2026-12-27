package p045r;

import O0.b;
import O0.k;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0482e implements InterfaceC0483f, InterfaceC0485h {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6202b;

    public C0482e(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.f6202b = 0;
                break;
            case 2:
                this.f6202b = 0;
                break;
            case 3:
                this.f6202b = 0;
                break;
            default:
                this.f6202b = 0;
                break;
        }
    }

    @Override // p045r.InterfaceC0483f, p045r.InterfaceC0485h
    public final float a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f6202b;
    }

    @Override // p045r.InterfaceC0485h
    public final void b(b bVar, int i2, int[] iArr, int[] iArr2) {
        switch (this.a) {
            case 0:
                AbstractC0488k.a(i2, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0488k.d(i2, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0488k.e(i2, iArr, iArr2, false);
                break;
            default:
                AbstractC0488k.f(i2, iArr, iArr2, false);
                break;
        }
    }

    @Override // p045r.InterfaceC0483f
    public final void c(b bVar, int i2, int[] iArr, k kVar, int[] iArr2) {
        switch (this.a) {
            case 0:
                if (kVar != k.f2388h) {
                    AbstractC0488k.a(i2, iArr, iArr2, true);
                } else {
                    AbstractC0488k.a(i2, iArr, iArr2, false);
                }
                break;
            case 1:
                if (kVar != k.f2388h) {
                    AbstractC0488k.d(i2, iArr, iArr2, true);
                } else {
                    AbstractC0488k.d(i2, iArr, iArr2, false);
                }
                break;
            case 2:
                if (kVar != k.f2388h) {
                    AbstractC0488k.e(i2, iArr, iArr2, true);
                } else {
                    AbstractC0488k.e(i2, iArr, iArr2, false);
                }
                break;
            default:
                if (kVar != k.f2388h) {
                    AbstractC0488k.f(i2, iArr, iArr2, true);
                } else {
                    AbstractC0488k.f(i2, iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
