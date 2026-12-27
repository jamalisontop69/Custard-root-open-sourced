package R1;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class t implements p020h1.o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2716i;

    public /* synthetic */ t(String str, int i2) {
        this.f2715h = i2;
        this.f2716i = str;
    }

    @Override // p020h1.o
    public Object b() {
        return this;
    }

    @Override // p020h1.o
    public boolean d(CharSequence charSequence, int i2, int i3, p020h1.u uVar) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.f2716i)) {
            return true;
        }
        uVar.f4879c = (uVar.f4879c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f2715h) {
            case 0:
                return "<" + this.f2716i + '>';
            default:
                return super.toString();
        }
    }
}
