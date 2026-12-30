package i4;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b extends s0.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f8649q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Chip chip, Chip chip2) {
        super(chip2);
        this.f8649q = chip;
    }

    @Override // s0.b
    public final int n(float f, float f3) {
        Rect rect = Chip.f4200x;
        Chip chip = this.f8649q;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f, f3)) ? 1 : 0;
    }

    @Override // s0.b
    public final void o(ArrayList arrayList) {
        d dVar;
        arrayList.add(0);
        Rect rect = Chip.f4200x;
        Chip chip = this.f8649q;
        if (!chip.d() || (dVar = chip.f4203e) == null || !dVar.K || chip.f4205h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // s0.b
    public final boolean s(int i3, int i6, Bundle bundle) {
        boolean z4 = false;
        if (i6 == 16) {
            Chip chip = this.f8649q;
            if (i3 == 0) {
                return chip.performClick();
            }
            if (i3 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f4205h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z4 = true;
                }
                if (chip.f4216t) {
                    chip.f4215s.x(1, 1);
                }
            }
        }
        return z4;
    }

    @Override // s0.b
    public final void t(o0.h hVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
        Chip chip = this.f8649q;
        d dVar = chip.f4203e;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.Q);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        hVar.h(chip.getAccessibilityClassName());
        hVar.r(chip.getText());
    }

    @Override // s0.b
    public final void u(int i3, o0.h hVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
        if (i3 != 1) {
            hVar.j("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f4200x);
            return;
        }
        Chip chip = this.f8649q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            hVar.j(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            hVar.j(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        hVar.b(o0.g.f9365g);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }

    @Override // s0.b
    public final void v(int i3, boolean z4) {
        if (i3 == 1) {
            Chip chip = this.f8649q;
            chip.f4210n = z4;
            chip.refreshDrawableState();
        }
    }
}
