package v0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d, f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41808b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ClipData f41809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f41812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f41813g;

    public /* synthetic */ e() {
    }

    @Override // v0.f
    public int a() {
        return this.f41810d;
    }

    @Override // v0.f
    public ClipData b() {
        return this.f41809c;
    }

    @Override // v0.d
    public g build() {
        return new g(new e(this));
    }

    @Override // v0.d
    public void c(Uri uri) {
        this.f41812f = uri;
    }

    @Override // v0.d
    public void d(int i11) {
        this.f41811e = i11;
    }

    @Override // v0.f
    public int e() {
        return this.f41811e;
    }

    @Override // v0.f
    public ContentInfo f() {
        return null;
    }

    @Override // v0.d
    public void setExtras(Bundle bundle) {
        this.f41813g = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f41808b) {
            case 1:
                Uri uri = this.f41812f;
                StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
                sb2.append(this.f41809c.getDescription());
                sb2.append(", source=");
                int i11 = this.f41810d;
                if (i11 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i11 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i11 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i11 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i11 != 4) {
                    strValueOf = i11 != 5 ? String.valueOf(i11) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb2.append(strValueOf);
                sb2.append(", flags=");
                int i12 = this.f41811e;
                sb2.append((i12 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i12));
                String str2 = "";
                if (uri == null) {
                    str = str2;
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb2.append(str);
                if (this.f41813g != null) {
                    str2 = ", hasExtras";
                }
                return a2.b.k(sb2, str2, "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public e(e eVar) {
        ClipData clipData = eVar.f41809c;
        clipData.getClass();
        this.f41809c = clipData;
        int i11 = eVar.f41810d;
        if (i11 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i11 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f41810d = i11;
        int i12 = eVar.f41811e;
        if ((i12 & 1) == i12) {
            this.f41811e = i12;
            this.f41812f = eVar.f41812f;
            this.f41813g = eVar.f41813g;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i12) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
