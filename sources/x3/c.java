package x3;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f44917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i[] f44918g;

    public c(String str, int i11, int i12, long j11, long j12, i[] iVarArr) {
        super("CHAP");
        this.f44913b = str;
        this.f44914c = i11;
        this.f44915d = i12;
        this.f44916e = j11;
        this.f44917f = j12;
        this.f44918g = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f44914c == cVar.f44914c && this.f44915d == cVar.f44915d && this.f44916e == cVar.f44916e && this.f44917f == cVar.f44917f && Objects.equals(this.f44913b, cVar.f44913b) && Arrays.equals(this.f44918g, cVar.f44918g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (((((((527 + this.f44914c) * 31) + this.f44915d) * 31) + ((int) this.f44916e)) * 31) + ((int) this.f44917f)) * 31;
        String str = this.f44913b;
        return i11 + (str != null ? str.hashCode() : 0);
    }
}
