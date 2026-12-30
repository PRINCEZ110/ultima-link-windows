package androidx.appcompat.widget;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class w2 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f976b;

    public /* synthetic */ w2(int i3, Object obj) {
        this.f975a = i3;
        this.f976b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        c4.a aVar;
        switch (this.f975a) {
            case 0:
                SearchView searchView = (SearchView) this.f976b;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.f654p;
                View view2 = searchView.f662x;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.f656r.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean zA = g4.a(searchView);
                    int dimensionPixelSize = searchView.M ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    searchAutoComplete.setDropDownHorizontalOffset(zA ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                }
                break;
            case 1:
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f976b;
                ImageView imageView = navigationBarItemView.m;
                if (imageView.getVisibility() == 0 && (aVar = navigationBarItemView.D) != null) {
                    Rect rect2 = new Rect();
                    imageView.getDrawingRect(rect2);
                    aVar.setBounds(rect2);
                    aVar.f(imageView, null);
                    break;
                }
                break;
            default:
                e5.a aVar2 = (e5.a) this.f976b;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                aVar2.I = iArr[0];
                view.getWindowVisibleDisplayFrame(aVar2.C);
                break;
        }
    }
}
