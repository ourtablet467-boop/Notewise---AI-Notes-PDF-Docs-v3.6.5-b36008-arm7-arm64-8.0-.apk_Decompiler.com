package yu;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f47125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f47126d;

    public e(String str, Path path, RectF rectF) {
        this.f47124b = str;
        this.f47125c = path;
        this.f47126d = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Objects.equals(this.f47124b, eVar.f47124b) && Objects.equals(this.f47125c, eVar.f47125c) && Objects.equals(this.f47126d, eVar.f47126d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47126d) + ((Objects.hashCode(this.f47125c) + (Objects.hashCode(this.f47124b) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47124b, this.f47125c, this.f47126d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
