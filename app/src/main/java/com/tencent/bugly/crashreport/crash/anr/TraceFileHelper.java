package com.tencent.bugly.crashreport.crash.anr;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.bugly.proguard.al;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TraceFileHelper {
    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 3; i++) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return null;
            }
            stringBuffer.append(line.concat("\n"));
        }
        return stringBuffer.toString();
    }

    private static String b(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.trim().length() <= 0) {
                break;
            }
            stringBuffer.append(line.concat("\n"));
        }
        return stringBuffer.toString();
    }

    public static TraceFileHelper$a readFirstDumpInfo(String str, boolean z) throws Throwable {
        if (str == null) {
            al.e("path:%s", str);
            return null;
        }
        TraceFileHelper$a traceFileHelper$a = new TraceFileHelper$a();
        readTraceFile(str, new TraceFileHelper$2(traceFileHelper$a, z));
        if (traceFileHelper$a.a > 0 && traceFileHelper$a.c > 0 && traceFileHelper$a.b != null) {
            return traceFileHelper$a;
        }
        al.e("first dump error %s", traceFileHelper$a.a + " " + traceFileHelper$a.c + " " + traceFileHelper$a.b);
        return null;
    }

    public static TraceFileHelper$a readTargetDumpInfo(String str, String str2, boolean z) throws Throwable {
        if (str != null && str2 != null) {
            TraceFileHelper$a traceFileHelper$a = new TraceFileHelper$a();
            readTraceFile(str2, new TraceFileHelper$1(traceFileHelper$a, str, z));
            if (traceFileHelper$a.a > 0 && traceFileHelper$a.c > 0 && traceFileHelper$a.b != null) {
                return traceFileHelper$a;
            }
        }
        return null;
    }

    public static void readTraceFile(String str, TraceFileHelper$b traceFileHelper$b) throws Throwable {
        Throwable th;
        if (str == null || traceFileHelper$b == null) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        file.lastModified();
        file.length();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                try {
                    Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    while (true) {
                        Object[] objArrA = a(bufferedReader2, patternCompile);
                        if (objArrA != null) {
                            Object[] objArrA2 = a(bufferedReader2, patternCompile3);
                            if (objArrA2 != null) {
                                String[] strArrSplit = objArrA[1].toString().split("\\s");
                                long j = Long.parseLong(strArrSplit[2]);
                                long time = simpleDateFormat.parse(strArrSplit[4] + " " + strArrSplit[5]).getTime();
                                Matcher matcher = patternCompile3.matcher(objArrA2[1].toString());
                                matcher.find();
                                matcher.group(1);
                                if (traceFileHelper$b.a(j, time, matcher.group(1))) {
                                    while (true) {
                                        Object[] objArrA3 = a(bufferedReader2, patternCompile4, patternCompile2);
                                        if (objArrA3 != null) {
                                            if (objArrA3[0] != patternCompile4) {
                                                if (traceFileHelper$b.a(Long.parseLong(objArrA3[1].toString().split("\\s")[2]))) {
                                                    break;
                                                }
                                                try {
                                                    bufferedReader2.close();
                                                    return;
                                                } catch (IOException e) {
                                                    e = e;
                                                    if (al.a(e)) {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                String string = objArrA3[1].toString();
                                                Matcher matcher2 = Pattern.compile("\".+\"").matcher(string);
                                                matcher2.find();
                                                String strGroup = matcher2.group();
                                                String strSubstring = strGroup.substring(1, strGroup.length() - 1);
                                                string.contains("NATIVE");
                                                Matcher matcher3 = Pattern.compile("tid=\\d+").matcher(string);
                                                matcher3.find();
                                                String strGroup2 = matcher3.group();
                                                traceFileHelper$b.a(strSubstring, Integer.parseInt(strGroup2.substring(strGroup2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1)), a(bufferedReader2), b(bufferedReader2));
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    try {
                                        bufferedReader2.close();
                                        return;
                                    } catch (IOException e2) {
                                        e = e2;
                                        if (al.a(e)) {
                                            return;
                                        }
                                    }
                                }
                            } else {
                                al.d("Failed to find process name.", new Object[0]);
                                try {
                                    bufferedReader2.close();
                                    return;
                                } catch (IOException e3) {
                                    e = e3;
                                    if (al.a(e)) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            try {
                                bufferedReader2.close();
                                return;
                            } catch (IOException e4) {
                                e = e4;
                                if (al.a(e)) {
                                    return;
                                }
                            }
                        }
                        e.printStackTrace();
                        return;
                    }
                } catch (Exception e5) {
                    e = e5;
                    bufferedReader = bufferedReader2;
                    if (!al.a(e)) {
                        e.printStackTrace();
                    }
                    al.d("trace open fail:%s : %s", e.getClass().getName(), e.getMessage());
                    if (bufferedReader == null) {
                        return;
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e6) {
                        e = e6;
                        if (al.a(e)) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader == null) {
                        throw th;
                    }
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (IOException e7) {
                        if (al.a(e7)) {
                            throw th;
                        }
                        e7.printStackTrace();
                        throw th;
                    }
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static Object[] a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return null;
            }
            for (Pattern pattern : patternArr) {
                if (pattern.matcher(line).matches()) {
                    return new Object[]{pattern, line};
                }
            }
        }
    }
}
