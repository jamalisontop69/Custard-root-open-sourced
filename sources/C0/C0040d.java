package C0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: C0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0040d implements Appendable {
    public final StringBuilder a = new StringBuilder(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f538b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f539c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f540d = new ArrayList();

    public C0040d(C0043g c0043g) {
        new ArrayList();
        b(c0043g);
    }

    public final void a(D d2, int i2, int i3) {
        this.f538b.add(new C0039c(i2, i3, d2));
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof C0043g) {
            b((C0043g) charSequence);
        } else {
            this.a.append(charSequence);
        }
        return this;
    }

    public final void b(C0043g c0043g) {
        StringBuilder sb = this.a;
        int length = sb.length();
        sb.append(c0043g.a);
        List list = c0043g.f544b;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0041e c0041e = (C0041e) list.get(i2);
                a((D) c0041e.a, c0041e.f541b + length, c0041e.f542c + length);
            }
        }
        List list2 = c0043g.f545c;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C0041e c0041e2 = (C0041e) list2.get(i3);
                this.f539c.add(new C0039c(c0041e2.f541b + length, c0041e2.f542c + length, (u) c0041e2.a));
            }
        }
        List list3 = c0043g.f546d;
        if (list3 != null) {
            int size3 = list3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                C0041e c0041e3 = (C0041e) list3.get(i4);
                this.f540d.add(new C0039c(c0041e3.a, c0041e3.f541b + length, c0041e3.f542c + length, c0041e3.f543d));
            }
        }
    }

    public final C0043g c() {
        StringBuilder sb = this.a;
        String string = sb.toString();
        ArrayList arrayList = this.f538b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(((C0039c) arrayList.get(i2)).a(sb.length()));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        ArrayList arrayList3 = this.f539c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i3 = 0; i3 < size2; i3++) {
            arrayList4.add(((C0039c) arrayList3.get(i3)).a(sb.length()));
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        ArrayList arrayList5 = this.f540d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i4 = 0; i4 < size3; i4++) {
            arrayList6.add(((C0039c) arrayList5.get(i4)).a(sb.length()));
        }
        return new C0043g(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        ?? arrayList;
        ?? arrayList2;
        boolean z2 = charSequence instanceof C0043g;
        StringBuilder sb = this.a;
        if (z2) {
            C0043g c0043g = (C0043g) charSequence;
            int length = sb.length();
            sb.append((CharSequence) c0043g.a, i2, i3);
            List listB = AbstractC0044h.b(c0043g, i2, i3);
            if (listB != null) {
                int size = listB.size();
                for (int i4 = 0; i4 < size; i4++) {
                    C0041e c0041e = (C0041e) listB.get(i4);
                    a((D) c0041e.a, c0041e.f541b + length, c0041e.f542c + length);
                }
            }
            ?? r2 = 0;
            r2 = 0;
            String str = c0043g.a;
            if (i2 == i3 || (arrayList = c0043g.f545c) == 0) {
                arrayList = 0;
            } else if (i2 != 0 || i3 < str.length()) {
                ArrayList arrayList3 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    Object obj = arrayList.get(i5);
                    C0041e c0041e2 = (C0041e) obj;
                    if (AbstractC0044h.c(i2, i3, c0041e2.f541b, c0041e2.f542c)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList(arrayList3.size());
                int size3 = arrayList3.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    C0041e c0041e3 = (C0041e) arrayList3.get(i6);
                    arrayList.add(new C0041e(K1.j.t(c0041e3.f541b, i2, i3) - i2, K1.j.t(c0041e3.f542c, i2, i3) - i2, c0041e3.a));
                }
            }
            if (arrayList != 0) {
                int size4 = arrayList.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    C0041e c0041e4 = (C0041e) arrayList.get(i7);
                    this.f539c.add(new C0039c(c0041e4.f541b + length, c0041e4.f542c + length, (u) c0041e4.a));
                }
            }
            if (i2 != i3 && (arrayList2 = c0043g.f546d) != 0) {
                if (i2 != 0 || i3 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                    int size5 = arrayList2.size();
                    for (int i8 = 0; i8 < size5; i8++) {
                        Object obj2 = arrayList2.get(i8);
                        C0041e c0041e5 = (C0041e) obj2;
                        if (AbstractC0044h.c(i2, i3, c0041e5.f541b, c0041e5.f542c)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList4.size());
                    int size6 = arrayList4.size();
                    for (int i9 = 0; i9 < size6; i9++) {
                        C0041e c0041e6 = (C0041e) arrayList4.get(i9);
                        arrayList2.add(new C0041e(c0041e6.a, K1.j.t(c0041e6.f541b, i2, i3) - i2, K1.j.t(c0041e6.f542c, i2, i3) - i2, c0041e6.f543d));
                    }
                }
                r2 = arrayList2;
            }
            if (r2 != 0) {
                int size7 = r2.size();
                for (int i10 = 0; i10 < size7; i10++) {
                    C0041e c0041e7 = (C0041e) r2.get(i10);
                    this.f540d.add(new C0039c(c0041e7.a, c0041e7.f541b + length, c0041e7.f542c + length, c0041e7.f543d));
                }
            }
        } else {
            sb.append(charSequence, i2, i3);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c2) {
        this.a.append(c2);
        return this;
    }
}
