package t8;

import com.google.android.gms.internal.measurement.vf;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f40145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f40147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f40148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f40149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f40150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f40151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f40152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f40153j;

    public h(String str, Integer num, k kVar, long j11, long j12, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f40144a = str;
        this.f40145b = num;
        this.f40146c = kVar;
        this.f40147d = j11;
        this.f40148e = j12;
        this.f40149f = map;
        this.f40150g = num2;
        this.f40151h = str2;
        this.f40152i = bArr;
        this.f40153j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f40149f.get(str);
        if (str2 == null) {
            str2 = "";
        }
        return str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f40149f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final vf c() {
        vf vfVar = new vf();
        String str = this.f40144a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        vfVar.f6716b = str;
        vfVar.f6717c = this.f40145b;
        vfVar.f6722h = this.f40150g;
        vfVar.f6723i = this.f40151h;
        vfVar.f6724j = this.f40152i;
        vfVar.k = this.f40153j;
        k kVar = this.f40146c;
        if (kVar == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        vfVar.f6718d = kVar;
        vfVar.f6719e = Long.valueOf(this.f40147d);
        vfVar.f6720f = Long.valueOf(this.f40148e);
        vfVar.f6721g = new HashMap(this.f40149f);
        return vfVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    public final boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String str2 = hVar.f40151h;
            Integer num2 = hVar.f40150g;
            Integer num3 = hVar.f40145b;
            if (this.f40144a.equals(hVar.f40144a)) {
                Integer num4 = this.f40145b;
                if (num4 == null) {
                    if (num3 == null) {
                        if (this.f40146c.equals(hVar.f40146c) && this.f40147d == hVar.f40147d && this.f40148e == hVar.f40148e && this.f40149f.equals(hVar.f40149f)) {
                            num = this.f40150g;
                            if (num == null) {
                                if (num2 == null) {
                                    str = this.f40151h;
                                    if (str == null) {
                                        if (str2 == null) {
                                            if (Arrays.equals(this.f40152i, hVar.f40152i) && Arrays.equals(this.f40153j, hVar.f40153j)) {
                                                return true;
                                            }
                                        }
                                    } else if (str.equals(str2)) {
                                        if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                            return true;
                                        }
                                    }
                                }
                            } else if (num.equals(num2)) {
                                str = this.f40151h;
                                if (str == null) {
                                    if (str2 == null) {
                                        if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                            return true;
                                        }
                                    }
                                } else if (str.equals(str2)) {
                                    if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                } else if (num4.equals(num3)) {
                    if (this.f40146c.equals(hVar.f40146c)) {
                        num = this.f40150g;
                        if (num == null) {
                            if (num2 == null) {
                                str = this.f40151h;
                                if (str == null) {
                                    if (str2 == null) {
                                        if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                            return true;
                                        }
                                    }
                                } else if (str.equals(str2)) {
                                    if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                        return true;
                                    }
                                }
                            }
                        } else if (num.equals(num2)) {
                            str = this.f40151h;
                            if (str == null) {
                                if (str2 == null) {
                                    if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                        return true;
                                    }
                                }
                            } else if (str.equals(str2)) {
                                if (Arrays.equals(this.f40152i, hVar.f40152i)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f40144a.hashCode() ^ 1000003) * 1000003;
        int iHashCode2 = 0;
        Integer num = this.f40145b;
        int iHashCode3 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f40146c.hashCode()) * 1000003;
        long j11 = this.f40147d;
        int i11 = (iHashCode3 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f40148e;
        int iHashCode4 = (((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f40149f.hashCode()) * 1000003;
        Integer num2 = this.f40150g;
        int iHashCode5 = (iHashCode4 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f40151h;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return ((((iHashCode5 ^ iHashCode2) * 1000003) ^ Arrays.hashCode(this.f40152i)) * 1000003) ^ Arrays.hashCode(this.f40153j);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f40144a + ", code=" + this.f40145b + ", encodedPayload=" + this.f40146c + ", eventMillis=" + this.f40147d + ", uptimeMillis=" + this.f40148e + ", autoMetadata=" + this.f40149f + ", productId=" + this.f40150g + ", pseudonymousId=" + this.f40151h + ", experimentIdsClear=" + Arrays.toString(this.f40152i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f40153j) + "}";
    }
}
