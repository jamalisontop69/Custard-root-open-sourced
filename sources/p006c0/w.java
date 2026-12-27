package p006c0;

import F1.j;
import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import p008d0.c;
import p008d0.d;
import p008d0.p;
import p008d0.q;
import p008d0.r;
import p008d0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static final ColorSpace a(c cVar) {
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (j.a(cVar, d.f4508c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (j.a(cVar, d.f4520o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (j.a(cVar, d.p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (j.a(cVar, d.f4518m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (j.a(cVar, d.f4513h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (j.a(cVar, d.f4512g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (j.a(cVar, d.f4522r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (j.a(cVar, d.f4521q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (j.a(cVar, d.f4514i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (j.a(cVar, d.f4515j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (j.a(cVar, d.f4510e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (j.a(cVar, d.f4511f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (j.a(cVar, d.f4509d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (j.a(cVar, d.f4516k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (j.a(cVar, d.f4519n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (j.a(cVar, d.f4517l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cVar instanceof q)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        q qVar = (q) cVar;
        float[] fArrA = qVar.f4547d.a();
        r rVar = qVar.f4550g;
        if (rVar != null) {
            transferParameters = new ColorSpace.Rgb.TransferParameters(rVar.f4560b, rVar.f4561c, rVar.f4562d, rVar.f4563e, rVar.f4564f, rVar.f4565g, rVar.a);
        } else {
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(cVar.a, qVar.f4551h, fArrA, transferParameters);
        } else {
            String str = cVar.a;
            final p pVar = qVar.f4555l;
            final int i2 = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator(pVar, i2) { // from class: c0.u
                public final /* synthetic */ int a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ E1.c f4451b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i2;
                    this.f4451b = (E1.c) pVar;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d2) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.f4451b.k(Double.valueOf(d2))).doubleValue();
                        default:
                            return ((Number) this.f4451b.k(Double.valueOf(d2))).doubleValue();
                    }
                }
            };
            final p pVar2 = qVar.f4558o;
            final int i3 = 1;
            q qVar2 = (q) cVar;
            rgb = new ColorSpace.Rgb(str, qVar.f4551h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator(pVar2, i3) { // from class: c0.u
                public final /* synthetic */ int a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ E1.c f4451b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i3;
                    this.f4451b = (E1.c) pVar2;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d2) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.f4451b.k(Double.valueOf(d2))).doubleValue();
                        default:
                            return ((Number) this.f4451b.k(Double.valueOf(d2))).doubleValue();
                    }
                }
            }, qVar2.f4548e, qVar2.f4549f);
        }
        return rgb;
    }

    public static final c b(ColorSpace colorSpace) {
        s sVar;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return d.f4508c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return d.f4520o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return d.p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return d.f4518m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return d.f4513h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return d.f4512g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return d.f4522r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return d.f4521q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return d.f4514i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return d.f4515j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return d.f4510e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return d.f4511f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return d.f4509d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return d.f4516k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return d.f4519n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return d.f4517l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return d.f4508c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f2 = rgb.getWhitePoint()[0];
            float f3 = rgb.getWhitePoint()[1];
            float f4 = f2 + f3 + rgb.getWhitePoint()[2];
            sVar = new s(f2 / f4, f3 / f4);
        } else {
            sVar = new s(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        return new q(rgb.getName(), rgb.getPrimaries(), sVar, rgb.getTransform(), new v(colorSpace, 0), new v(colorSpace, 1), colorSpace.getMinValue(0), colorSpace.getMaxValue(0), transferParameters != null ? new r(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, rgb.getId());
    }
}
