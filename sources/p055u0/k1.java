package p055u0;

import J.AbstractC0145t;
import J.C0151w;
import M1.A;
import O1.c;
import O1.j;
import R.a;
import T.n;
import android.view.View;
import android.view.ViewGroup;
import konata.app.R;
import p052t0.r0;
import p053t1.C0554a;
import p053t1.l;
import p062w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    public static final i1 a(AbstractC0579a abstractC0579a, AbstractC0145t abstractC0145t, a aVar) {
        C0618u c0618u;
        C0151w c0151w;
        i1 i1Var;
        if (AbstractC0612q0.a.compareAndSet(false, true)) {
            c cVarA = j.a(1, 6, null);
            A.p(A.a((i) Y.f7195t.getValue()), null, null, new C0610p0(cVarA, null), 3);
            C0554a c0554a = new C0554a(cVarA, 6);
            synchronized (n.f2890b) {
                n.f2896h = l.r0(n.f2896h, c0554a);
            }
            n.a();
        }
        if (abstractC0579a.getChildCount() > 0) {
            View childAt = abstractC0579a.getChildAt(0);
            if (childAt instanceof C0618u) {
                c0618u = (C0618u) childAt;
            }
            if (c0618u == null) {
                c0618u = new C0618u(abstractC0579a.getContext(), abstractC0145t.h());
                abstractC0579a.addView(c0618u.getView(), a);
            }
            c0151w = new C0151w(abstractC0145t, new r0(c0618u.getRoot()));
            Object tag = c0618u.getView().getTag(R.id.wrapped_composition_tag);
            i1Var = tag instanceof i1 ? (i1) tag : null;
            if (i1Var == null) {
                i1Var = new i1(c0618u, c0151w);
                c0618u.getView().setTag(R.id.wrapped_composition_tag, i1Var);
            }
            i1Var.e(aVar);
            if (!F1.j.a(c0618u.getCoroutineContext(), abstractC0145t.h())) {
                c0618u.setCoroutineContext(abstractC0145t.h());
            }
            return i1Var;
        }
        abstractC0579a.removeAllViews();
        c0618u = null;
        if (c0618u == null) {
            c0618u = new C0618u(abstractC0579a.getContext(), abstractC0145t.h());
            abstractC0579a.addView(c0618u.getView(), a);
        }
        c0151w = new C0151w(abstractC0145t, new r0(c0618u.getRoot()));
        Object tag2 = c0618u.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof i1) {
        }
        if (i1Var == null) {
            i1Var = new i1(c0618u, c0151w);
            c0618u.getView().setTag(R.id.wrapped_composition_tag, i1Var);
        }
        i1Var.e(aVar);
        if (!F1.j.a(c0618u.getCoroutineContext(), abstractC0145t.h())) {
            c0618u.setCoroutineContext(abstractC0145t.h());
        }
        return i1Var;
    }
}
