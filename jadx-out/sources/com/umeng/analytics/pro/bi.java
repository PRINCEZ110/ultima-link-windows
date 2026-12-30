package com.umeng.analytics.pro;

import com.jieli.bluetooth.constant.BluetoothConstant;

/* JADX INFO: loaded from: classes.dex */
public enum bi {
    UnKnownCode(BluetoothConstant.FAST_BOND_LIMIT_TIME),
    Timeout(5001),
    NetworkUnavailable(5002),
    SSLException(5003),
    IOException(5004),
    UnKnownHostException(5005),
    HttpError(5006),
    EmptyResponse(5007),
    ErrorResponse(5008),
    ErrorMakeRequestBody(5009);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f7169k;

    bi(int i3) {
        this.f7169k = i3;
    }

    private String b() {
        return a3.n.l(new StringBuilder("错误码："), this.f7169k, " 错误信息：");
    }

    public String a() {
        if (this == UnKnownCode) {
            return a3.n.m(new StringBuilder(), b(), "--未知错误--");
        }
        if (this == Timeout) {
            return a3.n.m(new StringBuilder(), b(), "--连接超时--");
        }
        if (this == NetworkUnavailable) {
            return a3.n.m(new StringBuilder(), b(), "--网络不可用--");
        }
        if (this == SSLException) {
            return a3.n.m(new StringBuilder(), b(), "--SSL证书认证失败--");
        }
        if (this == IOException) {
            return a3.n.m(new StringBuilder(), b(), "--IO异常--");
        }
        if (this == HttpError) {
            return a3.n.m(new StringBuilder(), b(), "--服务端返回HTTP错误--");
        }
        if (this == EmptyResponse) {
            return a3.n.m(new StringBuilder(), b(), "--服务端返回数据为空--");
        }
        if (this == ErrorResponse) {
            return a3.n.m(new StringBuilder(), b(), "--服务端返回错误数据--");
        }
        return this == ErrorMakeRequestBody ? a3.n.m(new StringBuilder(), b(), "--请求报文构建错误--") : "unknown";
    }
}
