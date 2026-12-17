package x3;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f44921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f44922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i[] f44923f;

    public d(String str, boolean z5, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f44919b = str;
        this.f44920c = z5;
        this.f44921d = z11;
        this.f44922e = strArr;
        this.f44923f = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f44920c == dVar.f44920c && this.f44921d == dVar.f44921d && Objects.equals(this.f44919b, dVar.f44919b) && Arrays.equals(this.f44922e, dVar.f44922e) && Arrays.equals(this.f44923f, dVar.f44923f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (((527 + (this.f44920c ? 1 : 0)) * 31) + (this.f44921d ? 1 : 0)) * 31;
        String str = this.f44919b;
        return i11 + (str != null ? str.hashCode() : 0);
    }
}
