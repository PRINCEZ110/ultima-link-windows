package s2;

import a3.n;
import com.yscoco.lib.util.LicenseUtil;
import r2.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b, r2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f10128a = {"京", "津", "冀", "晋", "蒙", "辽", "吉", "黑", "沪", "苏", "浙", "皖", "闽", "赣", "鲁", "豫", "鄂", "湘", "粤", "桂", "琼", "渝", "川", "贵", "云", "藏", "陕", "甘", "青", "宁", "新"};

    @Override // r2.a
    public String a(int i3) {
        return n.e(i3, i3 < 10 ? "0" : "");
    }

    @Override // r2.a
    public String b(int i3) {
        if (i3 < 1000) {
            i3 += LicenseUtil.VALIDATE_LINE;
        }
        return n.e(i3, "");
    }

    @Override // r2.a
    public String c(int i3) {
        return n.e(i3, i3 < 10 ? "0" : "");
    }
}
