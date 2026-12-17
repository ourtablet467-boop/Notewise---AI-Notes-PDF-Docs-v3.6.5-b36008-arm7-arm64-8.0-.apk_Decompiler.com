package l2;

import java.util.Objects;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f26953e = new h(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26957d;

    public h(int i11, int i12, int i13) {
        this.f26954a = i11;
        this.f26955b = i12;
        this.f26956c = i13;
        this.f26957d = d0.H(i13) ? d0.r(i13) * i12 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f26954a == hVar.f26954a && this.f26955b == hVar.f26955b && this.f26956c == hVar.f26956c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f26954a), Integer.valueOf(this.f26955b), Integer.valueOf(this.f26956c));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
        sb2.append(this.f26954a);
        sb2.append(", channelCount=");
        sb2.append(this.f26955b);
        sb2.append(", encoding=");
        return k2.a.X(sb2, this.f26956c, ']');
    }
}
