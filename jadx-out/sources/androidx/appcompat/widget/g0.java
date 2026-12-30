package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        n0.g fVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                fVar = new n0.f(clipData, 3);
            } else {
                n0.h hVar = new n0.h();
                hVar.f9098b = clipData;
                hVar.f9099c = 3;
                fVar = hVar;
            }
            n0.a1.k(textView, fVar.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        n0.g fVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            fVar = new n0.f(clipData, 3);
        } else {
            n0.h hVar = new n0.h();
            hVar.f9098b = clipData;
            hVar.f9099c = 3;
            fVar = hVar;
        }
        n0.a1.k(view, fVar.build());
        return true;
    }
}
