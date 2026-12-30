package n0;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f9076c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f9077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f9078b;

    public c() {
        this(f9076c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f9077a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public a2.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderA = b.a(this.f9077a, view);
        if (accessibilityNodeProviderA != null) {
            return new a2.c(21, accessibilityNodeProviderA);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f9077a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, o0.h hVar) {
        this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f9077a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f9077a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i3, Bundle bundle) {
        boolean zB;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z4 = false;
        int i6 = 0;
        while (true) {
            if (i6 < list.size()) {
                o0.g gVar = (o0.g) list.get(i6);
                if (gVar.a() == i3) {
                    Class cls = gVar.f9375c;
                    o0.t tVar = gVar.f9376d;
                    if (tVar != null) {
                        if (cls != null) {
                            try {
                                if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            } catch (Exception e7) {
                                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e7);
                            }
                        }
                        zB = tVar.b(view);
                        break;
                    }
                } else {
                    i6++;
                }
            }
            zB = false;
            break;
        }
        if (!zB) {
            zB = b.b(this.f9077a, view, i3, bundle);
        }
        if (zB || i3 != R.id.accessibility_action_clickable_span || bundle == null) {
            return zB;
        }
        int i7 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i7)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i8 = 0; clickableSpanArr != null && i8 < clickableSpanArr.length; i8++) {
                if (clickableSpan.equals(clickableSpanArr[i8])) {
                    clickableSpan.onClick(view);
                    z4 = true;
                    break;
                }
            }
        }
        return z4;
    }

    public void h(View view, int i3) {
        this.f9077a.sendAccessibilityEvent(view, i3);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f9077a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public c(View.AccessibilityDelegate accessibilityDelegate) {
        this.f9077a = accessibilityDelegate;
        this.f9078b = new a(this);
    }
}
