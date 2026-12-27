package O;

import A.z;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;
import p030l.B;
import p030l.L;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2368b;

    public /* synthetic */ m(int i2, Object obj) {
        this.a = i2;
        this.f2368b = obj;
    }

    public static m d(Resources resources, int i2, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        int i3;
        int color;
        float f2;
        float f3;
        Object radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        int i4;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i2);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new m(obj, W0.c.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = U0.a.f2998b;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f4 = !W0.b.a(xml, "startX") ? 0.0f : typedArrayObtainAttributes.getFloat(8, 0.0f);
        float f5 = !W0.b.a(xml, "startY") ? 0.0f : typedArrayObtainAttributes.getFloat(9, 0.0f);
        float f6 = !W0.b.a(xml, "endX") ? 0.0f : typedArrayObtainAttributes.getFloat(10, 0.0f);
        float f7 = !W0.b.a(xml, "endY") ? 0.0f : typedArrayObtainAttributes.getFloat(11, 0.0f);
        float f8 = !W0.b.a(xml, "centerX") ? 0.0f : typedArrayObtainAttributes.getFloat(3, 0.0f);
        float f9 = !W0.b.a(xml, "centerY") ? 0.0f : typedArrayObtainAttributes.getFloat(4, 0.0f);
        int i5 = !W0.b.a(xml, "type") ? 0 : typedArrayObtainAttributes.getInt(2, 0);
        int color2 = !W0.b.a(xml, "startColor") ? 0 : typedArrayObtainAttributes.getColor(0, 0);
        boolean zA = W0.b.a(xml, "centerColor");
        int color3 = !W0.b.a(xml, "centerColor") ? 0 : typedArrayObtainAttributes.getColor(7, 0);
        if (W0.b.a(xml, "endColor")) {
            i3 = 0;
            color = typedArrayObtainAttributes.getColor(1, 0);
        } else {
            i3 = 0;
            color = 0;
        }
        if (W0.b.a(xml, "tileMode")) {
            i3 = typedArrayObtainAttributes.getInt(6, i3);
        }
        float f10 = !W0.b.a(xml, "gradientRadius") ? 0.0f : typedArrayObtainAttributes.getFloat(5, 0.0f);
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        float f11 = f10;
        ArrayList arrayList = new ArrayList(20);
        float f12 = f8;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f2 = f7;
            if (next2 == 1) {
                f3 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f3 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = U0.a.f2999c;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i4 = 0;
                } else {
                    i4 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i4);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f13 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f13));
            }
            f7 = f2;
            f6 = f3;
        }
        z zVar = arrayList2.size() > 0 ? new z(arrayList2, arrayList) : null;
        if (zVar == null) {
            zVar = zA ? new z(color2, color3, color) : new z(color2, color);
        }
        if (i5 == 1) {
            float f14 = f9;
            if (f11 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i3 != 1) {
                tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f12, f14, f11, (int[]) zVar.f88i, (float[]) zVar.f89j, tileMode);
        } else if (i5 != 2) {
            if (i3 != 1) {
                tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            radialGradient = new LinearGradient(f4, f5, f3, f2, (int[]) zVar.f88i, (float[]) zVar.f89j, tileMode2);
        } else {
            radialGradient = new SweepGradient(f12, f9, (int[]) zVar.f88i, (float[]) zVar.f89j);
        }
        return new m(radialGradient, 0);
    }

    public void a(long j2) {
        if (c(j2)) {
            return;
        }
        int i2 = this.a;
        long[] jArr = (long[]) this.f2368b;
        if (i2 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i2 + 1, jArr.length * 2));
            F1.j.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f2368b = jArrCopyOf;
        }
        ((long[]) this.f2368b)[i2] = j2;
        if (i2 >= this.a) {
            this.a = i2 + 1;
        }
    }

    public L b(Float f2, int i2) {
        L l2 = new L(f2, B.f5101b);
        l2.f5126c = 0;
        ((p021i.q) this.f2368b).i(i2, l2);
        return l2;
    }

    public boolean c(long j2) {
        int i2 = this.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (((long[]) this.f2368b)[i3] == j2) {
                return true;
            }
        }
        return false;
    }

    public void e(int i2) {
        int i3 = this.a;
        if (i2 < i3) {
            int i4 = i3 - 1;
            while (i2 < i4) {
                long[] jArr = (long[]) this.f2368b;
                int i5 = i2 + 1;
                jArr[i2] = jArr[i5];
                i2 = i5;
            }
            this.a--;
        }
    }

    public /* synthetic */ m(Object obj, int i2) {
        this.f2368b = obj;
        this.a = i2;
    }

    public m() {
        this.a = 300;
        p021i.q qVar = p021i.j.a;
        this.f2368b = new p021i.q();
    }
}
