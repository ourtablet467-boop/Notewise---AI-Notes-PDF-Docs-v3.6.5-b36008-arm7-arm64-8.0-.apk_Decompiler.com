package x3;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f44944c;

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f44943b = str;
        this.f44944c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.f44943b, mVar.f44943b) && Arrays.equals(this.f44944c, mVar.f44944c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f44943b;
        return Arrays.hashCode(this.f44944c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + ": owner=" + this.f44943b;
    }
}
