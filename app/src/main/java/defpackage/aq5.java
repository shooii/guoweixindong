package defpackage;

import android.content.Context;
import com.amap.api.location.DPoint;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class aq5 {
    public static double a = 3.141592653589793d;
    public static final List b = new ArrayList(Arrays.asList(new DPoint(23.379947d, 119.757001d), new DPoint(24.983296d, 120.474496d), new DPoint(25.518722d, 121.359866d), new DPoint(25.41329d, 122.443582d), new DPoint(24.862708d, 122.288354d), new DPoint(24.461292d, 122.188319d), new DPoint(21.584761d, 120.968923d), new DPoint(21.830837d, 120.654445d)));

    public static double a(double d) {
        return Math.sin(d * 3000.0d * (a / 180.0d)) * 2.0E-5d;
    }

    public static double b(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    public static DPoint c(double d, double d2, double d3, double d4) {
        DPoint dPoint = new DPoint();
        double d5 = d - d3;
        double d6 = d2 - d4;
        DPoint dPointM = m(d5, d6);
        dPoint.setLongitude(j((d + d5) - dPointM.getLongitude()));
        dPoint.setLatitude(j((d2 + d6) - dPointM.getLatitude()));
        return dPoint;
    }

    public static DPoint d(Context context, DPoint dPoint) {
        if (context == null) {
            return null;
        }
        return i(dPoint);
    }

    public static DPoint e(DPoint dPoint) {
        if (dPoint != null) {
            try {
                if (xp5.i(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return l(dPoint);
                }
                if (!n(dPoint.getLatitude(), dPoint.getLongitude())) {
                    return dPoint;
                }
                DPoint dPointL = l(dPoint);
                return o(dPointL.getLatitude(), dPointL.getLongitude());
            } catch (Throwable th) {
                xp5.h(th, "OffsetUtil", "b2G");
            }
        }
        return dPoint;
    }

    public static double f(double d) {
        return Math.cos(d * 3000.0d * (a / 180.0d)) * 3.0E-6d;
    }

    public static double g(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    public static DPoint h(Context context, DPoint dPoint) {
        try {
            return !xp5.i(dPoint.getLatitude(), dPoint.getLongitude()) ? dPoint : d(context, k(dPoint.getLongitude(), dPoint.getLatitude()));
        } catch (Throwable th) {
            xp5.h(th, "OffsetUtil", "marbar2G");
            return dPoint;
        }
    }

    public static DPoint i(DPoint dPoint) {
        try {
            if (!xp5.i(dPoint.getLatitude(), dPoint.getLongitude())) {
                return dPoint;
            }
            double[] dArrB = hq5.b(dPoint.getLongitude(), dPoint.getLatitude());
            return new DPoint(dArrB[1], dArrB[0]);
        } catch (Throwable th) {
            xp5.h(th, "OffsetUtil", "cover part2");
            return dPoint;
        }
    }

    public static double j(double d) {
        return new BigDecimal(d).setScale(8, 4).doubleValue();
    }

    public static DPoint k(double d, double d2) {
        double d3 = ((long) (d * 100000.0d)) % 36000000;
        double d4 = ((long) (d2 * 100000.0d)) % 36000000;
        double d5 = (int) ((-b(d3, d4)) + d3);
        double d6 = (int) ((-g(d3, d4)) + d4);
        double d7 = (int) ((-b(d5, d6)) + d3 + ((double) (d3 > 0.0d ? 1 : -1)));
        return new DPoint(((double) ((int) (((-g(d7, d6)) + d4) + ((double) (d4 > 0.0d ? 1 : -1))))) / 100000.0d, d7 / 100000.0d);
    }

    public static DPoint l(DPoint dPoint) {
        DPoint dPointC = null;
        double longitude = 0.006401062d;
        double latitude = 0.0060424805d;
        for (int i = 0; i < 2; i++) {
            dPointC = c(dPoint.getLongitude(), dPoint.getLatitude(), longitude, latitude);
            longitude = dPoint.getLongitude() - dPointC.getLongitude();
            latitude = dPoint.getLatitude() - dPointC.getLatitude();
        }
        return dPointC;
    }

    public static DPoint m(double d, double d2) {
        DPoint dPoint = new DPoint();
        double d3 = (d * d) + (d2 * d2);
        double dCos = (Math.cos(f(d) + Math.atan2(d2, d)) * (a(d2) + Math.sqrt(d3))) + 0.0065d;
        double dSin = (Math.sin(f(d) + Math.atan2(d2, d)) * (a(d2) + Math.sqrt(d3))) + 0.006d;
        dPoint.setLongitude(j(dCos));
        dPoint.setLatitude(j(dSin));
        return dPoint;
    }

    public static boolean n(double d, double d2) {
        return xp5.l(new DPoint(d, d2), b);
    }

    public static DPoint o(double d, double d2) {
        DPoint dPointP = p(d, d2);
        return new DPoint((d * 2.0d) - dPointP.getLatitude(), (d2 * 2.0d) - dPointP.getLongitude());
    }

    public static DPoint p(double d, double d2) {
        double d3 = d2 - 105.0d;
        double d4 = d - 35.0d;
        double dQ = q(d3, d4);
        double dR = r(d3, d4);
        double d5 = (d / 180.0d) * a;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        return new DPoint(d + ((dQ * 180.0d) / ((6335552.717000426d / (d6 * dSqrt)) * a)), d2 + ((dR * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d5)) * a)));
    }

    public static double q(double d, double d2) {
        double d3 = d * 2.0d;
        return (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((d * 6.0d) * a) * 20.0d) + (Math.sin(d3 * a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(a * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * a) * 160.0d) + (Math.sin((d2 * a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double r(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * a) * 20.0d) + (Math.sin((d * 2.0d) * a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(a * d) * 20.0d) + (Math.sin((d / 3.0d) * a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * a) * 150.0d) + (Math.sin((d / 30.0d) * a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
