package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build$VERSION;
import defpackage.ik5;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class IconCompat$a {
    public static int a(Object obj) {
        return IconCompat$c.a(obj);
    }

    public static String b(Object obj) {
        return IconCompat$c.b(obj);
    }

    public static int c(Object obj) {
        return IconCompat$c.c(obj);
    }

    public static Uri d(Object obj) {
        return IconCompat$c.d(obj);
    }

    public static Drawable e(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    public static Icon f(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        switch (iconCompat.a) {
            case -1:
                return (Icon) iconCompat.b;
            case 0:
            default:
                xm5.a("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(iconCompat.d(), iconCompat.e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                break;
            case 5:
                iconCreateWithBitmap = IconCompat$b.b((Bitmap) iconCompat.b);
                break;
            case 6:
                if (Build$VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = IconCompat$d.a(iconCompat.f());
                } else {
                    if (context == null) {
                        yt.a("Context is required to resolve the file uri of the icon: ", iconCompat.f());
                        return null;
                    }
                    InputStream inputStreamG = iconCompat.g(context);
                    if (inputStreamG == null) {
                        ik5.a("Cannot load adaptive icon from uri: ", iconCompat.f());
                        return null;
                    }
                    iconCreateWithBitmap = IconCompat$b.b(BitmapFactory.decodeStream(inputStreamG));
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff$Mode porterDuff$Mode = iconCompat.h;
        if (porterDuff$Mode != IconCompat.k) {
            iconCreateWithBitmap.setTintMode(porterDuff$Mode);
        }
        return iconCreateWithBitmap;
    }
}
