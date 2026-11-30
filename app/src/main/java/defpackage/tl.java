package defpackage;

import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tl implements wh3 {
    public static tl a = new tl();

    public static /* synthetic */ String a(Font font) {
        return font.getName();
    }

    public static /* synthetic */ int b(Point point) {
        return g(point);
    }

    public static /* synthetic */ int c(Font font) {
        return font.getSize();
    }

    public static /* synthetic */ int d(Point point) {
        return h(point);
    }

    public static /* synthetic */ int e(Font font) {
        return font.getStyle();
    }

    public static /* synthetic */ int f(Color color) {
        return color.getRGB();
    }

    public static /* synthetic */ int g(Point point) {
        return point.x;
    }

    public static /* synthetic */ int h(Point point) {
        return point.y;
    }

    @Override // defpackage.wh3
    public be3 getObjectWriter(Type type, Class cls) {
        if (type == Color.class) {
            return ai3.f(Color.class, ai3.e("rgb", new nl()));
        }
        if (type == Point.class) {
            return ai3.f(Point.class, ai3.e("x", new ol()), ai3.e("y", new pl()));
        }
        if (type == Font.class) {
            return ai3.f(Font.class, ai3.d("name", new ql()), ai3.e("style", new rl()), ai3.e("size", new sl()));
        }
        return null;
    }
}
