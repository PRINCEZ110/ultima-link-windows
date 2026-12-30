package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.yscoco.kanha.R;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f1005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f1006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1007e;
    public Serializable f;

    public z(Set set, String str, String str2) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f1003a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f1005c = str;
        this.f1006d = str2;
        this.f1007e = w3.a.f10733a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
        this.f1004b = Collections.unmodifiableSet(hashSet);
    }

    public static boolean a(int[] iArr, int i3) {
        for (int i6 : iArr) {
            if (i6 == i3) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i3) {
        int iC = n3.c(context, R.attr.colorControlHighlight);
        int iB = n3.b(context, R.attr.colorButtonNormal);
        int[] iArr = n3.f899b;
        int[] iArr2 = n3.f901d;
        int iC2 = e0.a.c(iC, i3);
        return new ColorStateList(new int[][]{iArr, iArr2, n3.f900c, n3.f}, new int[]{iB, iC2, e0.a.c(iC, i3), i3});
    }

    public static LayerDrawable c(n2 n2Var, Context context, int i3) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i3);
        Drawable drawableC = n2Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = n2Var.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void e(Drawable drawable, int i3, PorterDuff.Mode mode) {
        int[] iArr = o1.f906a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = a0.f726b;
        }
        drawableMutate.setColorFilter(a0.c(i3, mode));
    }

    public ColorStateList d(Context context, int i3) {
        if (i3 == R.drawable.abc_edit_text_material) {
            return c0.e.c(context, R.color.abc_tint_edittext);
        }
        if (i3 == 2131165290) {
            return c0.e.c(context, R.color.abc_tint_switch_track);
        }
        if (i3 != R.drawable.abc_switch_thumb_material) {
            if (i3 == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, n3.c(context, R.attr.colorButtonNormal));
            }
            if (i3 == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i3 == R.drawable.abc_btn_colored_material) {
                return b(context, n3.c(context, R.attr.colorAccent));
            }
            if (i3 == 2131165285 || i3 == R.drawable.abc_spinner_textfield_background_material) {
                return c0.e.c(context, R.color.abc_tint_spinner);
            }
            if (a((int[]) this.f1004b, i3)) {
                return n3.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.f1007e, i3)) {
                return c0.e.c(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.f, i3)) {
                return c0.e.c(context, R.color.abc_tint_btn_checkable);
            }
            if (i3 == R.drawable.abc_seekbar_thumb_material) {
                return c0.e.c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = n3.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = n3.f899b;
            iArr2[0] = n3.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = n3.f902e;
            iArr2[1] = n3.c(context, R.attr.colorControlActivated);
            iArr[2] = n3.f;
            iArr2[2] = n3.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = n3.f899b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = n3.f902e;
            iArr2[1] = n3.c(context, R.attr.colorControlActivated);
            iArr[2] = n3.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int[], java.io.Serializable] */
    public z() {
        this.f1003a = new int[]{2131165300, 2131165298, 2131165224};
        this.f1004b = new int[]{2131165248, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f1005c = new int[]{2131165297, 2131165299, 2131165241, R.drawable.abc_text_cursor_material, 2131165294, 2131165295, 2131165296};
        this.f1006d = new int[]{2131165273, R.drawable.abc_cab_background_internal_bg, 2131165272};
        this.f1007e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }
}
