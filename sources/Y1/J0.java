package Y1;

import J.C0132m;
import androidx.compose.foundation.layout.FillElement;
import java.util.List;
import p027k.C0366l;
import p045r.AbstractC0488k;
import p045r.C0479b;
import p045r.C0484g;

/* JADX INFO: loaded from: classes.dex */
public final class J0 implements E1.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.b f3405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E1.c f3406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E1.c f3407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ V1.H f3408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E1.c f3409l;

    public J0(androidx.compose.foundation.layout.b bVar, E1.c cVar, E1.c cVar2, V1.H h2, E1.c cVar3) {
        this.f3405h = bVar;
        this.f3406i = cVar;
        this.f3407j = cVar2;
        this.f3408k = h2;
        this.f3409l = cVar3;
    }

    @Override // E1.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        final int i2;
        List listA0;
        p050s1.f fVar = (p050s1.f) obj2;
        J.r rVar = (J.r) obj3;
        ((Number) obj4).intValue();
        F1.j.e((C0366l) obj, "$this$AnimatedContent");
        F1.j.e(fVar, "nav");
        EnumC0268w0 enumC0268w0 = (EnumC0268w0) fVar.f6499h;
        C0266v0 c0266v0 = (C0266v0) fVar.f6500i;
        if (enumC0268w0 == null) {
            i2 = 1;
        } else {
            i2 = c0266v0 == null ? 2 : 3;
        }
        if (i2 == 1) {
            listA0 = M0.f3428d;
        } else if (i2 != 2) {
            F1.j.b(c0266v0);
            listA0 = c0266v0.f3827c;
        } else {
            F1.j.b(enumC0268w0);
            float f2 = M0.a;
            int iOrdinal = enumC0268w0.ordinal();
            if (iOrdinal == 0) {
                listA0 = p053t1.m.a0(new C0266v0("manager", "sukisu install and launch", S1.a.F(new C0272y0("open manager", "jumps into sukisu once root is verified", EnumC0270x0.f3851h, null))), new C0266v0("system behavior", "what happens right after the run", S1.a.F(new C0272y0("keep screen on", "holds the display awake while rooting", EnumC0270x0.f3852i, null))));
            } else if (iOrdinal == 1) {
                listA0 = S1.a.F(new C0266v0("theme", "pick the palette for the whole app", S1.a.F(new C0272y0("theme", "applies instantly", EnumC0270x0.f3856m, null))));
            } else if (iOrdinal == 2) {
                listA0 = S1.a.F(new C0266v0("releases", "straight from the github releases", p053t1.m.a0(new C0272y0("check for updates", "looks up the newest release", EnumC0270x0.f3857n, null), new C0272y0("auto check on launch", "notifies when a newer release is out", EnumC0270x0.f3858o, null))));
            } else if (iOrdinal != 3) {
                listA0 = iOrdinal != 5 ? p053t1.m.a0(new C0266v0("info", "version and behavior", p053t1.m.a0(new C0272y0("version", "", EnumC0270x0.f3853j, null), new C0272y0("root type", "", EnumC0270x0.f3854k, null), new C0272y0("", "Tiramisu roots the headset at runtime - nothing is written to the system partition, and a reboot clears root.", EnumC0270x0.f3855l, null))), new C0266v0("credits", "the people behind it", S1.a.F(new C0272y0("credits", "", EnumC0270x0.p, null)))) : S1.a.F(new C0266v0("system shell", "custom systemux controls", S1.a.F(new C0272y0("system shell", "custom systemux", EnumC0270x0.f3859q, null))));
            } else {
                EnumC0270x0 enumC0270x0 = EnumC0270x0.f3860r;
                listA0 = S1.a.F(new C0266v0("headset settings", "opens the normal meta settings", p053t1.m.a0(new C0272y0("software update", "system and security updates", enumC0270x0, "android.settings.SYSTEM_UPDATE_SETTINGS"), new C0272y0("storage", "space and installed data", enumC0270x0, "android.settings.INTERNAL_STORAGE_SETTINGS"), new C0272y0("cloud backup", "backup and restore", enumC0270x0, "android.settings.BACKUP_SETTINGS"), new C0272y0("virtual keyboard", "input methods and keyboards", enumC0270x0, "android.settings.INPUT_METHOD_SETTINGS"), new C0272y0("time", "date, time and time zone", enumC0270x0, "android.settings.DATE_SETTINGS"), new C0272y0("language", "language and localization", enumC0270x0, "android.settings.LOCALE_SETTINGS"), new C0272y0("power", "battery and power saving", enumC0270x0, "android.settings.POWER_SETTINGS"), new C0272y0("about", "device and software information", enumC0270x0, "android.settings.DEVICE_INFO_SETTINGS"), new C0272y0("regulatory", "legal and regulatory information", enumC0270x0, "android.settings.REGULATORY_INFO_SETTINGS"))));
            }
        }
        androidx.compose.foundation.layout.b bVar = this.f3405h;
        int i3 = Float.compare(bVar.b(), (float) 540) < 0 ? 1 : 2;
        final V.o oVarD = androidx.compose.foundation.layout.d.d(androidx.compose.foundation.layout.d.a, i2 == 3 ? 116 : 100, 0.0f, 2);
        p051t.a aVar = new p051t.a(i3);
        C0479b c0479b = AbstractC0488k.a;
        float f3 = M0.a;
        C0484g c0484gG = AbstractC0488k.g(f3);
        C0484g c0484gG2 = AbstractC0488k.g(f3);
        float f4 = 16;
        p045r.J j2 = new p045r.J(f4, M0.f3426b, f4, M0.f3427c);
        FillElement fillElement = androidx.compose.foundation.layout.d.f4069c;
        rVar.U(215246586);
        boolean zG = rVar.g(bVar) | rVar.e(i2) | rVar.i(listA0) | rVar.e(i3) | rVar.g(oVarD) | rVar.g(this.f3406i) | rVar.g(this.f3407j) | rVar.g(this.f3408k) | rVar.g(this.f3409l);
        Object objK = rVar.K();
        if (zG || objK == C0132m.a) {
            final E1.c cVar = this.f3407j;
            final androidx.compose.foundation.layout.b bVar2 = this.f3405h;
            final E1.c cVar2 = this.f3406i;
            final V1.H h2 = this.f3408k;
            final E1.c cVar3 = this.f3409l;
            final List list = listA0;
            final int i4 = i3;
            objK = new E1.c() { // from class: Y1.C0
                @Override // E1.c
                public final Object k(Object obj5) {
                    p051t.f fVar2 = (p051t.f) obj5;
                    F1.j.e(fVar2, "$this$LazyVerticalGrid");
                    int i5 = i2;
                    List list2 = list;
                    int i6 = i4;
                    V.o oVar = oVarD;
                    if (i5 == 1) {
                        F1.j.c(list2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Triple<t1ramisu.app.ui.SettingsPage, kotlin.String, kotlin.String>>");
                        fVar2.Y(list2.size(), new G0(new V1.C(12), list2, 1), new H0(new D0(list2, i6, 0), list2, 1), new C.P(6, list2), new R.a(699646206, new F0(list2, oVar, cVar2, 1), true));
                    } else if (i5 != 2) {
                        F1.j.c(list2, "null cannot be cast to non-null type kotlin.collections.List<t1ramisu.app.ui.SettingsRowSpec>");
                        V1.C c2 = new V1.C(14);
                        D0 d2 = new D0(list2, i6, 2);
                        fVar2.Y(list2.size(), new G0(c2, list2, 0), new H0(d2, list2, 0), new C.P(5, list2), new R.a(699646206, new I0(list2, bVar2, oVar, h2, cVar3), true));
                    } else {
                        F1.j.c(list2, "null cannot be cast to non-null type kotlin.collections.List<t1ramisu.app.ui.SettingsGroup>");
                        fVar2.Y(list2.size(), new G0(new V1.C(13), list2, 2), new H0(new D0(list2, i6, 1), list2, 2), new C.P(7, list2), new R.a(699646206, new F0(list2, oVar, cVar, 0), true));
                    }
                    return p050s1.m.a;
                }
            };
            rVar.e0(objK);
        }
        rVar.r(false);
        S1.b.s(aVar, fillElement, null, j2, false, c0484gG2, c0484gG, null, false, (E1.c) objK, rVar, 1769520);
        return p050s1.m.a;
    }
}
