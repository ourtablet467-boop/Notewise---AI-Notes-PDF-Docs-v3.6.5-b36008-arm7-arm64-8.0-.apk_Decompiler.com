package p4;

import android.text.Layout;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f34236c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34234a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34235b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34237d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34238e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34239f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34240g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f34241h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34242i = IntCompanionObject.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34243j = 1.0f;
    public int k = IntCompanionObject.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x010b  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final m2.a a() {
        Layout.Alignment alignment;
        CharSequence charSequence;
        float f10 = this.f34241h;
        float f11 = -3.4028235E38f;
        if (f10 == -3.4028235E38f) {
            int i11 = this.f34237d;
            if (i11 != 4) {
                f10 = i11 != 5 ? 0.5f : 1.0f;
            } else {
                f10 = 0.0f;
            }
        }
        int i12 = this.f34242i;
        if (i12 == Integer.MIN_VALUE) {
            int i13 = this.f34237d;
            if (i13 == 1) {
                i12 = 0;
            } else if (i13 == 3) {
                i12 = 2;
            } else if (i13 == 4) {
                i12 = 0;
            } else if (i13 != 5) {
                i12 = 1;
            } else {
                i12 = 2;
            }
        }
        m2.a aVar = new m2.a();
        int i14 = this.f34237d;
        if (i14 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i14 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i14 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i14 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i14 != 5) {
            k2.a.c0(i14, "Unknown textAlignment: ");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        aVar.f28271c = alignment;
        float f12 = this.f34238e;
        int i15 = this.f34239f;
        if (f12 == -3.4028235E38f || i15 != 0 || (f12 >= 0.0f && f12 <= 1.0f)) {
            if (f12 != -3.4028235E38f) {
                f11 = f12;
            } else if (i15 == 0) {
            }
            aVar.f28273e = f11;
            aVar.f28274f = i15;
            aVar.f28275g = this.f34240g;
            aVar.f28276h = f10;
            aVar.f28277i = i12;
            float f13 = this.f34243j;
            if (i12 != 0) {
                f10 = 1.0f - f10;
            } else if (i12 != 1) {
                if (i12 == 2) {
                    throw new IllegalStateException(String.valueOf(i12));
                }
            } else if (f10 <= 0.5f) {
                f10 *= 2.0f;
            } else {
                f10 = (1.0f - f10) * 2.0f;
            }
            aVar.f28279l = Math.min(f13, f10);
            aVar.f28283p = this.k;
            charSequence = this.f34236c;
            if (charSequence != null) {
                aVar.f28269a = charSequence;
                aVar.f28270b = null;
            }
            return aVar;
        }
        f11 = 1.0f;
        aVar.f28273e = f11;
        aVar.f28274f = i15;
        aVar.f28275g = this.f34240g;
        aVar.f28276h = f10;
        aVar.f28277i = i12;
        float f14 = this.f34243j;
        if (i12 != 0) {
            f10 = 1.0f - f10;
        } else if (i12 != 1) {
            if (i12 == 2) {
                throw new IllegalStateException(String.valueOf(i12));
            }
        } else if (f10 <= 0.5f) {
            f10 *= 2.0f;
        } else {
            f10 = (1.0f - f10) * 2.0f;
        }
        aVar.f28279l = Math.min(f14, f10);
        aVar.f28283p = this.k;
        charSequence = this.f34236c;
        if (charSequence != null) {
            aVar.f28269a = charSequence;
            aVar.f28270b = null;
        }
        return aVar;
    }
}
