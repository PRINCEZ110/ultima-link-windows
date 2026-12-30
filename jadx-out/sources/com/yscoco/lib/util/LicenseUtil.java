package com.yscoco.lib.util;

import a3.n;
import b2.i;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.a0;
import okhttp3.c0;
import okhttp3.d;
import okhttp3.e;
import okhttp3.s;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import w5.c;

/* JADX INFO: loaded from: classes.dex */
public class LicenseUtil {
    private static final String LICENSE_URL = "http://112.74.200.150:9001/system/license/validate/%s/%s/%s";
    private static final String TAG = "LicenseUtil";
    public static final int VALIDATE_LINE = 1000;
    public static final int VALIDATE_PASS = 0;
    public static final int VALIDATE_SUCCESS = 200;
    private static final s JSON = s.a("application/json; charset=utf-8");
    private static final u client = new u();

    public interface IValidateCallback {
        void onFail();

        void onPass(int i3);
    }

    public static class ResponseBody {
        private int code;
        private String msg;

        public int getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setCode(int i3) {
            this.code = i3;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ResponseBody{code=");
            sb.append(this.code);
            sb.append(", msg='");
            return n.m(sb, this.msg, "'}");
        }
    }

    public static void validate(String str, String str2, String str3, final IValidateCallback iValidateCallback) {
        Charset charsetForName;
        s sVarA = JSON;
        Charset charset = StandardCharsets.UTF_8;
        if (sVarA != null) {
            try {
                String str4 = sVarA.f9548b;
                charsetForName = str4 != null ? Charset.forName(str4) : null;
            } catch (IllegalArgumentException unused) {
            }
            if (charsetForName == null) {
                try {
                    sVarA = s.a(sVarA + "; charset=utf-8");
                } catch (IllegalArgumentException unused2) {
                    sVarA = null;
                }
            } else {
                charset = charsetForName;
            }
        }
        byte[] bytes = "".getBytes(charset);
        int length = bytes.length;
        long length2 = bytes.length;
        long j2 = 0;
        long j5 = length;
        byte[] bArr = c.f10743a;
        if ((j2 | j5) < 0 || j2 > length2 || length2 - j2 < j5) {
            throw new ArrayIndexOutOfBoundsException();
        }
        y yVar = new y(sVarA, length, bytes);
        i iVar = new i(4);
        iVar.j("http://112.74.200.150:9001/system/license/validate/" + str + "/" + str2 + "/" + str3);
        ((a2.c) iVar.f2610d).o("sign", "123456");
        iVar.e("POST", yVar);
        x xVarA = iVar.a();
        u uVar = client;
        uVar.getClass();
        w.c(uVar, xVarA).a(new e() { // from class: com.yscoco.lib.util.LicenseUtil.1
            @Override // okhttp3.e
            public void onFailure(d dVar, IOException iOException) {
                LogUtil.error(LicenseUtil.TAG, "validate onFailure " + iOException.getMessage());
                iValidateCallback.onPass(0);
            }

            @Override // okhttp3.e
            public void onResponse(d dVar, a0 a0Var) {
                LogUtil.info(LicenseUtil.TAG, "validate onResponse = " + a0Var);
                int i3 = a0Var.f9439c;
                if (i3 < 200 || i3 >= 300) {
                    LogUtil.error(LicenseUtil.TAG, "validate fail");
                    iValidateCallback.onPass(0);
                    return;
                }
                c0 c0Var = a0Var.f9442g;
                if (c0Var == null) {
                    iValidateCallback.onPass(0);
                    return;
                }
                try {
                    ResponseBody responseBody = (ResponseBody) GsonUtil.fromJson(c0Var.q(), ResponseBody.class);
                    LogUtil.info(LicenseUtil.TAG, "validate body" + responseBody);
                    if (responseBody.getCode() < 1000) {
                        iValidateCallback.onPass(responseBody.getCode());
                    } else {
                        iValidateCallback.onFail();
                    }
                } catch (IOException e7) {
                    LogUtil.error(LicenseUtil.TAG, "validate onFailure" + e7.getMessage());
                    iValidateCallback.onPass(0);
                }
            }
        });
    }
}
