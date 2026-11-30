package net.bitdynamic.bitdynamicapp.model;

import defpackage.*;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ThirdAppModel implements Serializable {
    public static final String AMAZON = "com.amazon.mShop.android.shopping";
    public static final String FACEBOOK = "com.facebook.katana";
    public static final String GMAIL = "com.google.android.gm";
    public static final String INSTAGRAM = "com.instagram.android";
    public static final String KAKAOTALK = "com.kakao.talk";
    public static final String LAZADA = "com.lazada.android";
    public static final String LINE = "jp.naver.line.android";
    public static final String MESSENGER = "com.facebook.orca";
    public static final String SHOPEE = "com.shopee.android";
    public static final String TELEGRAM = "org.telegram.messenger";
    public static final String TIKTOK = "com.zhiliaoapp.musically";
    public static final String WECHAT = "com.tencent.mm";
    public static final String WHATSAPP = "com.whatsapp";
    public static final String YOUTUBE = "com.google.android.youtube";
    private int iconSrc;
    private String name;
    private String packageName;

    public ThirdAppModel(String str, int i, String str2) {
        this.name = str;
        this.iconSrc = i;
        this.packageName = str2;
    }

    public int getIconSrc() {
        return this.iconSrc;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }
}
