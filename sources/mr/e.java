package mr;

import com.huawei.agconnect.config.naP.hQxdeJovh;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f29356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f29358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f29362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29363i;

    public e(c cVar, String str, Integer num, String str2, boolean z5, boolean z11, boolean z12, boolean z13) {
        this.f29356b = cVar;
        this.f29357c = str;
        this.f29358d = num;
        this.f29359e = str2;
        this.f29360f = z5;
        this.f29361g = z11;
        this.f29362h = z12;
        this.f29363i = z13;
    }

    public static e m0(int i11, boolean z5) {
        return new e(null, null, Integer.valueOf(i11), null, z5, true, false, false);
    }

    public static e n0(String str, boolean z5, String str2, boolean z11) {
        return new e(null, str, null, str2, z5, z11, false, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f29360f == eVar.f29360f && this.f29361g == eVar.f29361g && this.f29362h == eVar.f29362h && this.f29363i == eVar.f29363i && Objects.equals(this.f29356b, eVar.f29356b) && Objects.equals(this.f29357c, eVar.f29357c) && Objects.equals(this.f29358d, eVar.f29358d) && Objects.equals(this.f29359e, eVar.f29359e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29359e) + ((Objects.hashCode(this.f29358d) + a2.b.b((Objects.hashCode(this.f29356b) + k2.a.U(k2.a.U(k2.a.U(Boolean.hashCode(this.f29360f) * 31, 31, this.f29361g), 31, this.f29362h), 31, this.f29363i)) * 31, 31, this.f29357c)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f29356b, this.f29357c, this.f29358d, this.f29359e, Boolean.valueOf(this.f29360f), Boolean.valueOf(this.f29361g), Boolean.valueOf(this.f29362h), Boolean.valueOf(this.f29363i)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i".split(hQxdeJovh.LsorzonluBchFWf);
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
