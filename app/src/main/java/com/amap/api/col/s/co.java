package com.amap.api.col.s;

import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class co {
    private static volatile cn a;
    private static Properties b = b();

    private co() {
    }

    private static cn a(String str) {
        if (str == null || str.length() <= 0) {
            return cn.Other;
        }
        cn cnVar = cn.MIUI;
        if (!str.equals(cnVar.a())) {
            cn cnVar2 = cn.Flyme;
            if (!str.equals(cnVar2.a())) {
                cn cnVar3 = cn.EMUI;
                if (!str.equals(cnVar3.a())) {
                    cn cnVar4 = cn.ColorOS;
                    if (!str.equals(cnVar4.a())) {
                        cn cnVar5 = cn.FuntouchOS;
                        if (!str.equals(cnVar5.a())) {
                            cn cnVar6 = cn.SmartisanOS;
                            if (!str.equals(cnVar6.a())) {
                                cn cnVar7 = cn.AmigoOS;
                                if (!str.equals(cnVar7.a())) {
                                    cn cnVar8 = cn.EUI;
                                    if (!str.equals(cnVar8.a())) {
                                        cn cnVar9 = cn.Sense;
                                        if (!str.equals(cnVar9.a())) {
                                            cn cnVar10 = cn.LG;
                                            if (!str.equals(cnVar10.a())) {
                                                cn cnVar11 = cn.Google;
                                                if (!str.equals(cnVar11.a())) {
                                                    cn cnVar12 = cn.NubiaUI;
                                                    if (str.equals(cnVar12.a()) && l(cnVar12)) {
                                                        return cnVar12;
                                                    }
                                                } else if (k(cnVar11)) {
                                                    return cnVar11;
                                                }
                                            } else if (j(cnVar10)) {
                                                return cnVar10;
                                            }
                                        } else if (i(cnVar9)) {
                                            return cnVar9;
                                        }
                                    } else if (h(cnVar8)) {
                                        return cnVar8;
                                    }
                                } else if (g(cnVar7)) {
                                    return cnVar7;
                                }
                            } else if (f(cnVar6)) {
                                return cnVar6;
                            }
                        } else if (e(cnVar5)) {
                            return cnVar5;
                        }
                    } else if (d(cnVar4)) {
                        return cnVar4;
                    }
                } else if (c(cnVar3)) {
                    return cnVar3;
                }
            } else if (b(cnVar2)) {
                return cnVar2;
            }
        } else if (a(cnVar)) {
            return cnVar;
        }
        return cn.Other;
    }

    private static String b(String str) {
        String property = b.getProperty("[" + str + "]", null);
        return TextUtils.isEmpty(property) ? c(str) : property.replace("[", "").replace("]", "");
    }

    private static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), DataUtil.SIZE_1K);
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

    private static boolean d(cn cnVar) {
        String strB = b("ro.build.version.opporom");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean e(cn cnVar) {
        String strB = b("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean f(cn cnVar) {
        String strB = b("ro.smartisan.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean g(cn cnVar) {
        String strB = b("ro.build.display.id");
        if (TextUtils.isEmpty(strB) || !strB.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean h(cn cnVar) {
        String strB = b("ro.letv.release.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean i(cn cnVar) {
        String strB = b("ro.build.sense.version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean j(cn cnVar) {
        String strB = b("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean k(cn cnVar) {
        if (!"android-google".equals(b("ro.com.google.clientidbase"))) {
            return false;
        }
        String strB = b("ro.build.version.release");
        cnVar.a(Build$VERSION.SDK_INT);
        cnVar.b(strB);
        return true;
    }

    private static boolean l(cn cnVar) {
        String strB = b("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static boolean b(cn cnVar) {
        String strB = b("ro.flyme.published");
        String strB2 = b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strB2)) {
            return false;
        }
        String strB3 = b("ro.build.display.id");
        a(cnVar, strB3);
        cnVar.b(strB3);
        return true;
    }

    private static Properties b() {
        Properties properties = new Properties();
        try {
            properties.load(Runtime.getRuntime().exec("getprop").getInputStream());
            return properties;
        } catch (Exception e) {
            e.printStackTrace();
            return properties;
        }
    }

    private static boolean c(cn cnVar) {
        String strB = b("ro.build.version.emui");
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    public static cn a() {
        if (a == null) {
            synchronized (co.class) {
                try {
                    if (a == null) {
                        try {
                            cn cnVarA = a(Build.MANUFACTURER);
                            if ("".equals(cnVarA.a())) {
                                Iterator it = Arrays.asList(cn.MIUI.a(), cn.Flyme.a(), cn.EMUI.a(), cn.ColorOS.a(), cn.FuntouchOS.a(), cn.SmartisanOS.a(), cn.AmigoOS.a(), cn.Sense.a(), cn.LG.a(), cn.Google.a(), cn.NubiaUI.a()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        cn cnVarA2 = a((String) it.next());
                                        if (!"".equals(cnVarA2.a())) {
                                            cnVarA = cnVarA2;
                                            break;
                                        }
                                    } else {
                                        cnVarA = cn.Other;
                                        break;
                                    }
                                }
                            }
                            a = cnVarA;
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

    private static boolean a(cn cnVar) {
        if (TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            return false;
        }
        String strB = b("ro.build.version.incremental");
        a(cnVar, strB);
        cnVar.b(strB);
        return true;
    }

    private static void a(cn cnVar, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                cnVar.a(strGroup);
                cnVar.a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
