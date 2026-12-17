package mr;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f29351e;

    public c(float f10, float f11, float f12, String str) {
        this.f29348b = str;
        this.f29349c = f10;
        this.f29350d = f11;
        this.f29351e = f12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f29349c == cVar.f29349c && this.f29350d == cVar.f29350d && this.f29351e == cVar.f29351e && Objects.equals(this.f29348b, cVar.f29348b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29348b) + a2.b.a(a2.b.a(Float.hashCode(this.f29349c) * 31, this.f29350d, 31), this.f29351e, 31);
    }

    public final boolean isValid() {
        String str = this.f29348b;
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                if (this.f29349c <= 0.0f) {
                    break;
                }
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public final String toString() {
        return "zoomLevel: " + this.f29349c + ", percentage:  " + this.f29350d + ", secondaryAxisViewportOffset: " + this.f29351e;
    }
}
