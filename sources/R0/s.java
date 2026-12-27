package R0;

import J.C0136o;
import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import p052t0.f0;
import p055u0.AbstractC0579a;

/* JADX INFO: loaded from: classes.dex */
public final class s extends k {
    public final View D;
    public final p034m0.d E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public S.j f2680F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public E1.c f2681G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public E1.c f2682H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public E1.c f2683I;

    public s(Context context, E1.c cVar, C0136o c0136o, S.k kVar, int i2, f0 f0Var) {
        View view = (View) cVar.k(context);
        p034m0.d dVar = new p034m0.d();
        super(context, c0136o, i2, dVar, view, f0Var);
        this.D = view;
        this.E = dVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i2);
        Object objB = kVar != null ? kVar.b(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objB instanceof SparseArray ? (SparseArray) objB : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (kVar != null) {
            setSavableRegistryEntry(kVar.a(strValueOf, new r(this, 0)));
        }
        b bVar = b.f2611m;
        this.f2681G = bVar;
        this.f2682H = bVar;
        this.f2683I = bVar;
    }

    public static final void f(s sVar) {
        sVar.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(S.j jVar) {
        S.j jVar2 = this.f2680F;
        if (jVar2 != null) {
            ((I0.n) jVar2).q();
        }
        this.f2680F = jVar;
    }

    public final p034m0.d getDispatcher() {
        return this.E;
    }

    public final E1.c getReleaseBlock() {
        return this.f2683I;
    }

    public final E1.c getResetBlock() {
        return this.f2682H;
    }

    public /* bridge */ /* synthetic */ AbstractC0579a getSubCompositionView() {
        return null;
    }

    public final E1.c getUpdateBlock() {
        return this.f2681G;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(E1.c cVar) {
        this.f2683I = cVar;
        setRelease(new r(this, 1));
    }

    public final void setResetBlock(E1.c cVar) {
        this.f2682H = cVar;
        setReset(new r(this, 2));
    }

    public final void setUpdateBlock(E1.c cVar) {
        this.f2681G = cVar;
        setUpdate(new r(this, 3));
    }
}
