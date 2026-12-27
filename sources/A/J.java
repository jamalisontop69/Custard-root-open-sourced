package A;

import C.Y;
import I0.C0100a;
import I0.C0106g;
import I0.C0107h;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import p055u0.M0;
import p066y.T;

/* JADX INFO: loaded from: classes.dex */
public final class J implements InputConnection {
    public final F a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f39c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f40d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0 f41e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I0.z f43g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f44h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f45i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f46j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f47k = true;

    public J(I0.z zVar, F f2, boolean z2, T t2, Y y2, M0 m2) {
        this.a = f2;
        this.f38b = z2;
        this.f39c = t2;
        this.f40d = y2;
        this.f41e = m2;
        this.f43g = zVar;
    }

    public final void a(I0.i iVar) {
        this.f42f++;
        try {
            this.f46j.add(iVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i2 = this.f42f - 1;
        this.f42f = i2;
        if (i2 == 0) {
            ArrayList arrayList = this.f46j;
            if (!arrayList.isEmpty()) {
                ((G) this.a.f23i).f25c.k(p053t1.l.x0(arrayList));
                arrayList.clear();
            }
        }
        return this.f42f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        this.f42f++;
        return true;
    }

    public final void c(int i2) {
        sendKeyEvent(new KeyEvent(0, i2));
        sendKeyEvent(new KeyEvent(1, i2));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i2) {
        boolean z2 = this.f47k;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f46j.clear();
        this.f42f = 0;
        this.f47k = false;
        G g2 = (G) this.a.f23i;
        int size = g2.f32j.size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList arrayList = g2.f32j;
            if (F1.j.a(((WeakReference) arrayList.get(i2)).get(), this)) {
                arrayList.remove(i2);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z2 = this.f47k;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i2, Bundle bundle) {
        boolean z2 = this.f47k;
        if (z2) {
            return false;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z2 = this.f47k;
        return z2 ? this.f38b : z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i2) {
        boolean z2 = this.f47k;
        if (z2) {
            a(new C0100a(String.valueOf(charSequence), i2));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i2, int i3) {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        a(new C0106g(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i2, int i3) {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        a(new C0107h(i2, i3));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        a(new I0.k());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i2) {
        I0.z zVar = this.f43g;
        return TextUtils.getCapsMode(zVar.a.a, C0.J.e(zVar.f1717b), i2);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
        boolean z2 = (i2 & 1) != 0;
        this.f45i = z2;
        if (z2) {
            this.f44h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return p031l0.c.i(this.f43g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i2) {
        if (C0.J.b(this.f43g.f1717b)) {
            return null;
        }
        return H1.a.B(this.f43g).a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i2, int i3) {
        return H1.a.D(this.f43g, i2).a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i2, int i3) {
        return H1.a.E(this.f43g, i2).a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i2) {
        boolean z2 = this.f47k;
        if (z2) {
            z2 = false;
            switch (i2) {
                case R.id.selectAll:
                    a(new I0.y(0, this.f43g.a.a.length()));
                    break;
                case R.id.cut:
                    c(277);
                    break;
                case R.id.copy:
                    c(278);
                    break;
                case R.id.paste:
                    c(279);
                    break;
            }
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i2) {
        int i3;
        boolean z2 = this.f47k;
        if (z2) {
            z2 = true;
            if (i2 != 0) {
                switch (i2) {
                    case 2:
                        i3 = 2;
                        break;
                    case 3:
                        i3 = 3;
                        break;
                    case 4:
                        i3 = 4;
                        break;
                    case 5:
                        i3 = 6;
                        break;
                    case 6:
                        i3 = 7;
                        break;
                    case 7:
                        i3 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i2);
                        i3 = 1;
                        break;
                }
            } else {
                i3 = 1;
            }
            ((G) this.a.f23i).f26d.k(new I0.l(i3));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            C0009j.a.a(this.f39c, this.f40d, handwritingGesture, this.f41e, executor, intConsumer, new I(this, 0));
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z2 = this.f47k;
        if (z2) {
            return true;
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return C0009j.a.b(this.f39c, this.f40d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z2) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        C c2;
        boolean z5 = this.f47k;
        if (!z5) {
            return z5;
        }
        boolean z6 = false;
        boolean z7 = (i2 & 1) != 0;
        boolean z8 = (i2 & 2) != 0;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            z3 = (i2 & 16) != 0;
            z4 = (i2 & 8) != 0;
            boolean z9 = (i2 & 4) != 0;
            if (i3 >= 34 && (i2 & 32) != 0) {
                z6 = true;
            }
            if (z3 || z4 || z9 || z6) {
                z2 = z6;
                z6 = z9;
            } else {
                if (i3 >= 34) {
                    z2 = true;
                    z6 = true;
                } else {
                    z2 = z6;
                    z6 = true;
                }
                z3 = z6;
            }
            c2 = ((G) this.a.f23i).f35m;
            synchronized (c2.f8c) {
                try {
                    c2.f11f = z3;
                    c2.f12g = z4;
                    c2.f13h = z6;
                    c2.f14i = z2;
                    if (z7) {
                        c2.f10e = true;
                        if (c2.f15j != null) {
                            c2.a();
                        }
                    }
                    c2.f9d = z8;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z2 = false;
        z3 = true;
        z4 = z3;
        c2 = ((G) this.a.f23i).f35m;
        synchronized (c2.f8c) {
            c2.f11f = z3;
            c2.f12g = z4;
            c2.f13h = z6;
            c2.f14i = z2;
            if (z7) {
                c2.f10e = true;
                if (c2.f15j != null) {
                    c2.a();
                }
            }
            c2.f9d = z8;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        ((BaseInputConnection) ((G) this.a.f23i).f33k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i2, int i3) {
        boolean z2 = this.f47k;
        if (z2) {
            a(new I0.w(i2, i3));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i2) {
        boolean z2 = this.f47k;
        if (z2) {
            a(new I0.x(String.valueOf(charSequence), i2));
        }
        return z2;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i2, int i3) {
        boolean z2 = this.f47k;
        if (!z2) {
            return z2;
        }
        a(new I0.y(i2, i3));
        return true;
    }
}
