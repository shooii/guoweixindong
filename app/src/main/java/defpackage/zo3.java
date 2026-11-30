package defpackage;

import com.alibaba.fastjson.JSON;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class zo3 {
    public static PackageUsageModel a() {
        return t(MyApplication.d.getString("aiCall", null));
    }

    public static PackageUsageModel b() {
        return t(MyApplication.d.getString("aiMeeting", null));
    }

    public static PackageUsageModel c() {
        return t(MyApplication.d.getString("callAudio", null));
    }

    public static PackageUsageModel d() {
        return t(MyApplication.d.getString("callTranslate", null));
    }

    public static PackageUsageModel e() {
        return t(MyApplication.d.getString("callVideo", null));
    }

    public static PackageUsageModel f() {
        return t(MyApplication.d.getString("face2Face1", null));
    }

    public static PackageUsageModel g() {
        return t(MyApplication.d.getString("face2Face2", null));
    }

    public static PackageUsageModel h() {
        return t(MyApplication.d.getString("interpretation", null));
    }

    public static PackageUsageModel i() {
        return t(MyApplication.d.getString("subtitleTranslation", null));
    }

    public static void j(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.h);
        }
        MyApplication.d.edit().putString("aiCall", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void k(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.g);
        }
        MyApplication.d.edit().putString("aiChat", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void l(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.d);
        }
        MyApplication.d.edit().putString("aiMeeting", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void m(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.e);
        }
        MyApplication.d.edit().putString("callAudio", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void n(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.i);
        }
        MyApplication.d.edit().putString("callTranslate", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void o(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.f);
        }
        MyApplication.d.edit().putString("callVideo", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void p(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.a);
        }
        MyApplication.d.edit().putString("face2Face1", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void q(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.b);
        }
        MyApplication.d.edit().putString("face2Face2", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void r(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.c);
        }
        MyApplication.d.edit().putString("interpretation", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static void s(PackageUsageModel packageUsageModel) {
        if (packageUsageModel != null) {
            packageUsageModel.setServiceType(yo3.j);
        }
        MyApplication.d.edit().putString("subtitleTranslation", packageUsageModel == null ? null : JSON.toJSONString(packageUsageModel)).apply();
    }

    public static PackageUsageModel t(String str) {
        try {
            return (PackageUsageModel) JSON.parseObject(str, PackageUsageModel.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
