package n0;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b2 extends a2 {
    public b2(g2 g2Var, WindowInsets windowInsets) {
        super(g2Var, windowInsets);
    }

    @Override // n0.e2
    public g2 a() {
        return g2.h(null, this.f9164c.consumeDisplayCutout());
    }

    @Override // n0.e2
    public l e() {
        DisplayCutout displayCutout = this.f9164c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new l(displayCutout);
    }

    @Override // n0.z1, n0.e2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return Objects.equals(this.f9164c, b2Var.f9164c) && Objects.equals(this.f9167g, b2Var.f9167g);
    }

    @Override // n0.e2
    public int hashCode() {
        return this.f9164c.hashCode();
    }
}
