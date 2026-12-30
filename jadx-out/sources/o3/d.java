package o3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import b2.m;
import com.blankj.utilcode.util.r;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f9400c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f9401d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f9402e = false;
    public static int f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f9403g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static h f9407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static i f9408l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9409a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadLocal f9404h = new ThreadLocal();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f9405i = new r(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z2.e f9406j = new z2.e(19);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y4.f f9399b = new y4.f(20);

    public d(Context context) {
        this.f9409a = context;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0261  */
    /* JADX WARN: Code duplicated, block: B:117:0x0267  */
    /* JADX WARN: Code duplicated, block: B:120:0x0270  */
    /* JADX WARN: Code duplicated, block: B:125:0x0281 A[Catch: all -> 0x0085, TryCatch #4 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a5, B:102:0x020d, B:103:0x0214, B:106:0x0217, B:107:0x0218, B:108:0x021f, B:125:0x0281, B:126:0x0292, B:109:0x0220, B:111:0x023e, B:113:0x024d, B:123:0x0279, B:124:0x0280, B:127:0x0293, B:128:0x02bf), top: B:147:0x004b, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #4 {all -> 0x0085, blocks: (B:7:0x004b, B:11:0x007f, B:18:0x008b, B:21:0x0091, B:24:0x00a5, B:102:0x020d, B:103:0x0214, B:106:0x0217, B:107:0x0218, B:108:0x021f, B:125:0x0281, B:126:0x0292, B:109:0x0220, B:111:0x023e, B:113:0x024d, B:123:0x0279, B:124:0x0280, B:127:0x0293, B:128:0x02bf), top: B:147:0x004b, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0 A[Catch: all -> 0x0201, TryCatch #2 {, blocks: (B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a), top: B:146:0x00aa, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TRY_ENTER, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TRY_ENTER, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0159 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0164 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0183 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0196 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x019e A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01af A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01b9 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ca A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01e9 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01f1 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9 A[Catch: all -> 0x0118, DynamiteModule$LoadingException -> 0x011b, RemoteException -> 0x011e, TryCatch #8 {RemoteException -> 0x011e, DynamiteModule$LoadingException -> 0x011b, all -> 0x0118, blocks: (B:26:0x00a9, B:32:0x00b5, B:34:0x00bc, B:35:0x00d7, B:39:0x00dd, B:41:0x00e5, B:43:0x00e9, B:44:0x00f7, B:51:0x0102, B:59:0x0136, B:61:0x013e, B:63:0x0146, B:64:0x014d, B:58:0x0121, B:67:0x0150, B:68:0x0151, B:69:0x0158, B:70:0x0159, B:71:0x0160, B:74:0x0163, B:75:0x0164, B:77:0x0183, B:79:0x0196, B:81:0x019e, B:87:0x01da, B:89:0x01e0, B:90:0x01e9, B:91:0x01f0, B:82:0x01af, B:83:0x01b6, B:85:0x01b9, B:86:0x01ca, B:92:0x01f1, B:93:0x01f8, B:94:0x01f9, B:95:0x0200, B:101:0x020c, B:36:0x00d8, B:37:0x00da, B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a, B:45:0x00f8, B:49:0x00ff), top: B:151:0x00a9, inners: #1, #2, #8 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0203 A[Catch: all -> 0x0201, TRY_ENTER, TryCatch #2 {, blocks: (B:27:0x00aa, B:29:0x00b0, B:30:0x00b2, B:98:0x0203, B:99:0x020a), top: B:146:0x00aa, outer: #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x0281, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0164, please report this as an issue */
    public static d a(Context context, y4.f fVar, String str) throws Throwable {
        long j2;
        d dVar;
        int i3;
        Boolean bool;
        h hVarE;
        int i6;
        n3.b bVarH;
        Object objH;
        d dVar2;
        g gVar;
        i iVar;
        g gVar2;
        boolean z4;
        n3.b bVarH2;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$LoadingException("null application Context");
        }
        ThreadLocal threadLocal = f9404h;
        g gVar3 = (g) threadLocal.get();
        g gVar4 = new g();
        threadLocal.set(gVar4);
        r rVar = f9405i;
        Long l6 = (Long) rVar.get();
        long jLongValue = l6.longValue();
        try {
            rVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
            c cVarS = fVar.s(context, str, f9406j);
            j2 = jLongValue;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + cVarS.f9396a + " and remote module " + str + ":" + cVarS.f9397b);
                int i7 = cVarS.f9398c;
                if (i7 != 0) {
                    if (i7 != -1) {
                        if (i7 == 1 || cVarS.f9397b != 0) {
                            if (i7 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                dVar = new d(applicationContext);
                            } else {
                                if (i7 == 1) {
                                    throw new DynamiteModule$LoadingException("VersionPolicy returned invalid code:" + i7);
                                }
                                try {
                                    i3 = cVarS.f9397b;
                                    try {
                                        synchronized (d.class) {
                                            if (d(context)) {
                                                throw new DynamiteModule$LoadingException("Remote loading disabled");
                                            }
                                            bool = f9400c;
                                        }
                                        if (bool != null) {
                                            throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                            synchronized (d.class) {
                                                iVar = f9408l;
                                            }
                                            if (iVar != null) {
                                                throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                            }
                                            gVar2 = (g) threadLocal.get();
                                            if (gVar2 != null || gVar2.f9415a == null) {
                                                throw new DynamiteModule$LoadingException("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = gVar2.f9415a;
                                            new n3.d(null);
                                            synchronized (d.class) {
                                                z4 = f >= 2;
                                            }
                                            if (z4) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                bVarH2 = iVar.i(new n3.d(applicationContext2), str, i3, new n3.d(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                bVarH2 = iVar.h(new n3.d(applicationContext2), str, i3, new n3.d(cursor2));
                                            }
                                            Context context2 = (Context) n3.d.h(bVarH2);
                                            if (context2 == null) {
                                                throw new DynamiteModule$LoadingException("Failed to get module context");
                                            }
                                            dVar2 = new d(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                            hVarE = e(context);
                                            if (hVarE != null) {
                                                throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel parcelA = hVarE.a(hVarE.f(), 6);
                                            i6 = parcelA.readInt();
                                            parcelA.recycle();
                                            if (i6 >= 3) {
                                                gVar = (g) threadLocal.get();
                                                if (gVar != null) {
                                                    throw new DynamiteModule$LoadingException("No cached result cursor holder");
                                                }
                                                bVarH = hVarE.i(new n3.d(context), str, i3, new n3.d(gVar.f9415a));
                                            } else if (i6 == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                bVarH = hVarE.j(new n3.d(context), str, i3);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                bVarH = hVarE.h(new n3.d(context), str, i3);
                                            }
                                            objH = n3.d.h(bVarH);
                                            if (objH != null) {
                                                throw new DynamiteModule$LoadingException("Failed to load remote module.");
                                            }
                                            dVar2 = new d((Context) objH);
                                        }
                                        dVar = dVar2;
                                    } catch (RemoteException e7) {
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", e7);
                                    } catch (DynamiteModule$LoadingException e8) {
                                        throw e8;
                                    } catch (Throwable th) {
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", th);
                                    }
                                } catch (DynamiteModule$LoadingException e9) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e9.getMessage());
                                    int i8 = cVarS.f9396a;
                                    if (i8 != 0) {
                                        m mVar = new m();
                                        mVar.f2621a = i8;
                                        if (fVar.s(context, str, mVar).f9398c == -1) {
                                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                            dVar = new d(applicationContext);
                                        }
                                    }
                                    throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e9);
                                }
                            }
                            if (j2 == 0) {
                                f9405i.remove();
                            } else {
                                f9405i.set(l6);
                            }
                            cursor = gVar4.f9415a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f9404h.set(gVar3);
                            return dVar;
                        }
                    } else if (cVarS.f9396a != 0) {
                        i7 = -1;
                        if (i7 == 1) {
                        }
                        if (i7 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            dVar = new d(applicationContext);
                        } else {
                            if (i7 == 1) {
                                throw new DynamiteModule$LoadingException("VersionPolicy returned invalid code:" + i7);
                            }
                            i3 = cVarS.f9397b;
                            synchronized (d.class) {
                                if (d(context)) {
                                    throw new DynamiteModule$LoadingException("Remote loading disabled");
                                }
                                bool = f9400c;
                                if (bool != null) {
                                    throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.");
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                    synchronized (d.class) {
                                        iVar = f9408l;
                                        if (iVar != null) {
                                            throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.");
                                        }
                                        gVar2 = (g) threadLocal.get();
                                        if (gVar2 != null) {
                                        }
                                        throw new DynamiteModule$LoadingException("No result cursor");
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i3);
                                hVarE = e(context);
                                if (hVarE != null) {
                                    throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.");
                                }
                                Parcel parcelA2 = hVarE.a(hVarE.f(), 6);
                                i6 = parcelA2.readInt();
                                parcelA2.recycle();
                                if (i6 >= 3) {
                                    gVar = (g) threadLocal.get();
                                    if (gVar != null) {
                                        throw new DynamiteModule$LoadingException("No cached result cursor holder");
                                    }
                                    bVarH = hVarE.i(new n3.d(context), str, i3, new n3.d(gVar.f9415a));
                                } else if (i6 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    bVarH = hVarE.j(new n3.d(context), str, i3);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    bVarH = hVarE.h(new n3.d(context), str, i3);
                                }
                                objH = n3.d.h(bVarH);
                                if (objH != null) {
                                    throw new DynamiteModule$LoadingException("Failed to load remote module.");
                                }
                                dVar2 = new d((Context) objH);
                                dVar = dVar2;
                            }
                        }
                        if (j2 == 0) {
                            f9405i.remove();
                        } else {
                            f9405i.set(l6);
                        }
                        cursor = gVar4.f9415a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f9404h.set(gVar3);
                        return dVar;
                    }
                }
                throw new DynamiteModule$LoadingException("No acceptable module " + str + " found. Local version is " + cVarS.f9396a + " and remote version is " + cVarS.f9397b + ".");
            } catch (Throwable th2) {
                th = th2;
                if (j2 == 0) {
                    f9405i.remove();
                } else {
                    f9405i.set(l6);
                }
                Cursor cursor3 = gVar4.f9415a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f9404h.set(gVar3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = jLongValue;
        }
    }

    public static int b(Context context, String str, boolean z4, boolean z6) throws Throwable {
        Throwable th;
        Exception exc;
        boolean z7;
        Cursor cursor = null;
        try {
            try {
                boolean z8 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z4 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f9405i.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z9 = false;
                            int i3 = cursorQuery.getInt(0);
                            if (i3 > 0) {
                                synchronized (d.class) {
                                    try {
                                        f9401d = cursorQuery.getString(2);
                                        int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f = cursorQuery.getInt(columnIndex);
                                        }
                                        int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z7 = cursorQuery.getInt(columnIndex2) != 0;
                                            f9402e = z7;
                                        } else {
                                            z7 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                g gVar = (g) f9404h.get();
                                if (gVar == null || gVar.f9415a != null) {
                                    z8 = false;
                                } else {
                                    gVar.f9415a = cursorQuery;
                                }
                                cursor = z8 ? null : cursorQuery;
                                z9 = z7;
                            } else {
                                cursor = cursorQuery;
                            }
                            if (z6 && z9) {
                                throw new DynamiteModule$LoadingException("forcing fallback to container DynamiteLoader impl");
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return i3;
                            if (exc instanceof DynamiteModule$LoadingException) {
                                throw exc;
                            }
                            throw new DynamiteModule$LoadingException("V2 version check failed: " + exc.getMessage(), exc);
                        }
                    } catch (Exception e7) {
                        exc = e7;
                    } catch (Throwable th3) {
                        cursor = cursorQuery;
                        th = th3;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new DynamiteModule$LoadingException("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e8) {
                exc = e8;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void c(ClassLoader classLoader) throws DynamiteModule$LoadingException {
        try {
            i iVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                iVar = iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 3);
            }
            f9408l = iVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e7) {
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e7);
        }
    }

    public static boolean d(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f9403g)) {
            return true;
        }
        boolean z4 = false;
        if (f9403g == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (z2.c.f11138b.b(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z4 = true;
            }
            f9403g = Boolean.valueOf(z4);
            if (z4 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f9402e = true;
            }
        }
        if (!z4) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z4;
    }

    public static h e(Context context) {
        h hVar;
        synchronized (d.class) {
            h hVar2 = f9407k;
            if (hVar2 != null) {
                return hVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    hVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    hVar = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new h(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 3);
                }
                if (hVar != null) {
                    f9407k = hVar;
                    return hVar;
                }
            } catch (Exception e7) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e7.getMessage());
            }
            return null;
        }
    }
}
