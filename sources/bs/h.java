package bs;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3398c;

    public h(Path path, int i11) {
        this.f3397b = path;
        this.f3398c = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f3398c == hVar.f3398c && Objects.equals(this.f3397b, hVar.f3397b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3397b) + (this.f3398c * 31);
    }

    @Override // bs.f
    public final void m(Canvas canvas, Paint paint) {
        paint.setColor(this.f3398c);
        canvas.drawPath(this.f3397b, paint);
    }

    @Override // bs.f
    public final void release() {
    }

    public final String toString() {
        Object[] objArr = {this.f3397b, Integer.valueOf(this.f3398c)};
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
