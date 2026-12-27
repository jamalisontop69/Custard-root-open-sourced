package p022i0;

import A.F;
import F1.j;
import O.m;
import W0.b;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final XmlPullParser a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4977b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f4978c;

    public a(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
        F f2 = new F(17, false);
        f2.f23i = new float[64];
        this.f4978c = f2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    public final m a(TypedArray typedArray, Resources.Theme theme, String str, int i2) {
        m mVar;
        if (b.a(this.a, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 < 28 || i3 > 31) {
                try {
                    mVar = m.d(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
                } catch (Exception e2) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                    mVar = null;
                }
                if (mVar == null) {
                    mVar = new m((Object) null, 0);
                }
            } else {
                mVar = new m((Object) null, typedValue.data);
            }
        } else {
            mVar = new m((Object) null, 0);
        }
        c(typedArray.getChangingConfigurations());
        return mVar;
    }

    public final float b(TypedArray typedArray, String str, int i2, float f2) {
        if (b.a(this.a, str)) {
            f2 = typedArray.getFloat(i2, f2);
        }
        c(typedArray.getChangingConfigurations());
        return f2;
    }

    public final void c(int i2) {
        this.f4977b = i2 | this.f4977b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.a, aVar.a) && this.f4977b == aVar.f4977b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4977b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.a);
        sb.append(", config=");
        return B.j.i(sb, this.f4977b, ')');
    }
}
