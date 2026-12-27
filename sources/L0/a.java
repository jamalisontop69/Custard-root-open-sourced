package L0;

import J0.b;
import K0.f;
import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p053t1.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    public final Object a(b bVar) {
        ArrayList arrayList = new ArrayList(n.d0(bVar));
        Iterator it = bVar.f2047h.iterator();
        while (it.hasNext()) {
            arrayList.add(((J0.a) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(f fVar, b bVar) {
        ArrayList arrayList = new ArrayList(n.d0(bVar));
        Iterator it = bVar.f2047h.iterator();
        while (it.hasNext()) {
            arrayList.add(((J0.a) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        fVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
