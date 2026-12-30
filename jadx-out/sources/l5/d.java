package l5;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends o3.e {
    public static void a0(int i3, int i6, int i7, Object[] objArr, Object[] objArr2) {
        s5.d.e(objArr, "<this>");
        s5.d.e(objArr2, "destination");
        System.arraycopy(objArr, i6, objArr2, i3, i7 - i6);
    }

    public static String b0(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int length = objArr.length;
        int i3 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = objArr[i6];
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        s5.d.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }
}
