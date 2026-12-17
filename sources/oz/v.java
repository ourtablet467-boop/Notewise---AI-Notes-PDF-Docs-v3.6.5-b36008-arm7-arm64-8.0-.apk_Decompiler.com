package oz;

import android.app.UiModeManager;
import android.content.ClipData;
import android.content.Context;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import com.google.common.util.concurrent.a0;
import nz.n1;
import nz.p1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements a0, v0.d, v0.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33744c;

    public v(ko.p pVar) {
        this.f33743b = 0;
        this.f33744c = pVar;
    }

    @Override // v0.f
    public int a() {
        return ((ContentInfo) this.f33744c).getSource();
    }

    @Override // v0.f
    public ClipData b() {
        return ((ContentInfo) this.f33744c).getClip();
    }

    @Override // v0.d
    public v0.g build() {
        return new v0.g(new v(((ContentInfo.Builder) this.f33744c).build()));
    }

    @Override // v0.d
    public void c(Uri uri) {
        ((ContentInfo.Builder) this.f33744c).setLinkUri(uri);
    }

    @Override // v0.d
    public void d(int i11) {
        ((ContentInfo.Builder) this.f33744c).setFlags(i11);
    }

    @Override // v0.f
    public int e() {
        return ((ContentInfo) this.f33744c).getFlags();
    }

    @Override // v0.f
    public ContentInfo f() {
        return (ContentInfo) this.f33744c;
    }

    public void g(LogSessionId logSessionId) {
        tc.b.q(((LogSessionId) this.f33744c).equals(LogSessionId.LOG_SESSION_ID_NONE));
        this.f33744c = logSessionId;
    }

    @Override // com.google.common.util.concurrent.a0
    public void onSuccess(Object obj) {
        p1 p1VarN = ((n1) obj).B().n();
        if (Build.VERSION.SDK_INT < 31) {
            int iOrdinal = p1VarN.ordinal();
            if (iOrdinal == 1) {
                j.m.m(1);
                return;
            } else if (iOrdinal == 2) {
                j.m.m(2);
                return;
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                j.m.m(-1);
                return;
            }
        }
        UiModeManager uiModeManager = (UiModeManager) ((Context) ((ko.p) this.f33744c).f26614c).getSystemService(UiModeManager.class);
        int iOrdinal2 = p1VarN.ordinal();
        if (iOrdinal2 == 1) {
            uiModeManager.setApplicationNightMode(1);
        } else if (iOrdinal2 == 2) {
            uiModeManager.setApplicationNightMode(2);
        } else {
            if (iOrdinal2 != 3) {
                return;
            }
            uiModeManager.setApplicationNightMode(0);
        }
    }

    @Override // v0.d
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f33744c).setExtras(bundle);
    }

    public String toString() {
        switch (this.f33743b) {
            case 3:
                return "ContentInfoCompat{" + ((ContentInfo) this.f33744c) + "}";
            default:
                return super.toString();
        }
    }

    public v() {
        this.f33743b = 1;
        this.f33744c = LogSessionId.LOG_SESSION_ID_NONE;
    }

    public v(ContentInfo contentInfo) {
        this.f33743b = 3;
        contentInfo.getClass();
        this.f33744c = contentInfo;
    }

    public v(ClipData clipData, int i11) {
        this.f33743b = 2;
        this.f33744c = v0.c.a(clipData, i11);
    }

    @Override // com.google.common.util.concurrent.a0
    public void y(Throwable th2) {
    }
}
