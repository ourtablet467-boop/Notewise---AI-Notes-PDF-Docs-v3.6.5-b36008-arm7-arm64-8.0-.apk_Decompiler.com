package h4;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f21726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f21727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21732h;

    public b(int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        this.f21725a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f21726b = arrayList2;
        StringBuilder sb2 = new StringBuilder();
        this.f21727c = sb2;
        this.f21731g = i11;
        arrayList.clear();
        arrayList2.clear();
        sb2.setLength(0);
        this.f21728d = 15;
        this.f21729e = 0;
        this.f21730f = 0;
        this.f21732h = i12;
    }

    public final void a(char c8) {
        StringBuilder sb2 = this.f21727c;
        if (sb2.length() < 32) {
            sb2.append(c8);
        }
    }

    public final void b() {
        StringBuilder sb2 = this.f21727c;
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - 1, length);
            ArrayList arrayList = this.f21725a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i11 = aVar.f21724c;
                if (i11 != length) {
                    break;
                }
                aVar.f21724c = i11 - 1;
            }
        }
    }

    public final m2.b c(int i11) {
        int i12;
        float f10;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i13 = 0;
        while (true) {
            ArrayList arrayList = this.f21726b;
            if (i13 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i13));
            spannableStringBuilder.append('\n');
            i13++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i14 = this.f21729e + this.f21730f;
        int length = (32 - i14) - spannableStringBuilder.length();
        int i15 = i14 - length;
        if (i11 != Integer.MIN_VALUE) {
            i12 = i11;
        } else if (this.f21731g != 2 || (Math.abs(i15) >= 3 && length >= 0)) {
            i12 = (this.f21731g != 2 || i15 <= 0) ? 0 : 2;
        } else {
            i12 = 1;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                i14 = 32 - length;
            }
            f10 = ((i14 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f10 = 0.5f;
        }
        float f11 = f10;
        int i16 = this.f21728d;
        if (i16 > 7) {
            i16 -= 17;
        } else if (this.f21731g == 1) {
            i16 -= this.f21732h - 1;
        }
        return new m2.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i16, 1, IntCompanionObject.MIN_VALUE, f11, i12, IntCompanionObject.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, IntCompanionObject.MIN_VALUE, 0.0f, 0);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f21727c);
        int length = spannableStringBuilder.length();
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = 0;
        int i16 = 0;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.f21725a;
            if (i15 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i15);
            boolean z11 = aVar.f21723b;
            int i17 = aVar.f21722a;
            if (i17 != 8) {
                boolean z12 = i17 == 7;
                if (i17 != 7) {
                    i14 = c.B[i17];
                }
                z5 = z12;
            }
            int i18 = aVar.f21724c;
            i15++;
            if (i18 != (i15 < arrayList.size() ? ((a) arrayList.get(i15)).f21724c : length)) {
                if (i11 != -1 && !z11) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i18, 33);
                    i11 = -1;
                } else if (i11 == -1 && z11) {
                    i11 = i18;
                }
                if (i12 != -1 && !z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i12, i18, 33);
                    i12 = -1;
                } else if (i12 == -1 && z5) {
                    i12 = i18;
                }
                if (i14 != i13) {
                    if (i13 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i13), i16, i18, 33);
                    }
                    i13 = i14;
                    i16 = i18;
                }
            }
        }
        if (i11 != -1 && i11 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i11, length, 33);
        }
        if (i12 != -1 && i12 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
        }
        if (i16 != length && i13 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i13), i16, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f21725a.isEmpty() && this.f21726b.isEmpty() && this.f21727c.length() == 0;
    }
}
