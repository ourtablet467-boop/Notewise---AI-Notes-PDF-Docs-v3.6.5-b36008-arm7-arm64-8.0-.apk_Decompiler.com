package pw;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f35833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qy.b f35834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f35836j;
    public final b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f35837l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f35838m;

    public a(float f10, int i11, int i12, int i13, int i14, float f11, qy.b bVar, boolean z5, boolean z11, b bVar2, Integer num, Integer num2) {
        this.f35828b = f10;
        this.f35829c = i11;
        this.f35830d = i12;
        this.f35831e = i13;
        this.f35832f = i14;
        this.f35833g = f11;
        this.f35834h = bVar;
        this.f35835i = z5;
        this.f35836j = z11;
        this.k = bVar2;
        this.f35837l = num;
        this.f35838m = num2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            Integer num3 = aVar.f35838m;
            Integer num4 = aVar.f35837l;
            b bVar = aVar.k;
            if (Float.floatToIntBits(this.f35828b) == Float.floatToIntBits(aVar.f35828b) && this.f35829c == aVar.f35829c && this.f35830d == aVar.f35830d && this.f35831e == aVar.f35831e && this.f35832f == aVar.f35832f && Float.floatToIntBits(this.f35833g) == Float.floatToIntBits(aVar.f35833g) && this.f35834h.equals(aVar.f35834h) && this.f35835i == aVar.f35835i && this.f35836j == aVar.f35836j) {
                b bVar2 = this.k;
                if (bVar2 == null) {
                    if (bVar == null) {
                        num = this.f35837l;
                        if (num == null) {
                            if (num4 == null) {
                                num2 = this.f35838m;
                                if (num2 == null) {
                                    if (num3 == null) {
                                        return true;
                                    }
                                } else if (num2.equals(num3)) {
                                    return true;
                                }
                            }
                        } else if (num.equals(num4)) {
                            num2 = this.f35838m;
                            if (num2 == null) {
                                if (num3 == null) {
                                    return true;
                                }
                            } else if (num2.equals(num3)) {
                                return true;
                            }
                        }
                    }
                } else if (bVar2.equals(bVar)) {
                    num = this.f35837l;
                    if (num == null) {
                        if (num4 == null) {
                            num2 = this.f35838m;
                            if (num2 == null) {
                                if (num3 == null) {
                                    return true;
                                }
                            } else if (num2.equals(num3)) {
                                return true;
                            }
                        }
                    } else if (num.equals(num4)) {
                        num2 = this.f35838m;
                        if (num2 == null) {
                            if (num3 == null) {
                                return true;
                            }
                        } else if (num2.equals(num3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = 1237;
        int iFloatToIntBits = (((((((((((((((Float.floatToIntBits(this.f35828b) ^ 1000003) * 1000003) ^ this.f35829c) * 1000003) ^ this.f35830d) * 1000003) ^ this.f35831e) * 1000003) ^ this.f35832f) * 1000003) ^ Float.floatToIntBits(this.f35833g)) * 1000003) ^ this.f35834h.hashCode()) * 1000003) ^ (this.f35835i ? 1231 : 1237)) * 1000003;
        if (this.f35836j) {
            i11 = 1231;
        }
        int i12 = (iFloatToIntBits ^ i11) * 1000003;
        int iHashCode = 0;
        b bVar = this.k;
        int iHashCode2 = (i12 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        Integer num = this.f35837l;
        int iHashCode3 = (iHashCode2 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.f35838m;
        if (num2 != null) {
            iHashCode = num2.hashCode();
        }
        return iHashCode3 ^ iHashCode;
    }

    public final String toString() {
        return "ZoomScrollInfo{zoom=" + this.f35828b + ", scrollX=" + this.f35829c + ", scrollY=" + this.f35830d + ", itemIndex=" + this.f35831e + ", totalItemCount=" + this.f35832f + ", scrollPercentage=" + this.f35833g + ", scrollSpeed=" + this.f35834h + ", isStable=" + this.f35835i + ", isScaling=" + this.f35836j + ", horizontalScrollInfo=" + this.k + ", leadingSlotPageCount=" + this.f35837l + ", trailingSlotPageCount=" + this.f35838m + "}";
    }
}
