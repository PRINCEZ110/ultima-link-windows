package l0;

import android.text.SpannableStringBuilder;
import androidx.appcompat.app.q0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f8916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f8917e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8918a;

    static {
        q0 q0Var = g.f8926c;
        f8914b = Character.toString((char) 8206);
        f8915c = Character.toString((char) 8207);
        f8916d = new b(false);
        f8917e = new b(true);
    }

    public b(boolean z4) {
        q0 q0Var = g.f8924a;
        this.f8918a = z4;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f8912c = 0;
        int i3 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = aVar.f8912c;
            if (i8 < aVar.f8911b && i3 == 0) {
                CharSequence charSequence2 = aVar.f8910a;
                char cCharAt = charSequence2.charAt(i8);
                aVar.f8913d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.f8912c);
                    aVar.f8912c = Character.charCount(iCodePointAt) + aVar.f8912c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.f8912c++;
                    char c2 = aVar.f8913d;
                    directionality = c2 < 1792 ? a.f8909e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i7 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i7++;
                                i6 = -1;
                                continue;
                            case 16:
                            case 17:
                                i7++;
                                i6 = 1;
                                continue;
                            case 18:
                                i7--;
                                i6 = 0;
                                continue;
                        }
                    }
                } else if (i7 == 0) {
                    return -1;
                }
                i3 = i7;
            }
        }
        if (i3 != 0) {
            if (i6 == 0) {
                while (aVar.f8912c > 0) {
                    switch (aVar.a()) {
                        case 14:
                        case 15:
                            if (i3 == i7) {
                                return -1;
                            }
                            i7--;
                            break;
                        case 16:
                        case 17:
                            if (i3 == i7) {
                                return 1;
                            }
                            i7--;
                            break;
                        case 18:
                            i7++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i6;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f8912c = aVar.f8911b;
        int i3 = 0;
        while (true) {
            int i6 = i3;
            while (aVar.f8912c > 0) {
                byte bA = aVar.a();
                if (bA == 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                    if (i6 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i3 == 0) {
                        return 1;
                    }
                    if (i6 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i6 == i3) {
                                return -1;
                            }
                            i3--;
                            break;
                        case 16:
                        case 17:
                            if (i6 == i3) {
                                return 1;
                            }
                            i3--;
                            break;
                        case 18:
                            i3++;
                            break;
                        default:
                            if (i6 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        q0 q0Var = g.f8926c;
        if (charSequence == null) {
            return null;
        }
        boolean zC = q0Var.c(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zC2 = (zC ? g.f8925b : g.f8924a).c(charSequence, charSequence.length());
        String str2 = "";
        String str3 = f8915c;
        String str4 = f8914b;
        boolean z4 = this.f8918a;
        if (z4 || !(zC2 || a(charSequence) == 1)) {
            str = (!z4 || (zC2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zC != z4) {
            spannableStringBuilder.append(zC ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zC3 = (zC ? g.f8925b : g.f8924a).c(charSequence, charSequence.length());
        if (!z4 && (zC3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z4 && (!zC3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
