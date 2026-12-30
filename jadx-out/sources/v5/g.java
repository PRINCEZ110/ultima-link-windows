package v5;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends f {
    public static boolean x0(String str, String str2) {
        return str.indexOf(str2, 0) >= 0;
    }

    public static boolean y0(String str, String str2) {
        s5.d.e(str, "<this>");
        s5.d.e(str2, "prefix");
        return str.startsWith(str2);
    }

    public static String z0(String str) {
        s5.d.e(str, "<this>");
        s5.d.e(str, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, str.length() - 1);
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        s5.d.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
