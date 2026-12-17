package fm;

import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.p9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f19314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f19315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f19316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f19317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f19319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f19320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f19321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f19322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f19323j;
    public final Integer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f19324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f19325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f19326n;

    public a(Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, int i11) {
        String contentDescription;
        num = (i11 & 1) != 0 ? null : num;
        Integer num13 = (i11 & 2) != 0 ? null : num2;
        Integer num14 = (i11 & 4) != 0 ? null : num3;
        Integer num15 = (i11 & 8) != 0 ? null : num4;
        if ((i11 & 512) != 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            contentDescription = "";
        } else {
            contentDescription = str;
        }
        Integer num16 = (i11 & 1024) != 0 ? null : num5;
        Integer num17 = (i11 & ModuleCopy.f10510b) != 0 ? null : num6;
        Integer num18 = (i11 & p9.b.k) != 0 ? null : num7;
        Integer num19 = (i11 & 8192) != 0 ? null : num8;
        Integer num20 = (32768 & i11) != 0 ? null : num10;
        Integer num21 = (65536 & i11) != 0 ? null : num11;
        Integer num22 = (i11 & 131072) == 0 ? num12 : null;
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.f19314a = num;
        this.f19315b = num13;
        this.f19316c = num14;
        this.f19317d = num15;
        this.f19318e = false;
        this.f19319f = contentDescription;
        this.f19320g = num16;
        this.f19321h = num17;
        this.f19322i = num18;
        this.f19323j = num19;
        this.k = num9;
        this.f19324l = num20;
        this.f19325m = num21;
        this.f19326n = num22;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (Intrinsics.areEqual(this.f19314a, aVar.f19314a) && Intrinsics.areEqual(this.f19315b, aVar.f19315b) && Intrinsics.areEqual(this.f19316c, aVar.f19316c) && Intrinsics.areEqual(this.f19317d, aVar.f19317d) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && this.f19318e == aVar.f19318e && Intrinsics.areEqual(this.f19319f, aVar.f19319f) && Intrinsics.areEqual(this.f19320g, aVar.f19320g) && Intrinsics.areEqual(this.f19321h, aVar.f19321h) && Intrinsics.areEqual(this.f19322i, aVar.f19322i) && Intrinsics.areEqual(this.f19323j, aVar.f19323j) && Intrinsics.areEqual(this.k, aVar.k) && Intrinsics.areEqual(this.f19324l, aVar.f19324l) && Intrinsics.areEqual(this.f19325m, aVar.f19325m) && Intrinsics.areEqual(this.f19326n, aVar.f19326n)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        Integer num = this.f19314a;
        int iHashCode2 = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f19315b;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f19316c;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f19317d;
        int iHashCode5 = (this.f19319f.hashCode() + k2.a.U((iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 28629151, 31, this.f19318e)) * 31;
        Integer num5 = this.f19320g;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f19321h;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.f19322i;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.f19323j;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.k;
        int iHashCode10 = (iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.f19324l;
        int iHashCode11 = (iHashCode10 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.f19325m;
        int iHashCode12 = (iHashCode11 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.f19326n;
        if (num12 != null) {
            iHashCode = num12.hashCode();
        }
        return iHashCode12 + iHashCode;
    }

    public final String toString() {
        return "VectorTextViewParams(drawableStartRes=" + this.f19314a + ", drawableEndRes=" + this.f19315b + ", drawableBottomRes=" + this.f19316c + ", drawableTopRes=" + this.f19317d + ", drawableStart=null, drawableEnd=null, drawableBottom=null, drawableTop=null, isRtlLayout=" + this.f19318e + ", contentDescription=" + ((Object) this.f19319f) + ", compoundDrawablePadding=" + this.f19320g + ", iconWidth=" + this.f19321h + ", iconHeight=" + this.f19322i + ", compoundDrawablePaddingRes=" + this.f19323j + ", tintColor=" + this.k + ", widthRes=" + this.f19324l + ", heightRes=" + this.f19325m + ", squareSizeRes=" + this.f19326n + ")";
    }
}
