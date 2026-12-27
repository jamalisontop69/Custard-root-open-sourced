package p053t1;

import F1.j;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static int d0(Iterable iterable) {
        j.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
