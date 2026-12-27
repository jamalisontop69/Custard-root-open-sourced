package D0;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class s implements x {
    @Override // D0.x
    public StaticLayout a(y yVar) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(yVar.a, yVar.f645b, yVar.f646c, yVar.f647d, yVar.f648e);
        builderObtain.setTextDirection(yVar.f649f);
        builderObtain.setAlignment(yVar.f650g);
        builderObtain.setMaxLines(yVar.f651h);
        builderObtain.setEllipsize(yVar.f652i);
        builderObtain.setEllipsizedWidth(yVar.f653j);
        builderObtain.setLineSpacing(yVar.f655l, yVar.f654k);
        builderObtain.setIncludePad(yVar.f657n);
        builderObtain.setBreakStrategy(yVar.p);
        builderObtain.setHyphenationFrequency(yVar.f661s);
        builderObtain.setIndents(yVar.f662t, yVar.f663u);
        int i2 = Build.VERSION.SDK_INT;
        t.a(builderObtain, yVar.f656m);
        u.a(builderObtain, yVar.f658o);
        if (i2 >= 33) {
            v.b(builderObtain, yVar.f659q, yVar.f660r);
        }
        return builderObtain.build();
    }
}
