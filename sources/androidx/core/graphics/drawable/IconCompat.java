package androidx.core.graphics.drawable;

import Y0.a;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f4224k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4225b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4233j;
    public int a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f4226c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f4227d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4228e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4229f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4230g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f4231h = f4224k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4232i = null;

    public final String toString() {
        String str;
        int iA;
        if (this.a == -1) {
            return String.valueOf(this.f4225b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f4225b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f4225b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f4233j);
                sb.append(" id=");
                int i2 = this.a;
                if (i2 == -1) {
                    iA = a.a(this.f4225b);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iA = this.f4228e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iA)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f4228e);
                if (this.f4229f != 0) {
                    sb.append(" off=");
                    sb.append(this.f4229f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f4225b);
                break;
        }
        if (this.f4230g != null) {
            sb.append(" tint=");
            sb.append(this.f4230g);
        }
        if (this.f4231h != f4224k) {
            sb.append(" mode=");
            sb.append(this.f4231h);
        }
        sb.append(")");
        return sb.toString();
    }
}
