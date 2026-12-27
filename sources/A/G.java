package A;

import C.Y;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p055u0.M0;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final class G {
    public final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f24b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f27e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Y f28f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M0 f29g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f34l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C f35m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E1.c f25c = C0001b.f55k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E1.c f26d = C0001b.f56l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public I0.z f30h = new I0.z("", C0.J.f523b, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I0.m f31i = I0.m.f1698g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f32j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p050s1.d f33k = S1.b.J(new y(this, 1));

    public G(View view, C0004e c0004e, z zVar) {
        this.a = view;
        this.f24b = zVar;
        this.f35m = new C(c0004e, zVar);
    }

    public final J a(EditorInfo editorInfo) {
        int i2;
        int i3;
        I0.z zVar = this.f30h;
        String str = zVar.a.a;
        I0.m mVar = this.f31i;
        int i4 = mVar.f1702e;
        boolean zA = I0.l.a(i4, 1);
        boolean z2 = mVar.a;
        if (zA) {
            i2 = z2 ? 6 : 0;
        } else if (I0.l.a(i4, 0)) {
            i2 = 1;
        } else if (I0.l.a(i4, 2)) {
            i2 = 2;
        } else if (I0.l.a(i4, 6)) {
            i2 = 5;
        } else if (I0.l.a(i4, 5)) {
            i2 = 7;
        } else if (I0.l.a(i4, 3)) {
            i2 = 3;
        } else if (I0.l.a(i4, 4)) {
            i2 = 4;
        } else {
            if (!I0.l.a(i4, 7)) {
                throw new IllegalStateException("invalid ImeAction".toString());
            }
        }
        editorInfo.imeOptions = i2;
        H.a.a(editorInfo, mVar.f1703f);
        int i5 = mVar.f1701d;
        if (I0.p.a(i5, 1)) {
            i3 = 1;
        } else if (I0.p.a(i5, 2)) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i3 = 1;
        } else if (I0.p.a(i5, 3)) {
            i3 = 2;
        } else if (I0.p.a(i5, 4)) {
            i3 = 3;
        } else if (I0.p.a(i5, 5)) {
            i3 = 17;
        } else if (I0.p.a(i5, 6)) {
            i3 = 33;
        } else if (I0.p.a(i5, 7)) {
            i3 = 129;
        } else if (I0.p.a(i5, 8)) {
            i3 = 18;
        } else {
            if (!I0.p.a(i5, 9)) {
                throw new IllegalStateException("Invalid Keyboard Type".toString());
            }
            i3 = 8194;
        }
        editorInfo.inputType = i3;
        if (!z2 && (i3 & 1) == 1) {
            editorInfo.inputType = i3 | 131072;
            if (I0.l.a(mVar.f1702e, 1)) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((editorInfo.inputType & 1) == 1) {
            int i6 = mVar.f1699b;
            if (I0.o.a(i6, 1)) {
                editorInfo.inputType |= 4096;
            } else if (I0.o.a(i6, 2)) {
                editorInfo.inputType |= 8192;
            } else if (I0.o.a(i6, 3)) {
                editorInfo.inputType |= 16384;
            }
            if (mVar.f1700c) {
                editorInfo.inputType |= 32768;
            }
        }
        int i7 = C0.J.f524c;
        long j2 = zVar.f1717b;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        S1.a.L(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (!p069z.d.a || I0.p.a(i5, 7) || I0.p.a(i5, 8)) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        } else {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            s.a.a(editorInfo);
        }
        D d2 = E.a;
        if (p020h1.i.c()) {
            p020h1.i.a().g(editorInfo);
        }
        J j3 = new J(this.f30h, new F(this, 0), this.f31i.f1700c, this.f27e, this.f28f, this.f29g);
        this.f32j.add(new WeakReference(j3));
        return j3;
    }
}
