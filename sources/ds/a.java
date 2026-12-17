package ds;

import android.graphics.Path;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f17033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f17034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f17035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17036e;

    public a(Path path, float f10, float f11, String str) {
        this.f17033b = path;
        this.f17034c = f10;
        this.f17035d = f11;
        this.f17036e = str;
    }

    @Override // ds.c
    public final int E() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f17034c == aVar.f17034c && this.f17035d == aVar.f17035d && Objects.equals(this.f17033b, aVar.f17033b) && Objects.equals(this.f17036e, aVar.f17036e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f17036e) + ((Objects.hashCode(this.f17033b) + a2.b.a(Float.hashCode(this.f17034c) * 31, this.f17035d, 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f17033b, Float.valueOf(this.f17034c), Float.valueOf(this.f17035d), this.f17036e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(a.class, sb2, "[");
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
