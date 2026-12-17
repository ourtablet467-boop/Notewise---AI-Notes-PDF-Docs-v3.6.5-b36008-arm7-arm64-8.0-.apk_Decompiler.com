package k4;

import android.graphics.Color;
import oa.uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f25806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f25807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f25809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f25810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f25813j;

    public d(String str, int i11, Integer num, Integer num2, float f10, boolean z5, boolean z11, boolean z12, boolean z13, int i12) {
        this.f25804a = str;
        this.f25805b = i11;
        this.f25806c = num;
        this.f25807d = num2;
        this.f25808e = f10;
        this.f25809f = z5;
        this.f25810g = z11;
        this.f25811h = z12;
        this.f25812i = z13;
        this.f25813j = i12;
    }

    public static int a(String str) {
        try {
            int i11 = Integer.parseInt(str.trim());
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i11;
            }
        } catch (NumberFormatException unused) {
        }
        k2.a.e0("Ignoring unknown alignment: ", str);
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i11 = Integer.parseInt(str);
            return i11 == 1 || i11 == -1;
        } catch (NumberFormatException e10) {
            n2.a.v("Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j11 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            tc.b.e(j11 <= 4294967295L);
            return Integer.valueOf(Color.argb(uc.b(((j11 >> 24) & 255) ^ 255), uc.b(j11 & 255), uc.b((j11 >> 8) & 255), uc.b((j11 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            n2.a.v("Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
