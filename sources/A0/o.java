package A0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends F1.k implements E1.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o f138j = new o(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f139k = new o(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final o f140l = new o(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final o f141m = new o(2, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final o f142n = new o(2, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o f143o = new o(2, 5);
    public static final o p = new o(2, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o f144q = new o(2, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o f145r = new o(2, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final o f146s = new o(2, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final o f147t = new o(2, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f148u = new o(2, 11);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f149i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i2, int i3) {
        super(i2);
        this.f149i = i3;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        String str;
        p050s1.c cVar;
        switch (this.f149i) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListX0 = p053t1.l.x0(list);
                arrayListX0.addAll(list2);
                return arrayListX0;
            case 1:
                return (p050s1.m) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 5:
                f fVar = (f) obj;
                int i2 = ((f) obj2).a;
                return fVar;
            case 6:
                return (String) obj;
            case 7:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListX1 = p053t1.l.x0(list3);
                arrayListX1.addAll(list4);
                return arrayListX1;
            case 8:
                Float f2 = (Float) obj;
                ((Number) obj2).floatValue();
                return f2;
            case 9:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 10:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.a) == null) {
                    str = aVar2.a;
                }
                if (aVar == null || (cVar = aVar.f90b) == null) {
                    cVar = aVar2.f90b;
                }
                return new a(str, cVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
