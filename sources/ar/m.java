package ar;

import java.util.Objects;
import java.util.stream.Stream;
import uc.b0;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f1448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1 f1450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1453i;

    public m(String str, String str2, String str3, long j11, f1 f1Var, String str4, long j12, long j13) {
        this.f1446b = str;
        this.f1447c = str2;
        this.f1448d = str3;
        this.f1449e = j11;
        this.f1450f = f1Var;
        this.f1451g = str4;
        this.f1452h = j12;
        this.f1453i = j13;
    }

    public static m m0(com.yygg.note.app.api.dto.proto.n nVar) {
        String id2 = nVar.getId();
        String title = nVar.getTitle();
        String intro = nVar.getIntro();
        long introStartAtMs = nVar.getIntroStartAtMs();
        Stream<R> map = nVar.getSegmentList().stream().map(new ap.e(1));
        int i11 = f1.f41183c;
        return new m(id2, title, intro, introStartAtMs, (f1) map.collect(b0.f41128a), nVar.getOutro(), nVar.getOutroStartAtMs(), nVar.getDurationMs());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f1449e == mVar.f1449e && this.f1452h == mVar.f1452h && this.f1453i == mVar.f1453i && Objects.equals(this.f1446b, mVar.f1446b) && Objects.equals(this.f1447c, mVar.f1447c) && Objects.equals(this.f1448d, mVar.f1448d) && Objects.equals(this.f1450f, mVar.f1450f) && Objects.equals(this.f1451g, mVar.f1451g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1451g) + ((Objects.hashCode(this.f1450f) + a2.b.b(a2.b.b(a2.b.b(df.f.c(df.f.c(Long.hashCode(this.f1449e) * 31, 31, this.f1452h), 31, this.f1453i), 31, this.f1446b), 31, this.f1447c), 31, this.f1448d)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1446b, this.f1447c, this.f1448d, Long.valueOf(this.f1449e), this.f1450f, this.f1451g, Long.valueOf(this.f1452h), Long.valueOf(this.f1453i)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
