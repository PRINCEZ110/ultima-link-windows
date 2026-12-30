package com.bytedance.tools.codelocator.processer;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import com.bytedance.tools.codelocator.model.WActivity;
import com.bytedance.tools.codelocator.model.WApplication;
import com.bytedance.tools.codelocator.model.WFile;
import com.bytedance.tools.codelocator.model.WView;
import com.bytedance.tools.codelocator.response.b;
import java.io.File;
import java.util.List;
import m2.c;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface ICodeLocatorProcessor {
    void processActivity(WActivity wActivity, Context context);

    void processApplication(WApplication wApplication, Context context);

    void processFile(WFile wFile, File file);

    b processIntentAction(Context context, c cVar, String str);

    void processView(WView wView, View view);

    List<String> providerRegisterAction();
}
