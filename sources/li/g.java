package li;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.miui.penengine.touchfilm.MiuiTouchFilmUtils;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f27738a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Looper looper) {
        super(new Handler(looper));
        this.f27738a = hVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5, Uri uri) {
        StringBuilder sb2;
        int i11;
        super.onChange(z5, uri);
        boolean zEquals = Settings.System.getUriFor("stylus_double_click_status").equals(uri);
        boolean z11 = true;
        h hVar = this.f27738a;
        if (zEquals) {
            hVar.f27744e = Settings.System.getInt(hVar.f27740a, "stylus_double_click_status", 1);
            Set set = h.f27739h;
            sb2 = new StringBuilder("Update stylus double click status, status = ");
            i11 = hVar.f27744e;
        } else {
            if (!Settings.System.getUriFor("stylus_pinch_status").equals(uri)) {
                if (!Settings.System.getUriFor("stylus_hover_enable").equals(uri) && !Settings.System.getUriFor("stylus_brush_preview_enable").equals(uri)) {
                    Set set2 = h.f27739h;
                    return;
                }
                int i12 = Settings.System.getInt(hVar.f27740a, "stylus_hover_enable", 1);
                int i13 = Settings.System.getInt(hVar.f27740a, "stylus_brush_preview_enable", 1);
                if (i12 == 0 || i13 == 0) {
                    z11 = false;
                }
                Set set3 = h.f27739h;
                MiuiTouchFilmUtils.TouchFilmListener touchFilmListener = hVar.f27742c;
                if (touchFilmListener != null) {
                    touchFilmListener.onBrushPreviewChanged(z11);
                }
                return;
            }
            hVar.f27743d = Settings.System.getInt(hVar.f27740a, "stylus_pinch_status", 0);
            Set set4 = h.f27739h;
            sb2 = new StringBuilder("Update stylus pinch status, status = ");
            i11 = hVar.f27743d;
        }
        sb2.append(i11);
    }
}
