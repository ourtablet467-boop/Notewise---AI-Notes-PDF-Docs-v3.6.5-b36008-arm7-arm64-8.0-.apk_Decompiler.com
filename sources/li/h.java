package li;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.view.KeyEvent;
import com.miui.penengine.touchfilm.MiuiTouchFilmUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Set f27739h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ContentResolver f27740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f27741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MiuiTouchFilmUtils.TouchFilmListener f27742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27746g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        Object[] objArr = {194, 195, 196, 197};
        HashSet hashSet = new HashSet(4);
        for (int i11 = 0; i11 < 4; i11++) {
            Object obj = objArr[i11];
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException(a2.b.i(obj, "duplicate element: "));
            }
        }
        f27739h = Collections.unmodifiableSet(hashSet);
    }

    public final void a(Context context, MiuiTouchFilmUtils.TouchFilmListener touchFilmListener) {
        if (context != null && !this.f27746g) {
            this.f27742c = touchFilmListener;
            this.f27740a = context.getContentResolver();
            g gVar = new g(this, context.getMainLooper());
            this.f27741b = gVar;
            this.f27740a.registerContentObserver(Settings.System.getUriFor("stylus_pinch_status"), false, gVar);
            this.f27740a.registerContentObserver(Settings.System.getUriFor("stylus_double_click_status"), false, gVar);
            this.f27740a.registerContentObserver(Settings.System.getUriFor("stylus_hover_enable"), false, gVar);
            this.f27740a.registerContentObserver(Settings.System.getUriFor("stylus_brush_preview_enable"), false, gVar);
            gVar.onChange(false, Settings.System.getUriFor("stylus_pinch_status"));
            gVar.onChange(false, Settings.System.getUriFor("stylus_double_click_status"));
            gVar.onChange(false, Settings.System.getUriFor("stylus_hover_enable"));
            this.f27746g = true;
        }
    }

    public final boolean b(KeyEvent keyEvent) {
        MiuiTouchFilmUtils.TouchFilmListener touchFilmListener;
        MiuiTouchFilmUtils.TouchFilmListener touchFilmListener2;
        int i11;
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        int i12 = 0;
        if (!f27739h.contains(Integer.valueOf(keyCode))) {
            return false;
        }
        switch (keyCode) {
            case 194:
                int i13 = this.f27743d;
                if (i13 != 0) {
                    MiuiTouchFilmUtils.TouchFilmListener touchFilmListener3 = this.f27742c;
                    if (touchFilmListener3 != null && action == 0 && !this.f27745f) {
                        this.f27745f = true;
                        if (i13 <= 4) {
                            i12 = i13;
                        }
                        touchFilmListener3.onTouchFilmTriggered(i12);
                        return true;
                    }
                    if (action == 1) {
                        this.f27745f = false;
                    }
                }
                return true;
            case 195:
                int i14 = this.f27744e;
                if (i14 != 0 && (touchFilmListener = this.f27742c) != null && action == 0) {
                    if (i14 <= 4) {
                        i12 = i14;
                    }
                    touchFilmListener.onTouchFilmTriggered(i12);
                    return true;
                }
                return true;
            case 196:
                touchFilmListener2 = this.f27742c;
                if (touchFilmListener2 != null && action == 0) {
                    i11 = 5;
                    touchFilmListener2.onTouchFilmTriggered(i11);
                    return true;
                }
                return true;
            case 197:
                touchFilmListener2 = this.f27742c;
                if (touchFilmListener2 != null && action == 0) {
                    i11 = 6;
                    touchFilmListener2.onTouchFilmTriggered(i11);
                    return true;
                }
                return true;
            default:
                return true;
        }
    }
}
