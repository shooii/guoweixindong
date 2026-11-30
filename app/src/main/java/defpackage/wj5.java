package defpackage;

import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.Encrypter;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wj5 {
    public static volatile vj5 a;
    public static Properties b;

    public static vj5 a() {
        if (a == null) {
            synchronized (wj5.class) {
                try {
                    if (a == null) {
                        try {
                            vj5 vj5VarB = b(Build.MANUFACTURER);
                            if ("".equals(vj5VarB.a())) {
                                Iterator it = Arrays.asList(vj5.MIUI.a(), vj5.Flyme.a(), vj5.RH.a(), vj5.ColorOS.a(), vj5.FuntouchOS.a(), vj5.SmartisanOS.a(), vj5.AmigoOS.a(), vj5.Sense.a(), vj5.LG.a(), vj5.Google.a(), vj5.NubiaUI.a()).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        vj5VarB = vj5.Other;
                                        break;
                                    }
                                    vj5 vj5VarB2 = b((String) it.next());
                                    if (!"".equals(vj5VarB2.a())) {
                                        vj5VarB = vj5VarB2;
                                        break;
                                    }
                                }
                            }
                            a = vj5VarB;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static vj5 b(String str) {
        if (str == null || str.length() <= 0) {
            return vj5.Other;
        }
        vj5 vj5Var = vj5.MIUI;
        if (!str.equalsIgnoreCase(vj5Var.a())) {
            vj5 vj5Var2 = vj5.Flyme;
            if (!str.equalsIgnoreCase(vj5Var2.a())) {
                vj5 vj5Var3 = vj5.RH;
                if (!str.equalsIgnoreCase(vj5Var3.a())) {
                    vj5 vj5Var4 = vj5.ColorOS;
                    if (!str.equalsIgnoreCase(vj5Var4.a())) {
                        vj5 vj5Var5 = vj5.FuntouchOS;
                        if (!str.equalsIgnoreCase(vj5Var5.a())) {
                            vj5 vj5Var6 = vj5.SmartisanOS;
                            if (!str.equalsIgnoreCase(vj5Var6.a())) {
                                vj5 vj5Var7 = vj5.AmigoOS;
                                if (!str.equalsIgnoreCase(vj5Var7.a())) {
                                    vj5 vj5Var8 = vj5.EUI;
                                    if (!str.equalsIgnoreCase(vj5Var8.a())) {
                                        vj5 vj5Var9 = vj5.Sense;
                                        if (!str.equalsIgnoreCase(vj5Var9.a())) {
                                            vj5 vj5Var10 = vj5.LG;
                                            if (!str.equalsIgnoreCase(vj5Var10.a())) {
                                                vj5 vj5Var11 = vj5.Google;
                                                if (!str.equalsIgnoreCase(vj5Var11.a())) {
                                                    vj5 vj5Var12 = vj5.NubiaUI;
                                                    if (str.equalsIgnoreCase(vj5Var12.a()) && q(vj5Var12)) {
                                                        return vj5Var12;
                                                    }
                                                } else if (p(vj5Var11)) {
                                                    return vj5Var11;
                                                }
                                            } else if (o(vj5Var10)) {
                                                return vj5Var10;
                                            }
                                        } else if (n(vj5Var9)) {
                                            return vj5Var9;
                                        }
                                    } else if (m(vj5Var8)) {
                                        return vj5Var8;
                                    }
                                } else if (l(vj5Var7)) {
                                    return vj5Var7;
                                }
                            } else if (k(vj5Var6)) {
                                return vj5Var6;
                            }
                        } else if (j(vj5Var5)) {
                            return vj5Var5;
                        }
                    } else if (i(vj5Var4)) {
                        return vj5Var4;
                    }
                } else if (h(vj5Var3)) {
                    return vj5Var3;
                }
            } else if (f(vj5Var2)) {
                return vj5Var2;
            }
        } else if (d(vj5Var)) {
            return vj5Var;
        }
        return vj5.Other;
    }

    public static void c(vj5 vj5Var, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                vj5Var.a(strGroup);
                vj5Var.a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean d(vj5 vj5Var) {
        if (TextUtils.isEmpty(e("ro.miui.ui.version.name"))) {
            return false;
        }
        String strE = e("ro.build.version.incremental");
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static String e(String str) {
        Properties properties = b;
        String property = null;
        if (properties != null) {
            property = properties.getProperty("[" + str + "]", null);
        }
        return TextUtils.isEmpty(property) ? g(str) : property.replace("[", "").replace("]", "");
    }

    public static boolean f(vj5 vj5Var) {
        String strE = e("ro.flyme.published");
        String strE2 = e("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strE) && TextUtils.isEmpty(strE2)) {
            return false;
        }
        String strE3 = e("ro.build.display.id");
        c(vj5Var, strE3);
        vj5Var.b(strE3);
        return true;
    }

    public static String g(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), Encrypter.BUFFER_SIZE);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean h(vj5 vj5Var) {
        String strE = e("ro.build.version.emui");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean i(vj5 vj5Var) {
        String strE = e("ro.build.version.opporom");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean j(vj5 vj5Var) {
        String strE = e("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean k(vj5 vj5Var) {
        String strE = e("ro.smartisan.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean l(vj5 vj5Var) {
        String strE = e("ro.build.display.id");
        if (TextUtils.isEmpty(strE) || !strE.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean m(vj5 vj5Var) {
        String strE = e("ro.letv.release.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean n(vj5 vj5Var) {
        String strE = e("ro.build.sense.version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean o(vj5 vj5Var) {
        String strE = e("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }

    public static boolean p(vj5 vj5Var) {
        if (!"android-google".equals(e("ro.com.google.clientidbase"))) {
            return false;
        }
        String strE = e("ro.build.version.release");
        vj5Var.a(Build$VERSION.SDK_INT);
        vj5Var.b(strE);
        return true;
    }

    public static boolean q(vj5 vj5Var) {
        String strE = e("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        c(vj5Var, strE);
        vj5Var.b(strE);
        return true;
    }
}
