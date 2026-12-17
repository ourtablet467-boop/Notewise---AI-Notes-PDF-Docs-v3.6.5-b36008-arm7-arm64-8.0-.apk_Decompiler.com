package m0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import com.revenuecat.purchases.common.networking.Xf.jYGed;
import java.io.IOException;
import java.util.List;
import na.xa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends xa {
    public static Font f(FontFamily fontFamily, int i11) {
        FontStyle fontStyle = new FontStyle((i11 & 1) != 0 ? 700 : 400, (i11 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iH = h(fontStyle, font.getStyle());
        for (int i12 = 1; i12 < fontFamily.getSize(); i12++) {
            Font font2 = fontFamily.getFont(i12);
            int iH2 = h(fontStyle, font2.getStyle());
            if (iH2 < iH) {
                font = font2;
                iH = iH2;
            }
        }
        return font;
    }

    public static FontFamily g(s0.h[] hVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (s0.h hVar : hVarArr) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(hVar.f38509a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(hVar.f38511c).setSlant(hVar.f38512d ? 1 : 0).setTtcIndex(hVar.f38510b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th2) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException unused) {
                continue;
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public static int h(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // na.xa
    public final Typeface a(Context context, l0.e eVar, Resources resources, int i11) {
        try {
            FontFamily.Builder builder = null;
            for (l0.f fVar : eVar.f26864a) {
                try {
                    Font fontBuild = new Font.Builder(resources, fVar.f26870f).setWeight(fVar.f26866b).setSlant(fVar.f26867c ? 1 : 0).setTtcIndex(fVar.f26869e).setFontVariationSettings(fVar.f26868d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(f(fontFamilyBuild, i11).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // na.xa
    public final Typeface b(Context context, s0.h[] hVarArr, int i11) {
        try {
            FontFamily fontFamilyG = g(hVarArr, context.getContentResolver());
            if (fontFamilyG == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyG).setStyle(f(fontFamilyG, i11).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // na.xa
    public final Typeface c(Context context, List list, int i11) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyG = g((s0.h[]) list.get(0), contentResolver);
            if (fontFamilyG == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyG);
            for (int i12 = 1; i12 < list.size(); i12++) {
                FontFamily fontFamilyG2 = g((s0.h[]) list.get(i12), contentResolver);
                if (fontFamilyG2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyG2);
                }
            }
            return customFallbackBuilder.setStyle(f(fontFamilyG, i11).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // na.xa
    public final Typeface d(Context context, Resources resources, int i11, String str, int i12) {
        try {
            Font fontBuild = new Font.Builder(resources, i11).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // na.xa
    public final s0.h e(s0.h[] hVarArr, int i11) {
        throw new RuntimeException(jYGed.YlAFTRrphfxihs);
    }
}
