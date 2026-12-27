package X0;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final H0.a a = new H0.a(8);

    static {
        new H0.a(21);
    }

    public static Typeface a(Context context, p001a1.c[] cVarArr) {
        a.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (p001a1.c cVar : cVarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(cVar.a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(cVar.f3981c).setSlant(cVar.f3982d ? 1 : 0).setTtcIndex(cVar.f3980b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
            FontStyle fontStyle = new FontStyle(400, 0);
            Font font = fontFamilyBuild.getFont(0);
            int i2 = H0.a.i(fontStyle, font.getStyle());
            for (int i3 = 1; i3 < fontFamilyBuild.getSize(); i3++) {
                Font font2 = fontFamilyBuild.getFont(i3);
                int i4 = H0.a.i(fontStyle, font2.getStyle());
                if (i4 < i2) {
                    font = font2;
                    i2 = i4;
                }
            }
            return customFallbackBuilder.setStyle(font.getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }
}
