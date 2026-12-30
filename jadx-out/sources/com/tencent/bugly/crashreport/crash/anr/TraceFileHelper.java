package com.tencent.bugly.crashreport.crash.anr;

import com.tencent.bugly.proguard.w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class TraceFileHelper {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f6495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f6497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Map<String, String[]> f6498d;
    }

    public interface b {
        boolean a(long j2);

        boolean a(long j2, long j5, String str);

        boolean a(String str, int i3, String str2, String str3);
    }

    private static Object[] a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader != null && patternArr != null) {
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                for (Pattern pattern : patternArr) {
                    if (pattern.matcher(line).matches()) {
                        return new Object[]{pattern, line};
                    }
                }
            }
        }
        return null;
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

    public static a readFirstDumpInfo(String str, final boolean z4) throws Throwable {
        if (str == null) {
            w.e("path:%s", str);
            return null;
        }
        final a aVar = new a();
        readTraceFile(str, new b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.2
            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
            public final boolean a(String str2, int i3, String str3, String str4) {
                w.c("new thread %s", str2);
                a aVar2 = aVar;
                if (aVar2.f6498d == null) {
                    aVar2.f6498d = new HashMap();
                }
                Map<String, String[]> map = aVar.f6498d;
                StringBuilder sb = new StringBuilder();
                sb.append(i3);
                map.put(str2, new String[]{str3, str4, sb.toString()});
                return true;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
            public final boolean a(long j2, long j5, String str2) {
                w.c("new process %s", str2);
                a aVar2 = aVar;
                aVar2.f6495a = j2;
                aVar2.f6496b = str2;
                aVar2.f6497c = j5;
                return z4;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
            public final boolean a(long j2) {
                w.c("process end %d", Long.valueOf(j2));
                return false;
            }
        });
        if (aVar.f6495a > 0 && aVar.f6497c > 0 && aVar.f6496b != null) {
            return aVar;
        }
        w.e("first dump error %s", aVar.f6495a + " " + aVar.f6497c + " " + aVar.f6496b);
        return null;
    }

    public static a readTargetDumpInfo(String str, String str2, final boolean z4) throws Throwable {
        if (str != null && str2 != null) {
            final a aVar = new a();
            readTraceFile(str2, new b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.1
                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
                public final boolean a(String str3, int i3, String str4, String str5) {
                    w.c("new thread %s", str3);
                    a aVar2 = aVar;
                    if (aVar2.f6495a > 0 && aVar2.f6497c > 0 && aVar2.f6496b != null) {
                        if (aVar2.f6498d == null) {
                            aVar2.f6498d = new HashMap();
                        }
                        Map<String, String[]> map = aVar.f6498d;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        map.put(str3, new String[]{str4, str5, sb.toString()});
                    }
                    return true;
                }

                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
                public final boolean a(long j2, long j5, String str3) {
                    w.c("new process %s", str3);
                    if (!str3.equals(str3)) {
                        return true;
                    }
                    a aVar2 = aVar;
                    aVar2.f6495a = j2;
                    aVar2.f6496b = str3;
                    aVar2.f6497c = j5;
                    return z4;
                }

                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.b
                public final boolean a(long j2) {
                    w.c("process end %d", Long.valueOf(j2));
                    a aVar2 = aVar;
                    return aVar2.f6495a <= 0 || aVar2.f6497c <= 0 || aVar2.f6496b == null;
                }
            });
            if (aVar.f6495a > 0 && aVar.f6497c > 0 && aVar.f6496b != null) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    public static void readTraceFile(String str, b bVar) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        IOException iOException;
        if (str == null || bVar == null) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        file.lastModified();
        file.length();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    while (true) {
                        Object[] objArrA = a(bufferedReader, patternCompile);
                        if (objArrA != null) {
                            String[] strArrSplit = objArrA[1].toString().split("\\s");
                            long j2 = Long.parseLong(strArrSplit[2]);
                            long time = simpleDateFormat.parse(strArrSplit[4] + " " + strArrSplit[5]).getTime();
                            Object[] objArrA2 = a(bufferedReader, patternCompile3);
                            if (objArrA2 != null) {
                                Matcher matcher = patternCompile3.matcher(objArrA2[1].toString());
                                matcher.find();
                                matcher.group(1);
                                if (bVar.a(j2, time, matcher.group(1))) {
                                    while (true) {
                                        Object[] objArrA3 = a(bufferedReader, patternCompile4, patternCompile2);
                                        if (objArrA3 != null) {
                                            if (objArrA3[0] != patternCompile4) {
                                                if (bVar.a(Long.parseLong(objArrA3[1].toString().split("\\s")[2]))) {
                                                    break;
                                                }
                                                try {
                                                    bufferedReader.close();
                                                    return;
                                                } catch (IOException e7) {
                                                    iOException = e7;
                                                    if (w.a(iOException)) {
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
                                                bVar.a(strSubstring, Integer.parseInt(strGroup2.substring(strGroup2.indexOf("=") + 1)), a(bufferedReader), b(bufferedReader));
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    try {
                                        bufferedReader.close();
                                        return;
                                    } catch (IOException e8) {
                                        iOException = e8;
                                        if (w.a(iOException)) {
                                            return;
                                        }
                                    }
                                }
                            } else {
                                try {
                                    bufferedReader.close();
                                    return;
                                } catch (IOException e9) {
                                    iOException = e9;
                                    if (w.a(iOException)) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            try {
                                bufferedReader.close();
                                return;
                            } catch (IOException e10) {
                                iOException = e10;
                                if (w.a(iOException)) {
                                    return;
                                }
                            }
                        }
                        iOException.printStackTrace();
                        return;
                    }
                } catch (Exception e11) {
                    e = e11;
                    Exception exc = e;
                    w.d("trace open fail:%s : %s", exc.getClass().getName(), exc.getMessage());
                    if (bufferedReader == null) {
                        return;
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        iOException = e12;
                        if (w.a(iOException)) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                th = th;
                if (bufferedReader != null) {
                    throw th;
                }
                try {
                    bufferedReader.close();
                    throw th;
                } catch (IOException e13) {
                    if (w.a(e13)) {
                        throw th;
                    }
                    e13.printStackTrace();
                    throw th;
                }
            }
        } catch (Exception e14) {
            e = e14;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            th = th;
            if (bufferedReader != null) {
                throw th;
            }
            bufferedReader.close();
            throw th;
        }
    }

    private static String a(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < 3; i3++) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return null;
            }
            stringBuffer.append(line.concat("\n"));
        }
        return stringBuffer.toString();
    }
}
