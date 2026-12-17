package mr;

import android.graphics.RectF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f29368c;

    public h(String str, RectF rectF) {
        this.f29367b = str;
        this.f29368c = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Objects.equals(this.f29367b, hVar.f29367b) && this.f29368c.equals(hVar.f29368c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f29368c.hashCode() + a2.b.b(k2.a.U(Boolean.hashCode(true) * 31, 31, true), 31, this.f29367b);
    }

    public final String toString() {
        Object[] objArr = {this.f29367b, this.f29368c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
