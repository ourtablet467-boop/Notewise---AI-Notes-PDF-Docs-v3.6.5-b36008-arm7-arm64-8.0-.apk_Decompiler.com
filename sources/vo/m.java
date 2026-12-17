package vo;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f43514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43515c;

    public m(n nVar, String str) {
        this.f43514b = nVar;
        this.f43515c = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Objects.equals(this.f43514b, mVar.f43514b) && Objects.equals(this.f43515c, mVar.f43515c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43515c) + (Objects.hashCode(this.f43514b) * 31);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String m0() {
        int iOrdinal = this.f43514b.ordinal();
        if (iOrdinal == 0) {
            return ao.h.COLLECTION_NAME;
        }
        String str = this.f43515c;
        if (iOrdinal == 1) {
            return "page/" + str;
        }
        if (iOrdinal == 2) {
            return "pdf/" + str;
        }
        if (iOrdinal == 3) {
            return "image/" + str;
        }
        if (iOrdinal == 4) {
            return "audioRecording/" + str;
        }
        if (iOrdinal != 5) {
            throw new IncompatibleClassChangeError();
        }
        return "video/" + str;
    }

    public final String toString() {
        Object[] objArr = {this.f43514b, this.f43515c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m.class, sb2, "[");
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
