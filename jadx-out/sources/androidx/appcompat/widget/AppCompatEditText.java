package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatEditText extends EditText implements n0.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.core.widget.v f577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f578e;
    public b0 f;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    private b0 getSuperCaller() {
        if (this.f == null) {
            this.f = new b0(this);
        }
        return this.f;
    }

    @Override // n0.a0
    public final n0.j a(n0.j jVar) {
        return this.f577d.a(this, jVar);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.f574a;
        if (xVar != null) {
            xVar.a();
        }
        z0 z0Var = this.f575b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u3.f.W(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        x xVar = this.f574a;
        if (xVar != null) {
            return xVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        x xVar = this.f574a;
        if (xVar != null) {
            return xVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f575b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f575b.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        f0 f0Var;
        if (Build.VERSION.SDK_INT >= 28 || (f0Var = this.f576c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) f0Var.f773c;
        return textClassifier == null ? t0.a((TextView) f0Var.f772b) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i3;
        String[] strArrG;
        InputConnection dVar;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f575b.getClass();
        z0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        m2.a.E(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && (i3 = Build.VERSION.SDK_INT) <= 30 && (strArrG = n0.a1.g(this)) != null) {
            q0.b.c(editorInfo, strArrG);
            com.google.android.material.search.a aVar = new com.google.android.material.search.a(12, this);
            if (i3 >= 25) {
                dVar = new q0.c(inputConnectionOnCreateInputConnection, aVar);
            } else if (q0.b.b(editorInfo).length != 0) {
                dVar = new q0.d(inputConnectionOnCreateInputConnection, aVar);
            }
            inputConnectionOnCreateInputConnection = dVar;
        }
        return this.f578e.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && n0.a1.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = g0.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i3) {
        n0.g fVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31 || n0.a1.g(this) == null || !(i3 == 16908322 || i3 == 16908337)) {
            return super.onTextContextMenuItem(i3);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i6 >= 31) {
                fVar = new n0.f(primaryClip, 1);
            } else {
                n0.h hVar = new n0.h();
                hVar.f9098b = primaryClip;
                hVar.f9099c = 1;
                fVar = hVar;
            }
            fVar.f(i3 == 16908322 ? 0 : 1);
            n0.a1.k(this, fVar.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        x xVar = this.f574a;
        if (xVar != null) {
            xVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        x xVar = this.f574a;
        if (xVar != null) {
            xVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f575b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f575b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(u3.f.X(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        this.f578e.d(z4);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f578e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        x xVar = this.f574a;
        if (xVar != null) {
            xVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        x xVar = this.f574a;
        if (xVar != null) {
            xVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        z0 z0Var = this.f575b;
        z0Var.l(colorStateList);
        z0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        z0 z0Var = this.f575b;
        z0Var.m(mode);
        z0Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        z0 z0Var = this.f575b;
        if (z0Var != null) {
            z0Var.g(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        f0 f0Var;
        if (Build.VERSION.SDK_INT >= 28 || (f0Var = this.f576c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            f0Var.f773c = textClassifier;
        }
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        o3.a(context);
        n3.a(this, getContext());
        x xVar = new x(this);
        this.f574a = xVar;
        xVar.d(attributeSet, i3);
        z0 z0Var = new z0(this);
        this.f575b = z0Var;
        z0Var.f(attributeSet, i3);
        z0Var.b();
        f0 f0Var = new f0();
        f0Var.f772b = this;
        this.f576c = f0Var;
        this.f577d = new androidx.core.widget.v();
        f0 f0Var2 = new f0(this);
        this.f578e = f0Var2;
        f0Var2.b(attributeSet, i3);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerA = f0Var2.a(keyListener);
        if (keyListenerA == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerA);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }
}
