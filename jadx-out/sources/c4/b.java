package c4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BadgeState$State f2890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BadgeState$State f2891b = new BadgeState$State();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2894e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f2895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f2897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2899k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2900l;

    public b(Context context, BadgeState$State badgeState$State) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        BadgeState$State badgeState$State2 = badgeState$State == null ? new BadgeState$State() : badgeState$State;
        int i3 = badgeState$State2.f3987a;
        if (i3 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i3);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e7) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i3));
                notFoundException.initCause(e7);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayM = d0.m(context, attributeSet, z3.a.f11164c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f2892c = typedArrayM.getDimensionPixelSize(3, -1);
        this.f2897i = typedArrayM.getDimensionPixelSize(8, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.f2898j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f2899k = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f2893d = typedArrayM.getDimensionPixelSize(11, -1);
        this.f2894e = typedArrayM.getDimension(9, resources.getDimension(R.dimen.m3_badge_size));
        this.f2895g = typedArrayM.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayM.getDimension(2, resources.getDimension(R.dimen.m3_badge_size));
        this.f2896h = typedArrayM.getDimension(10, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f2900l = typedArrayM.getInt(19, 1);
        BadgeState$State badgeState$State3 = this.f2891b;
        int i6 = badgeState$State2.f3994i;
        badgeState$State3.f3994i = i6 == -2 ? 255 : i6;
        CharSequence charSequence = badgeState$State2.m;
        badgeState$State3.m = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        BadgeState$State badgeState$State4 = this.f2891b;
        int i7 = badgeState$State2.f3998n;
        badgeState$State4.f3998n = i7 == 0 ? R.plurals.mtrl_badge_content_description : i7;
        int i8 = badgeState$State2.f3999o;
        badgeState$State4.f3999o = i8 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i8;
        Boolean bool = badgeState$State2.f4001q;
        badgeState$State4.f4001q = Boolean.valueOf(bool == null || bool.booleanValue());
        BadgeState$State badgeState$State5 = this.f2891b;
        int i9 = badgeState$State2.f3996k;
        badgeState$State5.f3996k = i9 == -2 ? typedArrayM.getInt(17, 4) : i9;
        int i10 = badgeState$State2.f3995j;
        if (i10 != -2) {
            this.f2891b.f3995j = i10;
        } else if (typedArrayM.hasValue(18)) {
            this.f2891b.f3995j = typedArrayM.getInt(18, 0);
        } else {
            this.f2891b.f3995j = -1;
        }
        BadgeState$State badgeState$State6 = this.f2891b;
        Integer num = badgeState$State2.f3991e;
        badgeState$State6.f3991e = Integer.valueOf(num == null ? typedArrayM.getResourceId(4, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        BadgeState$State badgeState$State7 = this.f2891b;
        Integer num2 = badgeState$State2.f;
        badgeState$State7.f = Integer.valueOf(num2 == null ? typedArrayM.getResourceId(5, 0) : num2.intValue());
        BadgeState$State badgeState$State8 = this.f2891b;
        Integer num3 = badgeState$State2.f3992g;
        badgeState$State8.f3992g = Integer.valueOf(num3 == null ? typedArrayM.getResourceId(12, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        BadgeState$State badgeState$State9 = this.f2891b;
        Integer num4 = badgeState$State2.f3993h;
        badgeState$State9.f3993h = Integer.valueOf(num4 == null ? typedArrayM.getResourceId(13, 0) : num4.intValue());
        BadgeState$State badgeState$State10 = this.f2891b;
        Integer num5 = badgeState$State2.f3988b;
        badgeState$State10.f3988b = Integer.valueOf(num5 == null ? f.q(context, typedArrayM, 0).getDefaultColor() : num5.intValue());
        BadgeState$State badgeState$State11 = this.f2891b;
        Integer num6 = badgeState$State2.f3990d;
        badgeState$State11.f3990d = Integer.valueOf(num6 == null ? typedArrayM.getResourceId(6, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = badgeState$State2.f3989c;
        if (num7 != null) {
            this.f2891b.f3989c = num7;
        } else if (typedArrayM.hasValue(7)) {
            this.f2891b.f3989c = Integer.valueOf(f.q(context, typedArrayM, 7).getDefaultColor());
        } else {
            int iIntValue = this.f2891b.f3990d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, z3.a.f11167d0);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListQ = f.q(context, typedArrayObtainStyledAttributes, 3);
            f.q(context, typedArrayObtainStyledAttributes, 4);
            f.q(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i11 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i11, 0);
            typedArrayObtainStyledAttributes.getString(i11);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            f.q(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, z3.a.I);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f2891b.f3989c = Integer.valueOf(colorStateListQ.getDefaultColor());
        }
        BadgeState$State badgeState$State12 = this.f2891b;
        Integer num8 = badgeState$State2.f4000p;
        badgeState$State12.f4000p = Integer.valueOf(num8 == null ? typedArrayM.getInt(1, 8388661) : num8.intValue());
        BadgeState$State badgeState$State13 = this.f2891b;
        Integer num9 = badgeState$State2.f4002r;
        badgeState$State13.f4002r = Integer.valueOf(num9 == null ? typedArrayM.getDimensionPixelOffset(15, 0) : num9.intValue());
        BadgeState$State badgeState$State14 = this.f2891b;
        Integer num10 = badgeState$State2.f4003s;
        badgeState$State14.f4003s = Integer.valueOf(num10 == null ? typedArrayM.getDimensionPixelOffset(20, 0) : num10.intValue());
        BadgeState$State badgeState$State15 = this.f2891b;
        Integer num11 = badgeState$State2.f4004t;
        badgeState$State15.f4004t = Integer.valueOf(num11 == null ? typedArrayM.getDimensionPixelOffset(16, badgeState$State15.f4002r.intValue()) : num11.intValue());
        BadgeState$State badgeState$State16 = this.f2891b;
        Integer num12 = badgeState$State2.f4005u;
        badgeState$State16.f4005u = Integer.valueOf(num12 == null ? typedArrayM.getDimensionPixelOffset(21, badgeState$State16.f4003s.intValue()) : num12.intValue());
        BadgeState$State badgeState$State17 = this.f2891b;
        Integer num13 = badgeState$State2.f4006v;
        badgeState$State17.f4006v = Integer.valueOf(num13 == null ? 0 : num13.intValue());
        BadgeState$State badgeState$State18 = this.f2891b;
        Integer num14 = badgeState$State2.f4007w;
        badgeState$State18.f4007w = Integer.valueOf(num14 != null ? num14.intValue() : 0);
        typedArrayM.recycle();
        Locale locale = badgeState$State2.f3997l;
        if (locale == null) {
            this.f2891b.f3997l = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f2891b.f3997l = locale;
        }
        this.f2890a = badgeState$State2;
    }

    public final boolean a() {
        return this.f2891b.f3995j != -1;
    }
}
