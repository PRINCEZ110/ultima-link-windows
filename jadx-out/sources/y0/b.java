package y0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import androidx.emoji2.text.k;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f10805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y4.f f10806b;

    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        y4.f fVar = new y4.f(24);
        super(inputConnection, false);
        this.f10805a = editText;
        this.f10806b = fVar;
        if (k.f1589j != null) {
            k kVarA = k.a();
            if (kVarA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            androidx.emoji2.text.f fVar2 = kVarA.f1594e;
            fVar2.getClass();
            Bundle bundle = editorInfo.extras;
            x0.b bVar = (x0.b) fVar2.f1584c.f1625a;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f9094d).getInt(iA + bVar.f9091a) : 0);
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i3, int i6) {
        Editable editableText = this.f10805a.getEditableText();
        this.f10806b.getClass();
        return y4.f.p(this, editableText, i3, i6, false) || super.deleteSurroundingText(i3, i6);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i3, int i6) {
        Editable editableText = this.f10805a.getEditableText();
        this.f10806b.getClass();
        return y4.f.p(this, editableText, i3, i6, true) || super.deleteSurroundingTextInCodePoints(i3, i6);
    }
}
