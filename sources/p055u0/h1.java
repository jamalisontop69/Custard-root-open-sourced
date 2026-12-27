package p055u0;

import E1.e;
import F1.k;
import G1.a;
import J.C0114d;
import J.C0132m;
import J.J0;
import J.L0;
import J.Z;
import J.r;
import R.f;
import U.b;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Set;
import konata.app.R;
import p050s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i1 f7258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f7259k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(i1 i1Var, e eVar, int i2) {
        super(2);
        this.f7257i = i2;
        this.f7258j = i1Var;
        this.f7259k = eVar;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        switch (this.f7257i) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.A()) {
                    rVar.P();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.f7258j.f7278h, this.f7259k, rVar, 0);
                }
                break;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.A()) {
                    rVar2.P();
                } else {
                    i1 i1Var = this.f7258j;
                    Object tag = i1Var.f7278h.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof a) || (tag instanceof G1.e)) ? (Set) tag : null;
                    C0618u c0618u = i1Var.f7278h;
                    if (set == null) {
                        Object parent = c0618u.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof a) && !(tag2 instanceof G1.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(rVar2.f1966c);
                        rVar2.p = true;
                        rVar2.f1952B = true;
                        rVar2.f1966c.b();
                        rVar2.f1955G.b();
                        L0 l2 = rVar2.f1956H;
                        J0 j2 = l2.a;
                        l2.f1828e = j2.p;
                        l2.f1829f = j2.f1821q;
                    }
                    boolean zI = rVar2.i(i1Var);
                    Object objK = rVar2.K();
                    Z z2 = C0132m.a;
                    if (zI || objK == z2) {
                        objK = new f1(i1Var, null);
                        rVar2.e0(objK);
                    }
                    C0114d.e((e) objK, rVar2, c0618u);
                    boolean zI2 = rVar2.i(i1Var);
                    Object objK2 = rVar2.K();
                    if (zI2 || objK2 == z2) {
                        objK2 = new g1(i1Var, null);
                        rVar2.e0(objK2);
                    }
                    C0114d.e((e) objK2, rVar2, c0618u);
                    C0114d.a(b.a.a(set), f.b(-1193460702, new h1(i1Var, this.f7259k, 0), rVar2), rVar2, 56);
                }
                break;
        }
        return m.a;
    }
}
