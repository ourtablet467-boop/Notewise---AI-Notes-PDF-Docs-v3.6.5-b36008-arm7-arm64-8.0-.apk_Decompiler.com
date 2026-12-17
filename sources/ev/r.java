package ev;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f18586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f18587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f18588d;

    public r(f1 f1Var, Path path, RectF rectF) {
        this.f18586b = f1Var;
        this.f18587c = path;
        this.f18588d = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (Objects.equals(this.f18586b, rVar.f18586b) && Objects.equals(this.f18587c, rVar.f18587c) && Objects.equals(this.f18588d, rVar.f18588d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18588d) + ((Objects.hashCode(this.f18587c) + (Objects.hashCode(this.f18586b) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18586b, this.f18587c, this.f18588d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(r.class, sb2, "[");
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
