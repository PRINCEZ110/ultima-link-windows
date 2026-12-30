package androidx.constraintlayout.widget;

import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f1312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f1313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f1314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f1315e;
    public HashMap f;

    public h() {
        k kVar = new k();
        kVar.f1357a = false;
        kVar.f1358b = 0;
        kVar.f1359c = 0;
        kVar.f1360d = 1.0f;
        kVar.f1361e = Float.NaN;
        this.f1312b = kVar;
        j jVar = new j();
        jVar.f1351a = false;
        jVar.f1352b = -1;
        jVar.f1353c = null;
        jVar.f1354d = -1;
        jVar.f1355e = 0;
        jVar.f = Float.NaN;
        jVar.f1356g = Float.NaN;
        this.f1313c = jVar;
        i iVar = new i();
        iVar.f1317a = false;
        iVar.f1319b = false;
        iVar.f1325e = -1;
        iVar.f = -1;
        iVar.f1328g = -1.0f;
        iVar.f1330h = -1;
        iVar.f1332i = -1;
        iVar.f1333j = -1;
        iVar.f1335k = -1;
        iVar.f1336l = -1;
        iVar.m = -1;
        iVar.f1337n = -1;
        iVar.f1338o = -1;
        iVar.f1339p = -1;
        iVar.f1340q = -1;
        iVar.f1341r = -1;
        iVar.f1342s = -1;
        iVar.f1343t = -1;
        iVar.f1344u = 0.5f;
        iVar.f1345v = 0.5f;
        iVar.f1346w = null;
        iVar.f1347x = -1;
        iVar.f1348y = 0;
        iVar.f1349z = 0.0f;
        iVar.A = -1;
        iVar.B = -1;
        iVar.C = -1;
        iVar.D = -1;
        iVar.E = -1;
        iVar.F = -1;
        iVar.G = -1;
        iVar.H = -1;
        iVar.I = -1;
        iVar.J = -1;
        iVar.K = -1;
        iVar.L = -1;
        iVar.M = -1;
        iVar.N = -1;
        iVar.O = -1;
        iVar.P = -1.0f;
        iVar.Q = -1.0f;
        iVar.R = 0;
        iVar.S = 0;
        iVar.T = 0;
        iVar.U = 0;
        iVar.V = -1;
        iVar.W = -1;
        iVar.X = -1;
        iVar.Y = -1;
        iVar.Z = 1.0f;
        iVar.f1318a0 = 1.0f;
        iVar.f1320b0 = -1;
        iVar.f1322c0 = 0;
        iVar.f1324d0 = -1;
        iVar.f1331h0 = false;
        iVar.i0 = false;
        iVar.f1334j0 = true;
        this.f1314d = iVar;
        l lVar = new l();
        lVar.f1363a = false;
        lVar.f1364b = 0.0f;
        lVar.f1365c = 0.0f;
        lVar.f1366d = 0.0f;
        lVar.f1367e = 1.0f;
        lVar.f = 1.0f;
        lVar.f1368g = Float.NaN;
        lVar.f1369h = Float.NaN;
        lVar.f1370i = 0.0f;
        lVar.f1371j = 0.0f;
        lVar.f1372k = 0.0f;
        lVar.f1373l = false;
        lVar.m = 0.0f;
        this.f1315e = lVar;
        this.f = new HashMap();
    }

    public final void a(c cVar) {
        i iVar = this.f1314d;
        cVar.f1262d = iVar.f1330h;
        cVar.f1264e = iVar.f1332i;
        cVar.f = iVar.f1333j;
        cVar.f1267g = iVar.f1335k;
        cVar.f1269h = iVar.f1336l;
        cVar.f1271i = iVar.m;
        cVar.f1272j = iVar.f1337n;
        cVar.f1274k = iVar.f1338o;
        cVar.f1276l = iVar.f1339p;
        cVar.f1280p = iVar.f1340q;
        cVar.f1281q = iVar.f1341r;
        cVar.f1282r = iVar.f1342s;
        cVar.f1283s = iVar.f1343t;
        ((ViewGroup.MarginLayoutParams) cVar).leftMargin = iVar.D;
        ((ViewGroup.MarginLayoutParams) cVar).rightMargin = iVar.E;
        ((ViewGroup.MarginLayoutParams) cVar).topMargin = iVar.F;
        ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = iVar.G;
        cVar.f1288x = iVar.O;
        cVar.f1289y = iVar.N;
        cVar.f1285u = iVar.K;
        cVar.f1287w = iVar.M;
        cVar.f1290z = iVar.f1344u;
        cVar.A = iVar.f1345v;
        cVar.m = iVar.f1347x;
        cVar.f1278n = iVar.f1348y;
        cVar.f1279o = iVar.f1349z;
        cVar.B = iVar.f1346w;
        cVar.P = iVar.A;
        cVar.Q = iVar.B;
        cVar.E = iVar.P;
        cVar.D = iVar.Q;
        cVar.G = iVar.S;
        cVar.F = iVar.R;
        cVar.S = iVar.f1331h0;
        cVar.T = iVar.i0;
        cVar.H = iVar.T;
        cVar.I = iVar.U;
        cVar.L = iVar.V;
        cVar.M = iVar.W;
        cVar.J = iVar.X;
        cVar.K = iVar.Y;
        cVar.N = iVar.Z;
        cVar.O = iVar.f1318a0;
        cVar.R = iVar.C;
        cVar.f1260c = iVar.f1328g;
        cVar.f1256a = iVar.f1325e;
        cVar.f1258b = iVar.f;
        ((ViewGroup.MarginLayoutParams) cVar).width = iVar.f1321c;
        ((ViewGroup.MarginLayoutParams) cVar).height = iVar.f1323d;
        String str = iVar.f1329g0;
        if (str != null) {
            cVar.U = str;
        }
        cVar.setMarginStart(iVar.I);
        cVar.setMarginEnd(iVar.H);
        cVar.a();
    }

    public final void b(int i3, c cVar) {
        this.f1311a = i3;
        int i6 = cVar.f1262d;
        i iVar = this.f1314d;
        iVar.f1330h = i6;
        iVar.f1332i = cVar.f1264e;
        iVar.f1333j = cVar.f;
        iVar.f1335k = cVar.f1267g;
        iVar.f1336l = cVar.f1269h;
        iVar.m = cVar.f1271i;
        iVar.f1337n = cVar.f1272j;
        iVar.f1338o = cVar.f1274k;
        iVar.f1339p = cVar.f1276l;
        iVar.f1340q = cVar.f1280p;
        iVar.f1341r = cVar.f1281q;
        iVar.f1342s = cVar.f1282r;
        iVar.f1343t = cVar.f1283s;
        iVar.f1344u = cVar.f1290z;
        iVar.f1345v = cVar.A;
        iVar.f1346w = cVar.B;
        iVar.f1347x = cVar.m;
        iVar.f1348y = cVar.f1278n;
        iVar.f1349z = cVar.f1279o;
        iVar.A = cVar.P;
        iVar.B = cVar.Q;
        iVar.C = cVar.R;
        iVar.f1328g = cVar.f1260c;
        iVar.f1325e = cVar.f1256a;
        iVar.f = cVar.f1258b;
        iVar.f1321c = ((ViewGroup.MarginLayoutParams) cVar).width;
        iVar.f1323d = ((ViewGroup.MarginLayoutParams) cVar).height;
        iVar.D = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        iVar.E = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
        iVar.F = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        iVar.G = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        iVar.P = cVar.E;
        iVar.Q = cVar.D;
        iVar.S = cVar.G;
        iVar.R = cVar.F;
        iVar.f1331h0 = cVar.S;
        iVar.i0 = cVar.T;
        iVar.T = cVar.H;
        iVar.U = cVar.I;
        iVar.V = cVar.L;
        iVar.W = cVar.M;
        iVar.X = cVar.J;
        iVar.Y = cVar.K;
        iVar.Z = cVar.N;
        iVar.f1318a0 = cVar.O;
        iVar.f1329g0 = cVar.U;
        iVar.K = cVar.f1285u;
        iVar.M = cVar.f1287w;
        iVar.J = cVar.f1284t;
        iVar.L = cVar.f1286v;
        iVar.O = cVar.f1288x;
        iVar.N = cVar.f1289y;
        iVar.H = cVar.getMarginEnd();
        iVar.I = cVar.getMarginStart();
    }

    public final void c(int i3, n nVar) {
        b(i3, nVar);
        this.f1312b.f1360d = nVar.f1379m0;
        float f = nVar.f1382p0;
        l lVar = this.f1315e;
        lVar.f1364b = f;
        lVar.f1365c = nVar.f1383q0;
        lVar.f1366d = nVar.f1384r0;
        lVar.f1367e = nVar.f1385s0;
        lVar.f = nVar.t0;
        lVar.f1368g = nVar.f1386u0;
        lVar.f1369h = nVar.f1387v0;
        lVar.f1370i = nVar.f1388w0;
        lVar.f1371j = nVar.f1389x0;
        lVar.f1372k = nVar.f1390y0;
        lVar.m = nVar.f1381o0;
        lVar.f1373l = nVar.f1380n0;
    }

    public final Object clone() {
        h hVar = new h();
        hVar.f1314d.a(this.f1314d);
        hVar.f1313c.a(this.f1313c);
        k kVar = this.f1312b;
        boolean z4 = kVar.f1357a;
        k kVar2 = hVar.f1312b;
        kVar2.f1357a = z4;
        kVar2.f1358b = kVar.f1358b;
        kVar2.f1360d = kVar.f1360d;
        kVar2.f1361e = kVar.f1361e;
        kVar2.f1359c = kVar.f1359c;
        hVar.f1315e.a(this.f1315e);
        hVar.f1311a = this.f1311a;
        return hVar;
    }
}
