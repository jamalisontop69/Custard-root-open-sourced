package p067y0;

import F1.j;
import android.content.res.Resources;
import konata.app.R;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Resources.Theme a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7852b = R.drawable.ic_tiramisu_logo;

    public b(Resources.Theme theme) {
        this.a = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.a(this.a, bVar.a) && this.f7852b == bVar.f7852b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7852b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.a);
        sb.append(", id=");
        return B.j.i(sb, this.f7852b, ')');
    }
}
