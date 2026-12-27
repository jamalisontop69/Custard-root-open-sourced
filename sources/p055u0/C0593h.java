package p055u0;

import C0.C0041e;
import C0.C0043g;
import C0.D;
import F1.j;
import H0.k;
import H0.l;
import N0.a;
import N0.n;
import O0.m;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;
import p003b0.c;
import p006c0.C0316s;
import p006c0.M;

/* JADX INFO: renamed from: u0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0593h implements InterfaceC0588e0 {
    public final ClipboardManager a;

    public C0593h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        j.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ab  */
    public final void a(C0043g c0043g) {
        boolean zIsEmpty = c0043g.a().isEmpty();
        CharSequence charSequence = c0043g.a;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            C0598j0 c0598j0 = new C0598j0();
            c0598j0.a = Parcel.obtain();
            List listA = c0043g.a();
            int size = listA.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0041e c0041e = (C0041e) listA.get(i2);
                D d2 = (D) c0041e.a;
                c0598j0.a.recycle();
                c0598j0.a = Parcel.obtain();
                long jA = d2.a.a();
                long j2 = C0316s.f4449g;
                if (!C0316s.c(jA, j2)) {
                    c0598j0.b((byte) 1);
                    c0598j0.a.writeLong(d2.a.a());
                }
                long j3 = m.f2392c;
                long j4 = d2.f488b;
                byte b2 = 2;
                if (!m.a(j4, j3)) {
                    c0598j0.b((byte) 2);
                    c0598j0.d(j4);
                }
                l lVar = d2.f489c;
                if (lVar != null) {
                    c0598j0.b((byte) 3);
                    c0598j0.a.writeInt(lVar.f1438h);
                }
                H0.j jVar = d2.f490d;
                if (jVar != null) {
                    c0598j0.b((byte) 4);
                    int i3 = jVar.a;
                    c0598j0.b((!H0.j.a(i3, 0) && H0.j.a(i3, 1)) ? (byte) 1 : (byte) 0);
                }
                k kVar = d2.f491e;
                if (kVar != null) {
                    c0598j0.b((byte) 5);
                    int i4 = kVar.a;
                    if (k.a(i4, 0)) {
                        b2 = 0;
                    } else if (k.a(i4, 1)) {
                        b2 = 1;
                    } else if (!k.a(i4, 2)) {
                        if (k.a(i4, 3)) {
                            b2 = 3;
                        } else {
                            b2 = 0;
                        }
                    }
                    c0598j0.b(b2);
                }
                String str = d2.f493g;
                if (str != null) {
                    c0598j0.b((byte) 6);
                    c0598j0.a.writeString(str);
                }
                long j5 = d2.f494h;
                if (!m.a(j5, j3)) {
                    c0598j0.b((byte) 7);
                    c0598j0.d(j5);
                }
                a aVar = d2.f495i;
                if (aVar != null) {
                    c0598j0.b((byte) 8);
                    c0598j0.c(aVar.a);
                }
                n nVar = d2.f496j;
                if (nVar != null) {
                    c0598j0.b((byte) 9);
                    c0598j0.c(nVar.a);
                    c0598j0.c(nVar.f2333b);
                }
                long j6 = d2.f498l;
                if (!C0316s.c(j6, j2)) {
                    c0598j0.b((byte) 10);
                    c0598j0.a.writeLong(j6);
                }
                N0.j jVar2 = d2.f499m;
                if (jVar2 != null) {
                    c0598j0.b((byte) 11);
                    c0598j0.a.writeInt(jVar2.a);
                }
                M m2 = d2.f500n;
                if (m2 != null) {
                    c0598j0.b((byte) 12);
                    c0598j0.a.writeLong(m2.a);
                    long j7 = m2.f4412b;
                    c0598j0.c(c.d(j7));
                    c0598j0.c(c.e(j7));
                    c0598j0.c(m2.f4413c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(c0598j0.a.marshall(), 0)), c0041e.f541b, c0041e.f542c, 33);
            }
            charSequence = spannableString;
        }
        this.a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
