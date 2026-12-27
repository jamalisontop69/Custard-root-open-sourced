package p000a0;

import E1.a;
import F1.h;
import L.d;
import S1.b;
import V.n;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import p002b.A;
import p021i.B;
import p050s1.m;
import p052t0.AbstractC0534f;
import p052t0.AbstractC0541m;
import p055u0.C0618u;
import p055u0.M;
import p064x0.f;
import p064x0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e extends h implements a {
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i2, Object obj, Class cls, String str, String str2, int i3, int i4) {
        super(i2, i3, cls, obj, str, str2);
        this.p = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // E1.a
    public final Object b() {
        s sVar;
        m mVar;
        B b2;
        B b3;
        f fVar;
        int i2;
        Object[] objArr;
        long[] jArr;
        s sVar2;
        int i3;
        Object[] objArr2;
        long[] jArr2;
        s sVar3;
        d dVar;
        f fVar2;
        Object[] objArr3;
        long[] jArr3;
        int i4;
        s sVar4;
        m mVar2;
        long[] jArr4;
        int i5;
        d dVar2;
        long[] jArr5;
        s sVar5;
        m mVar3;
        s sVar6 = s.f3968j;
        m mVar4 = m.a;
        Object obj = this.f790i;
        switch (this.p) {
            case 0:
                f fVar3 = (f) obj;
                B b4 = fVar3.f3939e;
                Object[] objArr4 = b4.f4886b;
                long[] jArr6 = b4.a;
                int length = jArr6.length - 2;
                char c2 = 7;
                B b5 = fVar3.f3937c;
                int i6 = 8;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j2 = jArr6[i7];
                        if ((((~j2) << c2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8 - ((~(i7 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j2 & 255) < 128) {
                                    n nVar = (n) ((n) objArr4[(i7 << 3) + i9]);
                                    n nVarF = nVar.f3044h;
                                    if (nVarF.f3055t) {
                                        d dVar3 = null;
                                        while (nVarF != null) {
                                            d dVar4 = dVar3;
                                            if (nVarF instanceof t) {
                                                b5.a((t) nVarF);
                                            } else {
                                                if ((nVarF.f3046j & 1024) != 0 && (nVarF instanceof AbstractC0541m)) {
                                                    n nVar2 = ((AbstractC0541m) nVarF).f6854v;
                                                    jArr5 = jArr6;
                                                    int i10 = 0;
                                                    while (nVar2 != null) {
                                                        m mVar5 = mVar4;
                                                        if ((nVar2.f3046j & 1024) != 0) {
                                                            i10++;
                                                            if (i10 == 1) {
                                                                sVar6 = sVar6;
                                                                nVarF = nVar2;
                                                            } else {
                                                                d dVar5 = dVar4 == null ? new d(new n[16]) : dVar4;
                                                                if (nVarF != null) {
                                                                    dVar5.b(nVarF);
                                                                    nVarF = null;
                                                                }
                                                                dVar5.b(nVar2);
                                                                dVar4 = dVar5;
                                                                i10 = i10;
                                                            }
                                                        } else {
                                                            sVar6 = sVar6;
                                                        }
                                                        nVar2 = nVar2.f3049m;
                                                        mVar4 = mVar5;
                                                        sVar6 = sVar6;
                                                    }
                                                    sVar5 = sVar6;
                                                    mVar3 = mVar4;
                                                    if (i10 == 1) {
                                                        dVar3 = dVar4;
                                                    }
                                                    jArr6 = jArr5;
                                                    mVar4 = mVar3;
                                                    sVar6 = sVar5;
                                                }
                                                dVar3 = dVar4;
                                                nVarF = AbstractC0534f.f(dVar3);
                                                jArr6 = jArr5;
                                                mVar4 = mVar3;
                                                sVar6 = sVar5;
                                            }
                                            sVar5 = sVar6;
                                            mVar3 = mVar4;
                                            jArr5 = jArr6;
                                            dVar3 = dVar4;
                                            nVarF = AbstractC0534f.f(dVar3);
                                            jArr6 = jArr5;
                                            mVar4 = mVar3;
                                            sVar6 = sVar5;
                                        }
                                        sVar4 = sVar6;
                                        mVar2 = mVar4;
                                        jArr4 = jArr6;
                                        n nVar3 = nVar.f3044h;
                                        if (!nVar3.f3055t) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        d dVar6 = new d(new n[16]);
                                        n nVar4 = nVar3.f3049m;
                                        if (nVar4 == null) {
                                            AbstractC0534f.b(dVar6, nVar3);
                                        } else {
                                            dVar6.b(nVar4);
                                        }
                                        while (dVar6.l()) {
                                            n nVarF2 = (n) dVar6.n(dVar6.f2163j - 1);
                                            if ((nVarF2.f3047k & 1024) == 0) {
                                                AbstractC0534f.b(dVar6, nVarF2);
                                            } else {
                                                while (nVarF2 != null) {
                                                    if ((nVarF2.f3046j & 1024) != 0) {
                                                        d dVar7 = null;
                                                        while (nVarF2 != null) {
                                                            if (nVarF2 instanceof t) {
                                                                b5.a((t) nVarF2);
                                                            } else {
                                                                if ((nVarF2.f3046j & 1024) != 0 && (nVarF2 instanceof AbstractC0541m)) {
                                                                    n nVar5 = ((AbstractC0541m) nVarF2).f6854v;
                                                                    int i11 = 0;
                                                                    while (nVar5 != null) {
                                                                        if ((nVar5.f3046j & 1024) != 0) {
                                                                            i11++;
                                                                            if (i11 == 1) {
                                                                                dVar6 = dVar6;
                                                                                nVarF2 = nVar5;
                                                                            } else {
                                                                                if (dVar7 == null) {
                                                                                    dVar7 = new d(new n[16]);
                                                                                }
                                                                                if (nVarF2 != null) {
                                                                                    dVar7.b(nVarF2);
                                                                                    nVarF2 = null;
                                                                                }
                                                                                dVar7.b(nVar5);
                                                                            }
                                                                        } else {
                                                                            dVar6 = dVar6;
                                                                        }
                                                                        nVar5 = nVar5.f3049m;
                                                                        dVar6 = dVar6;
                                                                    }
                                                                    dVar2 = dVar6;
                                                                    if (i11 == 1) {
                                                                    }
                                                                    dVar6 = dVar2;
                                                                }
                                                                nVarF2 = AbstractC0534f.f(dVar7);
                                                                dVar6 = dVar2;
                                                            }
                                                            dVar2 = dVar6;
                                                            nVarF2 = AbstractC0534f.f(dVar7);
                                                            dVar6 = dVar2;
                                                        }
                                                    }
                                                    nVarF2 = nVarF2.f3049m;
                                                    dVar6 = dVar6;
                                                }
                                            }
                                        }
                                    } else {
                                        sVar4 = sVar6;
                                        mVar2 = mVar4;
                                        jArr4 = jArr6;
                                    }
                                    i5 = 8;
                                } else {
                                    sVar4 = sVar6;
                                    mVar2 = mVar4;
                                    jArr4 = jArr6;
                                    i5 = i6;
                                }
                                j2 >>= i5;
                                i9++;
                                i6 = i5;
                                objArr4 = objArr4;
                                jArr6 = jArr4;
                                mVar4 = mVar2;
                                sVar6 = sVar4;
                                break;
                            }
                            sVar = sVar6;
                            mVar = mVar4;
                            objArr3 = objArr4;
                            jArr3 = jArr6;
                            i4 = 1;
                            if (i8 == i6) {
                            }
                        } else {
                            sVar = sVar6;
                            mVar = mVar4;
                            objArr3 = objArr4;
                            jArr3 = jArr6;
                            i4 = 1;
                        }
                        if (i7 != length) {
                            i7 += i4;
                            objArr4 = objArr3;
                            jArr6 = jArr3;
                            mVar4 = mVar;
                            sVar6 = sVar;
                            c2 = 7;
                            i6 = 8;
                        }
                    }
                } else {
                    sVar = sVar6;
                    mVar = mVar4;
                }
                b4.b();
                B b6 = fVar3.f3938d;
                Object[] objArr5 = b6.f4886b;
                long[] jArr7 = b6.a;
                int length2 = jArr7.length - 2;
                B b7 = fVar3.f3940f;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j3 = jArr7[i12];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            int i14 = 0;
                            while (i14 < i13) {
                                if ((j3 & 255) < 128) {
                                    c cVar = (c) objArr5[(i12 << 3) + i14];
                                    n nVar6 = (n) cVar;
                                    objArr2 = objArr5;
                                    n nVarF3 = nVar6.f3044h;
                                    jArr2 = jArr7;
                                    if (nVarF3.f3055t) {
                                        s sVar7 = sVar;
                                        boolean z2 = false;
                                        boolean z3 = true;
                                        t tVar = null;
                                        d dVar8 = null;
                                        while (nVarF3 != null) {
                                            s sVar8 = sVar7;
                                            if (nVarF3 instanceof t) {
                                                t tVar2 = (t) nVarF3;
                                                if (tVar != null) {
                                                    z2 = true;
                                                }
                                                if (b5.c(tVar2)) {
                                                    b7.a(tVar2);
                                                    z3 = false;
                                                }
                                                tVar = tVar2;
                                            } else {
                                                if ((nVarF3.f3046j & 1024) != 0 && (nVarF3 instanceof AbstractC0541m)) {
                                                    n nVar7 = ((AbstractC0541m) nVarF3).f6854v;
                                                    b4 = b4;
                                                    int i15 = 0;
                                                    while (nVar7 != null) {
                                                        f fVar4 = fVar3;
                                                        if ((nVar7.f3046j & 1024) != 0) {
                                                            i15++;
                                                            if (i15 == 1) {
                                                                b6 = b6;
                                                                nVarF3 = nVar7;
                                                            } else {
                                                                d dVar9 = dVar8 == null ? new d(new n[16]) : dVar8;
                                                                if (nVarF3 != null) {
                                                                    dVar9.b(nVarF3);
                                                                    nVarF3 = null;
                                                                }
                                                                dVar9.b(nVar7);
                                                                dVar8 = dVar9;
                                                                i15 = i15;
                                                            }
                                                        } else {
                                                            b6 = b6;
                                                        }
                                                        nVar7 = nVar7.f3049m;
                                                        fVar3 = fVar4;
                                                        b6 = b6;
                                                    }
                                                    b6 = b6;
                                                    fVar2 = fVar3;
                                                    if (i15 != 1) {
                                                        nVarF3 = AbstractC0534f.f(dVar8);
                                                    }
                                                }
                                                sVar7 = sVar8;
                                                b4 = b4;
                                                fVar3 = fVar2;
                                                b6 = b6;
                                            }
                                            fVar2 = fVar3;
                                            nVarF3 = AbstractC0534f.f(dVar8);
                                            sVar7 = sVar8;
                                            b4 = b4;
                                            fVar3 = fVar2;
                                            b6 = b6;
                                        }
                                        b4 = b4;
                                        b6 = b6;
                                        fVar3 = fVar3;
                                        sVar3 = sVar7;
                                        n nVar8 = nVar6.f3044h;
                                        if (!nVar8.f3055t) {
                                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                                        }
                                        d dVar10 = new d(new n[16]);
                                        n nVar9 = nVar8.f3049m;
                                        if (nVar9 == null) {
                                            AbstractC0534f.b(dVar10, nVar8);
                                        } else {
                                            dVar10.b(nVar9);
                                        }
                                        while (dVar10.l()) {
                                            n nVarF4 = (n) dVar10.n(dVar10.f2163j - 1);
                                            if ((nVarF4.f3047k & 1024) == 0) {
                                                AbstractC0534f.b(dVar10, nVarF4);
                                            } else {
                                                while (true) {
                                                    if (nVarF4 != null) {
                                                        if ((nVarF4.f3046j & 1024) != 0) {
                                                            d dVar11 = null;
                                                            while (nVarF4 != null) {
                                                                if (nVarF4 instanceof t) {
                                                                    t tVar3 = (t) nVarF4;
                                                                    if (tVar != null) {
                                                                        z2 = true;
                                                                    }
                                                                    if (b5.c(tVar3)) {
                                                                        b7.a(tVar3);
                                                                        z3 = false;
                                                                    }
                                                                    tVar = tVar3;
                                                                } else {
                                                                    if ((nVarF4.f3046j & 1024) != 0 && (nVarF4 instanceof AbstractC0541m)) {
                                                                        n nVar10 = ((AbstractC0541m) nVarF4).f6854v;
                                                                        int i16 = 0;
                                                                        while (nVar10 != null) {
                                                                            if ((nVar10.f3046j & 1024) != 0) {
                                                                                i16++;
                                                                                if (i16 == 1) {
                                                                                    nVarF4 = nVar10;
                                                                                } else {
                                                                                    if (dVar11 == null) {
                                                                                        dVar11 = new d(new n[16]);
                                                                                    }
                                                                                    if (nVarF4 != null) {
                                                                                        dVar11.b(nVarF4);
                                                                                        nVarF4 = null;
                                                                                    }
                                                                                    dVar11.b(nVar10);
                                                                                }
                                                                                nVar10 = nVar10.f3049m;
                                                                                dVar10 = dVar10;
                                                                            }
                                                                            nVar10 = nVar10.f3049m;
                                                                            dVar10 = dVar10;
                                                                        }
                                                                        dVar = dVar10;
                                                                        if (i16 == 1) {
                                                                        }
                                                                        dVar10 = dVar;
                                                                    }
                                                                    nVarF4 = AbstractC0534f.f(dVar11);
                                                                    dVar10 = dVar;
                                                                }
                                                                dVar = dVar10;
                                                                nVarF4 = AbstractC0534f.f(dVar11);
                                                                dVar10 = dVar;
                                                            }
                                                        } else {
                                                            nVarF4 = nVarF4.f3049m;
                                                            dVar10 = dVar10;
                                                        }
                                                    }
                                                }
                                            }
                                            dVar10 = dVar10;
                                        }
                                        if (z3) {
                                            cVar.V(z2 ? d.o(cVar) : tVar != null ? tVar.J0() : sVar3);
                                        }
                                    } else {
                                        s sVar9 = sVar;
                                        cVar.V(sVar9);
                                        sVar3 = sVar9;
                                    }
                                    j3 >>= 8;
                                    i14++;
                                    objArr5 = objArr2;
                                    jArr7 = jArr2;
                                    sVar = sVar3;
                                    b4 = b4;
                                    fVar3 = fVar3;
                                    b6 = b6;
                                } else {
                                    objArr2 = objArr5;
                                    jArr2 = jArr7;
                                    sVar3 = sVar;
                                }
                                j3 >>= 8;
                                i14++;
                                objArr5 = objArr2;
                                jArr7 = jArr2;
                                sVar = sVar3;
                                b4 = b4;
                                fVar3 = fVar3;
                                b6 = b6;
                            }
                            b2 = b4;
                            b3 = b6;
                            objArr = objArr5;
                            fVar = fVar3;
                            jArr = jArr7;
                            sVar2 = sVar;
                            i3 = 1;
                            if (i13 == 8) {
                            }
                        } else {
                            b2 = b4;
                            b3 = b6;
                            objArr = objArr5;
                            fVar = fVar3;
                            jArr = jArr7;
                            sVar2 = sVar;
                            i3 = 1;
                        }
                        if (i12 != length2) {
                            i12 += i3;
                            objArr5 = objArr;
                            jArr7 = jArr;
                            sVar = sVar2;
                            b4 = b2;
                            fVar3 = fVar;
                            b6 = b3;
                        }
                    }
                } else {
                    b2 = b4;
                    b3 = b6;
                    fVar = fVar3;
                }
                b3.b();
                Object[] objArr6 = b5.f4886b;
                long[] jArr8 = b5.a;
                int length3 = jArr8.length - 2;
                if (length3 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j4 = jArr8[i17];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i18 = 8 - ((~(i17 - length3)) >>> 31);
                            for (int i19 = 0; i19 < i18; i19++) {
                                if ((j4 & 255) < 128) {
                                    t tVar4 = (t) objArr6[(i17 << 3) + i19];
                                    if (tVar4.f3055t) {
                                        s sVarJ0 = tVar4.J0();
                                        tVar4.M0();
                                        if (sVarJ0 != tVar4.J0() || b7.c(tVar4)) {
                                            d.A(tVar4);
                                        }
                                    }
                                }
                                j4 >>= 8;
                            }
                            i2 = 1;
                            if (i18 == 8) {
                            }
                        } else {
                            i2 = 1;
                        }
                        if (i17 != length3) {
                            i17 += i2;
                        }
                    }
                }
                b5.b();
                b7.b();
                fVar.f3936b.b();
                if (!b2.g()) {
                    b.Y("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!b3.g()) {
                    b.Y("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (b5.g()) {
                    return mVar;
                }
                b.Y("Unprocessed FocusTarget nodes");
                throw null;
            case 1:
                androidx.compose.ui.focus.b bVar = (androidx.compose.ui.focus.b) obj;
                if (bVar.f4172f.J0() == sVar6) {
                    bVar.f4169c.b();
                }
                return mVar4;
            case 2:
                ((A) obj).e();
                return mVar4;
            case 3:
                ((A) obj).e();
                return mVar4;
            case 4:
                View view = (View) obj;
                int i20 = M.f7126e;
                if (Build.VERSION.SDK_INT >= 30) {
                    g.a(view, 1);
                }
                ContentCaptureSession contentCaptureSessionA = f.a(view);
                if (contentCaptureSessionA == null) {
                    return null;
                }
                return new p064x0.d(contentCaptureSessionA, view);
            case 5:
                C0618u c0618u = (C0618u) obj;
                if (c0618u.isFocused() || c0618u.hasFocus()) {
                    c0618u.clearFocus();
                }
                return mVar4;
            default:
                return ((C0618u) obj).x();
        }
    }
}
