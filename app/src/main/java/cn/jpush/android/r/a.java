package cn.jpush.android.r;

import android.graphics.Point;
import android.view.View;
import cn.jpush.android.helper.Logger;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static void a(View view, Point point, Point point2, long j, a$a a_a) {
        if (view == null) {
            Logger.w("InAppAnimator", "[slideIntoView] view is null");
        } else {
            view.setAlpha(BitmapDescriptorFactory.HUE_RED);
            view.animate().translationX(point.x).translationY(point.y).setDuration(10L).setListener(new a$2(view, point2, j, a_a));
        }
    }

    public static void a(View view, Point point, long j, a$a a_a) {
        if (view == null) {
            Logger.w("InAppAnimator", "[slideOutOfView] view is null");
        } else {
            view.animate().translationX(point.x).translationY(point.y).setDuration(j).setListener(new a$1(a_a));
        }
    }
}
