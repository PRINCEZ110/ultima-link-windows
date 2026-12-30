package androidx.emoji2.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f1605d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f1608c = 0;

    public p(u uVar, int i3) {
        this.f1607b = uVar;
        this.f1606a = i3;
    }

    public final int a(int i3) {
        x0.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.f9094d;
        int i6 = iA + aVarB.f9091a;
        return byteBuffer.getInt((i3 * 4) + byteBuffer.getInt(i6) + i6 + 4);
    }

    public final x0.a b() {
        ThreadLocal threadLocal = f1605d;
        x0.a aVar = (x0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new x0.a();
            threadLocal.set(aVar);
        }
        x0.b bVar = (x0.b) this.f1607b.f1625a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i3 = iA + bVar.f9091a;
            int i6 = (this.f1606a * 4) + ((ByteBuffer) bVar.f9094d).getInt(i3) + i3 + 4;
            int i7 = ((ByteBuffer) bVar.f9094d).getInt(i6) + i6;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f9094d;
            aVar.f9094d = byteBuffer;
            if (byteBuffer != null) {
                aVar.f9091a = i7;
                int i8 = i7 - byteBuffer.getInt(i7);
                aVar.f9092b = i8;
                aVar.f9093c = ((ByteBuffer) aVar.f9094d).getShort(i8);
                return aVar;
            }
            aVar.f9091a = 0;
            aVar.f9092b = 0;
            aVar.f9093c = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i3;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        x0.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.f9094d).getInt(iA + aVarB.f9091a) : 0));
        sb.append(", codepoints:");
        x0.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i6 = iA2 + aVarB2.f9091a;
            i3 = ((ByteBuffer) aVarB2.f9094d).getInt(((ByteBuffer) aVarB2.f9094d).getInt(i6) + i6);
        } else {
            i3 = 0;
        }
        for (int i7 = 0; i7 < i3; i7++) {
            sb.append(Integer.toHexString(a(i7)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
