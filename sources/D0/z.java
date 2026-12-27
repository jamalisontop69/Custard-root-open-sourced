package D0;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static final Layout.Alignment a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f664b;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (F1.j.a(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (F1.j.a(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        a = alignment;
        f664b = alignment2;
    }
}
