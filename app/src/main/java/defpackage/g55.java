package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.Typeface$CustomFallbackBuilder;
import android.graphics.fonts.Font;
import android.graphics.fonts.Font$Builder;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontFamily$Builder;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g55 extends h55 {
    public static int e(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // defpackage.h55
    public Typeface a(Context context, ur1$c ur1_c, Resources resources, int i) {
        try {
            FontFamily$Builder fontFamily$Builder = null;
            for (ur1$d ur1_d : ur1_c.a()) {
                try {
                    Font fontBuild = new Font$Builder(resources, ur1_d.a()).setWeight(ur1_d.d()).setSlant(ur1_d.e() ? 1 : 0).setTtcIndex(ur1_d.b()).setFontVariationSettings(ur1_d.c()).build();
                    if (fontFamily$Builder == null) {
                        fontFamily$Builder = new FontFamily$Builder(fontBuild);
                    } else {
                        fontFamily$Builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (fontFamily$Builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = fontFamily$Builder.build();
            return new Typeface$CustomFallbackBuilder(fontFamilyBuild).setStyle(d(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.h55
    public Typeface b(Context context, CancellationSignal cancellationSignal, vr1$b[] vr1_bArr, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily$Builder fontFamily$Builder = null;
            for (vr1$b vr1_b : vr1_bArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(vr1_b.d(), "r", cancellationSignal);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font$Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(vr1_b.e()).setSlant(vr1_b.f() ? 1 : 0).setTtcIndex(vr1_b.c()).build();
                            if (fontFamily$Builder == null) {
                                fontFamily$Builder = new FontFamily$Builder(fontBuild);
                            } else {
                                fontFamily$Builder.addFont(fontBuild);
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
            if (fontFamily$Builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = fontFamily$Builder.build();
            return new Typeface$CustomFallbackBuilder(fontFamilyBuild).setStyle(d(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.h55
    public Typeface c(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font fontBuild = new Font$Builder(resources, i).build();
            return new Typeface$CustomFallbackBuilder(new FontFamily$Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    public final Font d(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iE = e(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iE2 = e(fontStyle, font2.getStyle());
            if (iE2 < iE) {
                font = font2;
                iE = iE2;
            }
        }
        return font;
    }
}
