package W0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.lang.reflect.Array;
import konata.app.R;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final ThreadLocal a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, Resources.Theme theme) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlResourceParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    public static ColorStateList b(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i2;
        int[] iArr;
        boolean z2;
        int iB;
        float f2;
        float f3;
        TypedValue typedValue;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr2 = new int[20];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == r4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr3 = U0.a.a;
                ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr3) : theme.obtainStyledAttributes(attributeSet, iArr3, i3, i3);
                int resourceId = ObtainAttributes.getResourceId(i3, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    resources.getValue(resourceId, typedValue, r4);
                    int i5 = typedValue.type;
                    if (i5 < 28 || i5 > 31) {
                        try {
                            color = a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i3, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i3, -65281);
                    }
                } else {
                    color = ObtainAttributes.getColor(i3, -65281);
                }
                float f4 = ObtainAttributes.hasValue(r4) ? ObtainAttributes.getFloat(r4, 1.0f) : ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                float f5 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                ObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr4 = new int[attributeCount];
                int i6 = i3;
                for (int i7 = i6; i7 < attributeCount; i7++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i7);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i8 = i6 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i7, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr4[i6] = attributeNameResource;
                        i6 = i8;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr4, i6);
                float f6 = 0.0f;
                float f7 = 100.0f;
                boolean z3 = f5 >= 0.0f && f5 <= 100.0f;
                if (f4 != 1.0f || z3) {
                    int iAlpha = (int) ((Color.alpha(color) * f4) + 0.5f);
                    if (iAlpha < 0) {
                        i2 = 0;
                    } else {
                        i2 = 255;
                        if (iAlpha <= 255) {
                            i2 = iAlpha;
                        }
                    }
                    if (z3) {
                        a aVarA = a.a(color);
                        e eVar = e.f3195k;
                        float f8 = aVarA.f3187b;
                        if (f8 >= 1.0d && Math.round(f5) > 0.0d && Math.round(f5) < 100.0d) {
                            float f9 = aVarA.a;
                            float fMin = f9 < 0.0f ? 0.0f : Math.min(360.0f, f9);
                            float f10 = 0.0f;
                            float f11 = f8;
                            a aVar = null;
                            boolean z4 = true;
                            while (true) {
                                if (Math.abs(f10 - f8) < 0.4f) {
                                    iArr = iArrTrimStateSet;
                                    depth2 = depth2;
                                    z2 = true;
                                    if (aVar != null) {
                                        iB = aVar.c(eVar);
                                        break;
                                    }
                                    iB = b.b(f5);
                                    break;
                                }
                                float f12 = 1000.0f;
                                float f13 = f6;
                                float f14 = f7;
                                float f15 = 1000.0f;
                                a aVar2 = null;
                                while (true) {
                                    if (Math.abs(f13 - f14) <= 0.01f) {
                                        depth2 = depth2;
                                        fMin = fMin;
                                        f7 = f7;
                                        z2 = true;
                                        float f16 = f6;
                                        iArr = iArrTrimStateSet;
                                        f2 = f16;
                                        break;
                                    }
                                    float f17 = ((f14 - f13) / 2.0f) + f13;
                                    int iC = a.b(f17, f11, fMin).c(e.f3195k);
                                    float fC = b.c(Color.red(iC));
                                    float fC2 = b.c(Color.green(iC));
                                    float fC3 = b.c(Color.blue(iC));
                                    z2 = true;
                                    float[] fArr = b.f3194d[1];
                                    f7 = 100.0f;
                                    float f18 = ((fC3 * fArr[2]) + ((fC2 * fArr[1]) + (fC * fArr[0]))) / 100.0f;
                                    float fCbrt = f18 <= 0.008856452f ? f18 * 903.2963f : (((float) Math.cbrt(f18)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f5 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        a aVarA2 = a.a(iC);
                                        a aVarB = a.b(aVarA2.f3188c, aVarA2.f3187b, fMin);
                                        f3 = f17;
                                        float f19 = aVarA2.f3189d - aVarB.f3189d;
                                        fMin = fMin;
                                        float f20 = aVarA2.f3190e - aVarB.f3190e;
                                        float f21 = aVarA2.f3191f - aVarB.f3191f;
                                        double dSqrt = Math.sqrt((f21 * f21) + (f20 * f20) + (f19 * f19));
                                        iArr = iArrTrimStateSet;
                                        float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f15 = fPow;
                                            aVar2 = aVarA2;
                                            f12 = fAbs;
                                        }
                                    } else {
                                        f3 = f17;
                                        fMin = fMin;
                                        iArr = iArrTrimStateSet;
                                    }
                                    f2 = 0.0f;
                                    if (f12 == 0.0f && f15 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f5) {
                                        f13 = f3;
                                    } else {
                                        f14 = f3;
                                    }
                                    f7 = 100.0f;
                                    depth2 = depth2;
                                    fMin = fMin;
                                    int[] iArr5 = iArr;
                                    f6 = 0.0f;
                                    iArrTrimStateSet = iArr5;
                                }
                                a aVar3 = aVar2;
                                if (!z4) {
                                    if (aVar3 == null) {
                                        f8 = f11;
                                    } else {
                                        aVar = aVar3;
                                        f10 = f11;
                                    }
                                    f11 = ((f8 - f10) / 2.0f) + f10;
                                } else {
                                    if (aVar3 != null) {
                                        iB = aVar3.c(eVar);
                                        break;
                                    }
                                    f11 = ((f8 - f10) / 2.0f) + f10;
                                    z4 = false;
                                }
                                int[] iArr6 = iArr;
                                f6 = f2;
                                iArrTrimStateSet = iArr6;
                            }
                        } else {
                            iArr = iArrTrimStateSet;
                            depth2 = depth2;
                            z2 = true;
                            iB = b.b(f5);
                        }
                        color = iB;
                    } else {
                        iArr = iArrTrimStateSet;
                        depth2 = depth2;
                        z2 = true;
                    }
                    color = (16777215 & color) | (i2 << 24);
                } else {
                    iArr = iArrTrimStateSet;
                    depth2 = depth2;
                    z2 = true;
                }
                int i9 = i4 + 1;
                if (i9 > iArr2.length) {
                    int[] iArr7 = new int[i4 <= 4 ? 8 : i4 * 2];
                    System.arraycopy(iArr2, 0, iArr7, 0, i4);
                    iArr2 = iArr7;
                }
                iArr2[i4] = color;
                if (i9 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4 > 4 ? i4 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i4);
                    objArr = objArr2;
                }
                objArr[i4] = iArr;
                objArr = (int[][]) objArr;
                i4 = i9;
                r4 = z2;
                depth2 = depth2;
                i3 = 0;
            } else {
                int i10 = depth2;
                r4 = r4 == true ? 1 : 0;
                depth2 = i10;
                i3 = 0;
            }
        }
        int[] iArr8 = new int[i4];
        int[][] iArr9 = new int[i4][];
        System.arraycopy(iArr2, 0, iArr8, 0, i4);
        System.arraycopy(objArr, 0, iArr9, 0, i4);
        return new ColorStateList(iArr9, iArr8);
    }
}
