package R0;

import A.I;
import C.C0034x;
import J.AbstractC0145t;
import J.InterfaceC0128k;
import M1.A;
import T.t;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.InterfaceC0293t;
import androidx.lifecycle.J;
import java.util.LinkedHashMap;
import konata.app.R;
import p037n0.v;
import p037n0.y;
import p052t0.D;
import p052t0.f0;
import p052t0.g0;
import p052t0.h0;
import p055u0.C0618u;
import p055u0.e1;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends ViewGroup implements InterfaceC0128k, g0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final H0.a f2636A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f2637B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final D f2638C;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p034m0.d f2639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f2640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0 f2641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public E1.a f2642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public E1.a f2644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E1.a f2645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public V.o f2646o;
    public E1.c p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public O0.b f2647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public E1.c f2648r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0293t f2649s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p041o1.f f2650t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final j f2651u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final j f2652v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E1.c f2653w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f2654x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2655y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2656z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AbstractC0145t abstractC0145t, int i2, p034m0.d dVar, View view, f0 f0Var) {
        super(context);
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        this.f2639h = dVar;
        this.f2640i = view;
        this.f2641j = f0Var;
        if (abstractC0145t != null) {
            LinkedHashMap linkedHashMap = e1.a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC0145t);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.f2642k = i.f2632l;
        this.f2644m = i.f2631k;
        this.f2645n = i.f2630j;
        this.f2646o = V.l.f3043b;
        this.f2647q = H1.a.a();
        s sVar = (s) this;
        this.f2651u = new j(sVar, i4);
        this.f2652v = new j(sVar, i5);
        this.f2654x = new int[2];
        this.f2655y = Integer.MIN_VALUE;
        this.f2656z = Integer.MIN_VALUE;
        this.f2636A = new H0.a(16, false);
        D d2 = new D(3, 0, false);
        d2.f6659q = this;
        V.o oVarA = A0.j.a(androidx.compose.ui.input.nestedscroll.a.a(dVar), true, b.f2610l);
        v vVar = new v();
        vVar.f5740b = new d(sVar, i4);
        y yVar = new y();
        y yVar2 = vVar.f5741c;
        if (yVar2 != null) {
            yVar2.f5744h = null;
        }
        vVar.f5741c = yVar;
        yVar.f5744h = vVar;
        setOnRequestDisallowInterceptTouchEvent$ui_release(yVar);
        V.o oVarD = androidx.compose.ui.layout.a.d(androidx.compose.ui.draw.a.a(oVarA.g(vVar), new f(sVar, d2, sVar)), new c(sVar, d2, i3));
        d2.Z(this.f2646o.g(oVarD));
        this.p = new C0034x(d2, 13, oVarD);
        d2.V(this.f2647q);
        this.f2648r = new I(d2, 8);
        d2.f6645K = new c(sVar, d2, i5);
        d2.f6646L = new d(sVar, i5);
        d2.Y(new e(sVar, d2));
        this.f2638C = d2;
    }

    public static final int e(k kVar, int i2, int i3, int i4) {
        kVar.getClass();
        if (i4 >= 0 || i2 == i3) {
            return View.MeasureSpec.makeMeasureSpec(K1.j.t(i4, i2, i3), 1073741824);
        }
        if (i4 != -2 || i3 == Integer.MAX_VALUE) {
            return (i4 != -1 || i3 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h0 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((C0618u) this.f2641j).getSnapshotObserver();
        }
        S1.b.Y("Expected AndroidViewHolder to be attached when observing reads.");
        throw null;
    }

    @Override // J.InterfaceC0128k
    public final void a() {
        View view = this.f2640i;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f2644m.b();
        }
    }

    @Override // J.InterfaceC0128k
    public final void b() {
        this.f2644m.b();
        removeAllViewsInLayout();
    }

    @Override // J.InterfaceC0128k
    public final void c() {
        this.f2645n.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f2654x;
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], getWidth() + i2, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final O0.b getDensity() {
        return this.f2647q;
    }

    public final View getInteropView() {
        return this.f2640i;
    }

    public final D getLayoutNode() {
        return this.f2638C;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f2640i.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final InterfaceC0293t getLifecycleOwner() {
        return this.f2649s;
    }

    public final V.o getModifier() {
        return this.f2646o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        this.f2636A.getClass();
        return 0;
    }

    public final E1.c getOnDensityChanged$ui_release() {
        return this.f2648r;
    }

    public final E1.c getOnModifierChanged$ui_release() {
        return this.p;
    }

    public final E1.c getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f2653w;
    }

    public final E1.a getRelease() {
        return this.f2645n;
    }

    public final E1.a getReset() {
        return this.f2644m;
    }

    public final p041o1.f getSavedStateRegistryOwner() {
        return this.f2650t;
    }

    public final E1.a getUpdate() {
        return this.f2642k;
    }

    public final View getView() {
        return this.f2640i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f2637B) {
            this.f2638C.z();
            return null;
        }
        this.f2640i.postOnAnimation(new a(this.f2652v, 0));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f2640i.isNestedScrollingEnabled();
    }

    @Override // p052t0.g0
    public final boolean k() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2651u.b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f2637B) {
            this.f2638C.z();
        } else {
            this.f2640i.postOnAnimation(new a(this.f2652v, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075 A[Catch: all -> 0x0095, LOOP:1: B:12:0x0035->B:22:0x0075, LOOP_END, TryCatch #0 {all -> 0x0095, blocks: (B:4:0x000e, B:6:0x0016, B:23:0x007a, B:27:0x0084, B:29:0x0087, B:34:0x0097, B:31:0x008c, B:9:0x0029, B:12:0x0035, B:14:0x004a, B:16:0x0056, B:18:0x0060, B:19:0x006d, B:22:0x0075, B:35:0x009b), top: B:40:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x007a A[EDGE_INSN: B:47:0x007a->B:23:0x007a BREAK  A[LOOP:1: B:12:0x0035->B:22:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i2;
        super.onDetachedFromWindow();
        t tVar = getSnapshotObserver().a;
        synchronized (tVar.f2919f) {
            try {
                L.d dVar = tVar.f2919f;
                int i3 = dVar.f2163j;
                int i4 = 0;
                int i5 = 0;
                while (i4 < i3) {
                    T.s sVar = (T.s) dVar.f2161h[i4];
                    p021i.v vVar = (p021i.v) sVar.f2908f.g(this);
                    if (vVar == null) {
                        i2 = i4;
                    } else {
                        Object[] objArr = vVar.f4950b;
                        int[] iArr = vVar.f4951c;
                        long[] jArr = vVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j2 = jArr[i6];
                                i2 = i4;
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8;
                                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        if ((j2 & 255) < 128) {
                                            int i10 = (i6 << 3) + i9;
                                            Object obj = objArr[i10];
                                            int i11 = iArr[i10];
                                            sVar.d(this, obj);
                                            i7 = 8;
                                        }
                                        j2 >>= i7;
                                    }
                                    if (i8 != i7) {
                                        break;
                                    }
                                    if (i6 != length) {
                                        break;
                                    }
                                    i6++;
                                    i4 = i2;
                                } else if (i6 != length) {
                                    break;
                                    break;
                                } else {
                                    i6++;
                                    i4 = i2;
                                }
                            }
                        } else {
                            i2 = i4;
                        }
                    }
                    if (!(sVar.f2908f.f4964e != 0)) {
                        i5++;
                    } else if (i5 > 0) {
                        Object[] objArr2 = dVar.f2161h;
                        objArr2[i2 - i5] = objArr2[i2];
                    }
                    i4 = i2 + 1;
                }
                int i12 = i3 - i5;
                p053t1.k.a0(dVar.f2161h, i12, i3);
                dVar.f2163j = i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.f2640i.layout(0, 0, i4 - i2, i5 - i3);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        View view = this.f2640i;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i2, i3);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f2655y = i2;
        this.f2656z = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.f2640i.isNestedScrollingEnabled()) {
            return false;
        }
        A.p(this.f2639h.c(), null, null, new g(z2, this, H1.a.d(f2 * (-1.0f), f3 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        if (!this.f2640i.isNestedScrollingEnabled()) {
            return false;
        }
        A.p(this.f2639h.c(), null, null, new h(this, H1.a.d(f2 * (-1.0f), f3 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        E1.c cVar = this.f2653w;
        if (cVar != null) {
            cVar.k(Boolean.valueOf(z2));
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public final void setDensity(O0.b bVar) {
        if (bVar != this.f2647q) {
            this.f2647q = bVar;
            E1.c cVar = this.f2648r;
            if (cVar != null) {
                cVar.k(bVar);
            }
        }
    }

    public final void setLifecycleOwner(InterfaceC0293t interfaceC0293t) {
        if (interfaceC0293t != this.f2649s) {
            this.f2649s = interfaceC0293t;
            J.i(this, interfaceC0293t);
        }
    }

    public final void setModifier(V.o oVar) {
        if (oVar != this.f2646o) {
            this.f2646o = oVar;
            E1.c cVar = this.p;
            if (cVar != null) {
                cVar.k(oVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(E1.c cVar) {
        this.f2648r = cVar;
    }

    public final void setOnModifierChanged$ui_release(E1.c cVar) {
        this.p = cVar;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(E1.c cVar) {
        this.f2653w = cVar;
    }

    public final void setRelease(E1.a aVar) {
        this.f2645n = aVar;
    }

    public final void setReset(E1.a aVar) {
        this.f2644m = aVar;
    }

    public final void setSavedStateRegistryOwner(p041o1.f fVar) {
        if (fVar != this.f2650t) {
            this.f2650t = fVar;
            S1.b.U(this, fVar);
        }
    }

    public final void setUpdate(E1.a aVar) {
        this.f2642k = aVar;
        this.f2643l = true;
        this.f2651u.b();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
