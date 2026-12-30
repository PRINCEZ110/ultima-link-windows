package a3;

import android.bluetooth.BluetoothDevice;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.umeng.commonsdk.debug.UMLogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static float a(float f, float f3, float f7, float f8) {
        return ((f - f3) * f7) + f8;
    }

    public static int b(char c2, ArrayList arrayList, int i3, int i6) {
        arrayList.add(String.valueOf(c2));
        return i3 + i6;
    }

    public static AttrBean c(byte b3) {
        AttrBean attrBean = new AttrBean();
        attrBean.setType(b3);
        return attrBean;
    }

    public static ClassCastException d(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String e(int i3, String str) {
        return str + i3;
    }

    public static String f(int i3, String str, String str2) {
        return str + i3 + str2;
    }

    public static String g(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(String str, StringBuilder sb) {
        sb.append(UMLogUtils.makeUrl(str));
        return sb.toString();
    }

    public static String k(StringBuilder sb, int i3, char c2) {
        sb.append(i3);
        sb.append(c2);
        return sb.toString();
    }

    public static String l(StringBuilder sb, int i3, String str) {
        sb.append(i3);
        sb.append(str);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String n(StringBuilder sb, boolean z4, char c2) {
        sb.append(z4);
        sb.append(c2);
        return sb.toString();
    }

    public static String o(byte[] bArr, StringBuilder sb, char c2) {
        sb.append(CHexConver.byte2HexStr(bArr));
        sb.append(c2);
        return sb.toString();
    }

    public static StringBuilder p(int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i3);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder r(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void s(int i3, String str, String str2, OnRcspActionCallback onRcspActionCallback, BluetoothDevice bluetoothDevice) {
        CommonUtil.callbackErrorEvent(str, str2, onRcspActionCallback, bluetoothDevice, new BaseError(i3));
    }

    public static void t(String str, Exception exc, String str2) {
        Log.e(str2, str + exc);
    }

    public static void u(String str, String str2, Throwable th) {
        Log.e(str2, str + th);
    }

    public static void v(String str, boolean z4, String str2, String str3) {
        JL_Log.d(str2, str3, str + z4);
    }

    public static void w(Throwable th, StringBuilder sb, String str) {
        sb.append(Log.getStackTraceString(th));
        Log.d(str, sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(okio.f fVar) throws Exception {
        boolean zIsTerminated;
        if (fVar instanceof AutoCloseable) {
            fVar.close();
            return;
        }
        if (!(fVar instanceof ExecutorService)) {
            if (fVar instanceof TypedArray) {
                ((TypedArray) fVar).recycle();
                return;
            } else if (fVar instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) fVar).release();
                return;
            } else {
                if (!(fVar instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) fVar).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) fVar;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z4 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z4) {
                    executorService.shutdownNow();
                    z4 = true;
                }
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public static String y(String str, String str2) {
        return str + str2;
    }
}
