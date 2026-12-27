package A;

import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final H a = new H();

    public final void a(EditorInfo editorInfo, J0.b bVar) {
        if (F1.j.a(bVar, J0.b.f2046j)) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(p053t1.n.d0(bVar));
        Iterator it = bVar.f2047h.iterator();
        while (it.hasNext()) {
            arrayList.add(((J0.a) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
