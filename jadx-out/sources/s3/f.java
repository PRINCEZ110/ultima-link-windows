package s3;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f10135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f10136b;

    static {
        Locale locale = Locale.ROOT;
        f10135a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f10136b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}
