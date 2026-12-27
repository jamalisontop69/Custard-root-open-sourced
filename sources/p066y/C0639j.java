package p066y;

import E1.e;
import F1.k;
import J.r;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: renamed from: y.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0639j extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f7698i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0639j(int i2) {
        super(2);
        this.f7698i = i2;
    }

    @Override // E1.e
    public final Object i(Object obj, Object obj2) {
        int i2;
        r rVar = (r) obj;
        ((Number) obj2).intValue();
        rVar.U(-1451087197);
        int i3 = this.f7698i;
        if (i3 == 0) {
            throw null;
        }
        rVar.l(AndroidCompositionLocals_androidKt.a);
        Resources resources = ((Context) rVar.l(AndroidCompositionLocals_androidKt.f4208b)).getResources();
        if (i3 == 1) {
            i2 = R.string.cut;
        } else if (i3 == 2) {
            i2 = R.string.copy;
        } else if (i3 == 3) {
            i2 = R.string.paste;
        } else {
            if (i3 != 4) {
                throw null;
            }
            i2 = R.string.selectAll;
        }
        String string = resources.getString(i2);
        rVar.r(false);
        return string;
    }
}
