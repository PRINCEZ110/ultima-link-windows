package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6940b = "Ă";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MessageDigest f6942c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6944e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6941a = "MD5";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set<Object> f6943d = new HashSet();

    public d(boolean z4, String str) {
        this.f6944e = z4;
        try {
            this.f6942c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e7) {
            e7.printStackTrace();
        }
        if (str != null) {
            int i3 = 0;
            if (!z4) {
                String[] strArrSplit = str.split(f6940b);
                int length = strArrSplit.length;
                while (i3 < length) {
                    this.f6943d.add(strArrSplit[i3]);
                    i3++;
                }
                return;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                while (i3 < bArrDecode.length / 4) {
                    int i6 = i3 * 4;
                    this.f6943d.add(Integer.valueOf(((bArrDecode[i6] & 255) << 24) + ((bArrDecode[i6 + 1] & 255) << 16) + ((bArrDecode[i6 + 2] & 255) << 8) + (bArrDecode[i6 + 3] & 255)));
                    i3++;
                }
            } catch (IllegalArgumentException e8) {
                e8.printStackTrace();
            }
        }
    }

    private Integer c(String str) {
        try {
            this.f6942c.update(str.getBytes());
            byte[] bArrDigest = this.f6942c.digest();
            return Integer.valueOf(((bArrDigest[0] & 255) << 24) + ((bArrDigest[1] & 255) << 16) + ((bArrDigest[2] & 255) << 8) + (bArrDigest[3] & 255));
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public boolean a(String str) {
        return this.f6944e ? this.f6943d.contains(c(str)) : this.f6943d.contains(str);
    }

    public void b(String str) {
        if (this.f6944e) {
            this.f6943d.add(c(str));
        } else {
            this.f6943d.add(str);
        }
    }

    public String toString() {
        if (!this.f6944e) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : this.f6943d) {
                if (sb.length() > 0) {
                    sb.append(f6940b);
                }
                sb.append(obj.toString());
            }
            return sb.toString();
        }
        byte[] bArr = new byte[this.f6943d.size() * 4];
        Iterator<Object> it = this.f6943d.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            bArr[i3] = (byte) (((-16777216) & iIntValue) >> 24);
            bArr[i3 + 1] = (byte) ((16711680 & iIntValue) >> 16);
            int i6 = i3 + 3;
            bArr[i3 + 2] = (byte) ((65280 & iIntValue) >> 8);
            i3 += 4;
            bArr[i6] = (byte) (iIntValue & 255);
        }
        return new String(Base64.encode(bArr, 0));
    }

    public void a() {
        StringBuilder sb = new StringBuilder();
        Iterator<Object> it = this.f6943d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (sb.length() > 0) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }
}
