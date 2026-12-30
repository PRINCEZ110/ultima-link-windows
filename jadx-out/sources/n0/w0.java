package n0;

import android.view.ContentInfo;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static j b(View view, j jVar) {
        ContentInfo contentInfoA = jVar.a();
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoA);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoA ? jVar : new j(new f(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, z zVar) {
        if (zVar == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new x0(zVar));
        }
    }
}
