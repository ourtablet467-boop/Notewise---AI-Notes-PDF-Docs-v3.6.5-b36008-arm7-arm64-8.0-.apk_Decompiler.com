package m20;

import h10.i;
import j10.e;
import j10.j;
import j20.g;
import j20.h;
import j20.k;
import l20.l;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j20.a f28335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f28337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l[] f28338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f28340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f28341j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte[] f28342l;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(long j11, long j12, j20.a aVar, byte[] bArr, h hVar, l[] lVarArr, int i11, j jVar, String str, String str2, byte[] bArr2) {
        int iB;
        int i12;
        int i13;
        int iC = g.c(r20.a.f37583b, j12) + g.c(r20.a.f37582a, j11);
        j20.b bVar = r20.a.f37584c;
        int i14 = aVar.f24472a;
        if (i14 == 0) {
            i12 = 0;
        } else {
            int i15 = bVar.f24476c;
            if (i14 >= 0) {
                iB = j20.c.b(i14);
            } else {
                int i16 = j20.c.f24478e;
                iB = 10;
            }
            i12 = i15 + iB;
        }
        int iB2 = g.b(r20.a.f37585d, bArr) + i12 + iC;
        int iB3 = (i11 == 0 ? 0 : j20.c.b(i11) + r20.a.f37588g.f24476c) + g.e(r20.a.f37587f, lVarArr) + (hVar != null ? iB2 + g.d(r20.a.f37586e, hVar) : iB2);
        j20.b bVar2 = r20.a.f37589h;
        if ((((e) jVar).f24457b & MessagePack.Code.EXT_TIMESTAMP) == 0) {
            i13 = 0;
        } else {
            int i17 = bVar2.f24476c;
            int i18 = j20.c.f24478e;
            i13 = i17 + 4;
        }
        super(g.b(r20.a.k, bArr2) + (str2 != null ? r20.a.f37591j.f24476c + g.f24500b : 0) + (str == null ? 0 : r20.a.f37590i.f24476c + g.f24499a) + i13 + iB3);
        this.f28333b = j11;
        this.f28334c = j12;
        this.f28341j = str;
        this.k = str2;
        this.f28340i = jVar;
        this.f28335d = aVar;
        this.f28336e = bArr;
        this.f28337f = hVar;
        this.f28338g = lVarArr;
        this.f28339h = i11;
        this.f28342l = bArr2;
    }

    public static j20.a d(i iVar) {
        switch (iVar) {
            case UNDEFINED_SEVERITY_NUMBER:
                return r20.d.f37598a;
            case TRACE:
                return r20.d.f37599b;
            case TRACE2:
                return r20.d.f37600c;
            case TRACE3:
                return r20.d.f37601d;
            case TRACE4:
                return r20.d.f37602e;
            case DEBUG:
                return r20.d.f37603f;
            case DEBUG2:
                return r20.d.f37604g;
            case DEBUG3:
                return r20.d.f37605h;
            case DEBUG4:
                return r20.d.f37606i;
            case INFO:
                return r20.d.f37607j;
            case INFO2:
                return r20.d.k;
            case INFO3:
                return r20.d.f37608l;
            case INFO4:
                return r20.d.f37609m;
            case WARN:
                return r20.d.f37610n;
            case WARN2:
                return r20.d.f37611o;
            case ERROR3:
                return r20.d.f37612p;
            case ERROR4:
                return r20.d.f37613q;
            case ERROR:
                return r20.d.f37614r;
            case ERROR4:
                return r20.d.f37615s;
            case ERROR3:
                return r20.d.f37616t;
            case ERROR4:
                return r20.d.f37617u;
            case FATAL:
                return r20.d.f37618v;
            case FATAL2:
                return r20.d.f37619w;
            case FATAL3:
                return r20.d.f37620x;
            case FATAL4:
                return r20.d.f37621y;
            default:
                return r20.d.f37598a;
        }
    }

    @Override // j20.e
    public final void c(k kVar) {
        j20.b bVar = r20.a.f37582a;
        long j11 = this.f28333b;
        if (j11 != 0) {
            kVar.K0(bVar, j11);
        }
        j20.b bVar2 = r20.a.f37583b;
        long j12 = this.f28334c;
        if (j12 != 0) {
            kVar.K0(bVar2, j12);
        }
        j20.b bVar3 = r20.a.f37584c;
        j20.a aVar = this.f28335d;
        if (aVar.f24472a != 0) {
            kVar.x0(bVar3, aVar);
        }
        kVar.w(r20.a.f37585d, this.f28336e);
        h hVar = this.f28337f;
        if (hVar != null) {
            kVar.b(r20.a.f37586e, hVar);
        }
        kVar.s(r20.a.f37587f, this.f28338g);
        j20.b bVar4 = r20.a.f37588g;
        int i11 = this.f28339h;
        if (i11 != 0) {
            kVar.d1(bVar4, i11);
        }
        j20.b bVar5 = r20.a.f37589h;
        int i12 = ((e) this.f28340i).f24457b & MessagePack.Code.EXT_TIMESTAMP;
        if (i12 != 0) {
            kVar.C0(bVar5, i12);
        }
        j20.b bVar6 = r20.a.f37590i;
        String str = this.f28341j;
        if (str != null) {
            kVar.b1(bVar6, str);
        }
        j20.b bVar7 = r20.a.f37591j;
        String str2 = this.k;
        if (str2 != null) {
            kVar.U0(bVar7, str2);
        }
        kVar.w(r20.a.k, this.f28342l);
    }
}
