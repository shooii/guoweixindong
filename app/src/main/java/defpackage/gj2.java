package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.stream.Stream$-EL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.bitdynamic.bitdynamicapp.R$array;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class gj2 {
    public static ArrayList a = new ArrayList();
    public static ArrayList b = new ArrayList();
    public static ArrayList c = new ArrayList();
    public static ArrayList d = new ArrayList();
    public static ArrayList e = new ArrayList();
    public static ArrayList f = new ArrayList();
    public static Map g = new HashMap();
    public static cj2 h = new cj2("简体中文", "简体中文", "zh-CN", "zh-Hans");
    public static cj2 i = new cj2("English (US)", "English (US)", "en-US", "en");
    public static cj2 j = new cj2("Spanish(Spain)", "Español(España)", "es-ES", "es");
    public static cj2 k = new cj2("English (US)", "English (US)", "en-US", "en");
    public static cj2 l = new cj2("Auto", "Auto", "auto", "auto");
    public static cj2 m = new cj2("English", "English", "en", "en");
    public static String n = null;
    public static final Map o = new gj2$a();
    public static final Map p = new gj2$b();
    public static final Map q = new gj2$c();
    public static final Map r = new gj2$d();

    public static Locale a() {
        String strJ = pw3.j();
        return (strJ == null || strJ.isEmpty()) ? g() : d(strJ);
    }

    public static String b() {
        String str = "he";
        try {
            Locale localeA = a();
            String languageTag = localeA.toLanguageTag();
            String language = localeA.getLanguage();
            if (languageTag.startsWith("zh")) {
                str = "zh-CN";
                if (languageTag.contains("Hant") || languageTag.contains("TW") || languageTag.contains("HK")) {
                    str = "zh-TW";
                }
            } else if (languageTag.equalsIgnoreCase("id")) {
                str = "in";
            } else if (!languageTag.equalsIgnoreCase("he")) {
                str = language;
            }
            ArrayList arrayList = a;
            if (arrayList == null) {
                return "en_US";
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cj2 cj2Var = (cj2) obj;
                if (cj2Var.getSpeechCode().equalsIgnoreCase(str)) {
                    return cj2Var.getTranslateCode();
                }
            }
            return "en_US";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "en_US";
        }
    }

    public static String c(String str) {
        return (String) r.getOrDefault(str.toLowerCase(), "English");
    }

    public static Locale d(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        if (lowerCase.equals("zh-cn")) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        return !lowerCase.equals("zh-tw") ? new Locale(str) : Locale.TRADITIONAL_CHINESE;
    }

    public static String e() {
        try {
            Locale localeA = a();
            String language = localeA.getLanguage();
            ArrayList arrayList = a;
            if (arrayList == null) {
                return "English";
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cj2 cj2Var = (cj2) obj;
                if ("zh".equalsIgnoreCase(language)) {
                    String languageTag = localeA.toLanguageTag();
                    language = (languageTag.contains("Hant") || languageTag.contains("TW") || languageTag.contains("HK")) ? "zh-TW" : "zh-CN";
                } else if ("iw".equalsIgnoreCase(language)) {
                    language = "he";
                }
                if (cj2Var.getSpeechCode().equalsIgnoreCase(language)) {
                    return cj2Var.getEnName();
                }
            }
            return "English";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "English";
        }
    }

    public static cj2 f(cj2 cj2Var) {
        return (cj2Var == null || cj2Var.getSpeechCode().isEmpty() || !g.containsKey(cj2Var.getSpeechCode())) ? cj2Var : (cj2) g.get(cj2Var.getSpeechCode());
    }

    public static Locale g() {
        String language = Locale.getDefault().getLanguage();
        if (!"zh".equals(language)) {
            return Arrays.asList("en", "de", "fr", "es", "pt", "it", "ru", "ar", "ja", "ko", "in", "id", "vi", "th", "ms", "tr", "iw").contains(language) ? new Locale(language) : Locale.ENGLISH;
        }
        String languageTag = Locale.getDefault().toLanguageTag();
        return (languageTag.contains("Hant") || languageTag.contains("TW") || languageTag.contains("HK")) ? Locale.TRADITIONAL_CHINESE : Locale.SIMPLIFIED_CHINESE;
    }

    public static String h(String str) {
        return str.startsWith("zh") ? "zh" : str;
    }

    public static String i(String str) {
        ArrayList arrayList = c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cj2 cj2Var = (cj2) obj;
            if (cj2Var.getName().equals(str)) {
                return cj2Var.getTranslateCode();
            }
        }
        return "en";
    }

    public static void j(Context context) {
        k(context);
        m(context);
        l(context);
        n(context);
        p();
        n = b();
    }

    public static void k(Context context) {
        String[] stringArray = context.getResources().getStringArray(R$array.a);
        ArrayList arrayList = a;
        if (arrayList == null) {
            arrayList = new ArrayList();
            a = arrayList;
        }
        arrayList.clear();
        try {
            for (String str : stringArray) {
                ie2 ie2VarN = td2.n(str);
                a.add(new cj2(ie2VarN.containsKey("localeName") ? ie2VarN.getString("localeName") : "", ie2VarN.containsKey("name") ? ie2VarN.getString("name") : "", ie2VarN.containsKey("code") ? ie2VarN.getString("code") : "", ie2VarN.containsKey("contentCode") ? ie2VarN.getString("contentCode") : ""));
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static void l(Context context) {
        String[] stringArray = context.getResources().getStringArray(R$array.b);
        ArrayList arrayList = b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            b = arrayList;
        }
        arrayList.clear();
        try {
            for (String str : stringArray) {
                ie2 ie2VarN = td2.n(str);
                b.add(new cj2(ie2VarN.containsKey("localeName") ? ie2VarN.getString("localeName") : "", ie2VarN.containsKey("name") ? ie2VarN.getString("name") : "", ie2VarN.containsKey("speechCode") ? ie2VarN.getString("speechCode") : "", ie2VarN.containsKey("translateCode") ? ie2VarN.getString("translateCode") : ""));
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static void m(Context context) {
        String[] stringArray = context.getResources().getStringArray(R$array.d);
        ArrayList arrayList = c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c = arrayList;
        }
        arrayList.clear();
        g.clear();
        try {
            for (String str : stringArray) {
                ie2 ie2VarN = td2.n(str);
                String string = ie2VarN.containsKey("localeName") ? ie2VarN.getString("localeName") : "";
                String string2 = ie2VarN.containsKey("name") ? ie2VarN.getString("name") : "";
                String string3 = ie2VarN.containsKey("speechCode") ? ie2VarN.getString("speechCode") : "";
                cj2 cj2Var = new cj2(string, string2, string3, ie2VarN.containsKey("translateCode") ? ie2VarN.getString("translateCode") : "");
                c.add(cj2Var);
                g.put(string3, cj2Var);
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static void n(Context context) {
        String[] stringArray = context.getResources().getStringArray(R$array.c);
        ArrayList arrayList = d;
        if (arrayList == null) {
            arrayList = new ArrayList();
            d = arrayList;
        }
        arrayList.clear();
        try {
            for (String str : stringArray) {
                ie2 ie2VarN = td2.n(str);
                d.add(new cj2(ie2VarN.containsKey("localeName") ? ie2VarN.getString("localeName") : "", ie2VarN.containsKey("name") ? ie2VarN.getString("name") : "", ie2VarN.containsKey("speechCode") ? ie2VarN.getString("speechCode") : "", ie2VarN.containsKey("translateCode") ? ie2VarN.getString("translateCode") : ""));
            }
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public static List o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("zh-CHS");
        arrayList.add("en");
        arrayList.add("ar");
        arrayList.add("de");
        arrayList.add("fr");
        arrayList.add("es");
        arrayList.add("pt");
        arrayList.add("id");
        arrayList.add("it");
        arrayList.add("ko");
        arrayList.add("ru");
        arrayList.add("th");
        arrayList.add("vi");
        arrayList.add("ja");
        arrayList.add("tr");
        arrayList.add("hi");
        arrayList.add("ms");
        arrayList.add("nl");
        arrayList.add("ur");
        arrayList.add("no");
        arrayList.add("sv");
        arrayList.add("da");
        arrayList.add("he");
        arrayList.add("fi");
        arrayList.add("pl");
        arrayList.add("is");
        arrayList.add("cs");
        arrayList.add("tl");
        arrayList.add("fa");
        return arrayList;
    }

    public static void p() {
        try {
            cl4.n();
            String strB = pw3.b();
            if (!TextUtils.isEmpty(strB) && Stream$-EL.toList(Arrays.stream(fy1.C)).contains(strB)) {
                cl4.h(strB);
                return;
            }
            if (!TextUtils.isEmpty(fy1.D)) {
                if (!"US".equals(fy1.D) && !"CA".equals(fy1.D) && !"MX".equals(fy1.D) && !"BR".equals(fy1.D)) {
                    if ("JP".equals(fy1.D) || "CN".equals(fy1.D)) {
                        cl4.z();
                        return;
                    }
                }
                cl4.A();
                return;
            }
            String language = a().getLanguage();
            if (language.startsWith("en")) {
                cl4.A();
                return;
            }
            if (!language.startsWith("de") && !language.startsWith("fr") && !language.startsWith("it") && !language.startsWith("es") && !language.startsWith("pt")) {
                if (!language.startsWith("in") && !language.startsWith("ms") && !language.startsWith("th") && !language.startsWith("vi")) {
                    if (!language.startsWith("iw") && !language.startsWith("ar")) {
                        cl4.z();
                        return;
                    }
                    cl4.D();
                    return;
                }
                cl4.B();
                return;
            }
            cl4.G();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static List q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("zh-Hans");
        arrayList.add("en");
        arrayList.add("es");
        arrayList.add("pt");
        arrayList.add("fr");
        arrayList.add("de");
        arrayList.add("ru");
        arrayList.add("ar");
        arrayList.add("ja");
        arrayList.add("ko");
        arrayList.add("vi");
        arrayList.add("ms");
        arrayList.add("id");
        arrayList.add("it");
        arrayList.add("th");
        return arrayList;
    }

    public static void r() {
        cj2 cj2Var;
        try {
            Locale localeA = a();
            String language = Locale.getDefault().getLanguage();
            if ("zh".equalsIgnoreCase(language)) {
                String languageTag = localeA.toLanguageTag();
                if (languageTag.contains("Hant") || languageTag.contains("TW") || languageTag.contains("HK")) {
                    h = (cj2) g.get("zh-TW");
                } else {
                    h = (cj2) g.get("zh-CN");
                }
                cj2Var = (cj2) g.get("en-US");
                i = cj2Var;
            } else if ("en".equalsIgnoreCase(language)) {
                h = (cj2) g.get("en-US");
                cj2Var = (cj2) g.get("es-ES");
                i = cj2Var;
            } else {
                if (language.equalsIgnoreCase("id")) {
                    Map map = g;
                    h = (cj2) map.getOrDefault("id-ID", (cj2) map.get("en-US"));
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("de", "de-DE");
                    map2.put("fr", "fr-FR");
                    map2.put("es", "es-ES");
                    map2.put("pt", "pt-PT");
                    map2.put("it", "it-IT");
                    map2.put("ru", "ru-RU");
                    map2.put("ar", "ar-SA");
                    map2.put("ja", "ja-JP");
                    map2.put("ko", "ko-KR");
                    map2.put("in", "id-ID");
                    map2.put("vi", "vi-VN");
                    map2.put("th", "th-TH");
                    map2.put("ms", "ms-MY");
                    map2.put("tr", "tr-TR");
                    map2.put("iw", "he-IL");
                    String str = (String) map2.getOrDefault(language.toLowerCase(), "en-US");
                    Map map3 = g;
                    h = (cj2) map3.getOrDefault(str, (cj2) map3.get("en-US"));
                }
                cj2Var = (cj2) g.get("en-US");
                i = cj2Var;
            }
            if (h == null) {
                h = k;
            }
            if (cj2Var == null) {
                i = j;
            }
        } catch (Exception e2) {
            if (h == null) {
                h = k;
            }
            if (i == null) {
                i = j;
            }
            e2.printStackTrace();
        }
    }

    public static boolean s(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return p.containsValue(str);
    }
}
