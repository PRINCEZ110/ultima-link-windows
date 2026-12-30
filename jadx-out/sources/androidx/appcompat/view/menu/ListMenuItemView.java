package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.u0;
import com.bluetrum.fota.OtaConstants;
import com.yscoco.kanha.R;
import e.a;
import j.k;
import j.m;
import j.y;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements y, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f477e;
    public TextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f483l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f487q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f486p == null) {
            this.f486p = LayoutInflater.from(getContext());
        }
        return this.f486p;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.f478g;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f479h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f479h.getLayoutParams();
        rect.top = this.f479h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // j.y
    public final void b(m mVar) {
        boolean z4;
        int i3;
        String string;
        boolean z6;
        this.f473a = mVar;
        boolean zIsVisible = mVar.isVisible();
        k kVar = mVar.f8797n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(mVar.f8790e);
        setCheckable(mVar.isCheckable());
        if (kVar.o()) {
            if ((kVar.n() ? mVar.f8794j : mVar.f8792h) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        kVar.n();
        if (z4) {
            m mVar2 = this.f473a;
            k kVar2 = mVar2.f8797n;
            if (kVar2.o()) {
                if ((kVar2.n() ? mVar2.f8794j : mVar2.f8792h) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else {
                z6 = false;
            }
            i3 = z6 ? 0 : 8;
        }
        if (i3 == 0) {
            TextView textView = this.f;
            m mVar3 = this.f473a;
            k kVar3 = mVar3.f8797n;
            Context context = kVar3.f8761a;
            char c2 = kVar3.n() ? mVar3.f8794j : mVar3.f8792h;
            if (c2 == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i6 = kVar3.n() ? mVar3.f8795k : mVar3.f8793i;
                m.c(sb, i6, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                m.c(sb, i6, OtaConstants.DEFAULT_BLOCK_SIZE, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                m.c(sb, i6, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                m.c(sb, i6, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                m.c(sb, i6, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                m.c(sb, i6, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (c2 == '\b') {
                    sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c2 == '\n') {
                    sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c2 != ' ') {
                    sb.append(c2);
                } else {
                    sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f.getVisibility() != i3) {
            this.f.setVisibility(i3);
        }
        setIcon(mVar.getIcon());
        setEnabled(mVar.isEnabled());
        setSubMenuArrowVisible(mVar.hasSubMenu());
        setContentDescription(mVar.f8800q);
    }

    @Override // j.y
    public m getItemData() {
        return this.f473a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = a1.f9068a;
        i0.q(this, this.f481j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f476d = textView;
        int i3 = this.f482k;
        if (i3 != -1) {
            textView.setTextAppearance(this.f483l, i3);
        }
        this.f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f478g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f484n);
        }
        this.f479h = (ImageView) findViewById(R.id.group_divider);
        this.f480i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        if (this.f474b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f474b.getLayoutParams();
            int i7 = layoutParams.height;
            if (i7 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i7;
            }
        }
        super.onMeasure(i3, i6);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        View view;
        if (!z4 && this.f475c == null && this.f477e == null) {
            return;
        }
        if ((this.f473a.f8807x & 4) != 0) {
            if (this.f475c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f475c = radioButton;
                LinearLayout linearLayout = this.f480i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f475c;
            view = this.f477e;
        } else {
            if (this.f477e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f477e = checkBox;
                LinearLayout linearLayout2 = this.f480i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f477e;
            view = this.f475c;
        }
        if (z4) {
            compoundButton.setChecked(this.f473a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f477e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f475c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if ((this.f473a.f8807x & 4) != 0) {
            if (this.f475c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f475c = radioButton;
                LinearLayout linearLayout = this.f480i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f475c;
        } else {
            if (this.f477e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f477e = checkBox;
                LinearLayout linearLayout2 = this.f480i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f477e;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.f487q = z4;
        this.m = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f479h;
        if (imageView != null) {
            imageView.setVisibility((this.f485o || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        k kVar = this.f473a.f8797n;
        boolean z4 = this.f487q;
        if (z4 || this.m) {
            ImageView imageView = this.f474b;
            if (imageView == null && drawable == null && !this.m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f474b = imageView2;
                LinearLayout linearLayout = this.f480i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.m) {
                this.f474b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f474b;
            if (!z4) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f474b.getVisibility() != 0) {
                this.f474b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f476d.getVisibility() != 8) {
                this.f476d.setVisibility(8);
            }
        } else {
            this.f476d.setText(charSequence);
            if (this.f476d.getVisibility() != 0) {
                this.f476d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet);
        u0 u0VarJ = u0.J(getContext(), attributeSet, a.f8364t, i3);
        this.f481j = u0VarJ.y(5);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        this.f482k = typedArray.getResourceId(1, -1);
        this.m = typedArray.getBoolean(7, false);
        this.f483l = context;
        this.f484n = u0VarJ.y(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f485o = typedArrayObtainStyledAttributes.hasValue(0);
        u0VarJ.L();
        typedArrayObtainStyledAttributes.recycle();
    }
}
