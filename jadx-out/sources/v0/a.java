package v0;

import android.view.View;
import android.view.WindowInsets;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnApplyWindowInsetsListener {
    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        DrawerLayout drawerLayout = (DrawerLayout) view;
        boolean z4 = false;
        boolean z6 = windowInsets.getSystemWindowInsetTop() > 0;
        drawerLayout.f1569w = windowInsets;
        drawerLayout.f1570x = z6;
        if (!z6 && drawerLayout.getBackground() == null) {
            z4 = true;
        }
        drawerLayout.setWillNotDraw(z4);
        drawerLayout.requestLayout();
        return windowInsets.consumeSystemWindowInsets();
    }
}
