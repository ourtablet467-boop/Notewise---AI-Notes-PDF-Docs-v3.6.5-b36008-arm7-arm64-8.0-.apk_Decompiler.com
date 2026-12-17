package com.miui.penengine.touchfilm;

import android.content.Context;
import android.view.KeyEvent;
import ii.d;
import li.g;
import li.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiTouchFilmUtils {
    public static final int SHOW_BRUSH_SETTINGS = 4;
    public static final int SHOW_COLOR_WHEEL = 3;
    public static final int STYLUS_SLIDE_DOWN = 6;
    public static final int STYLUS_SLIDE_UP = 5;
    public static final int SWITCH_BETWEEN_BRUSH_AND_ERASER = 1;
    public static final int SWITCH_TO_PREVIOUS_BRUSH = 2;
    private static final String TAG = "MiuiTouchFilmUtils";
    public static final int UNKNOWN_SETTINGS_FUNCTION = 0;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public interface TouchFilmListener {
        void onBrushPreviewChanged(boolean z5);

        void onTouchFilmTriggered(int i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean init(Context context, TouchFilmListener touchFilmListener) {
        try {
            d dVarE = d.e();
            boolean zC = dVarE.c(context, 4);
            h hVar = d.f23378r;
            if (hVar == null || !zC) {
                return false;
            }
            hVar.a(context, touchFilmListener);
            dVarE.d(true);
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void onDestroy() {
        try {
            d dVarE = d.e();
            h hVar = d.f23378r;
            if (hVar != null) {
                g gVar = hVar.f27741b;
                if (gVar != null && hVar.f27742c != null && hVar.f27740a != null && hVar.f27746g) {
                    gVar.f27738a.f27740a.unregisterContentObserver(gVar);
                    hVar.f27742c = null;
                    hVar.f27741b = null;
                    hVar.f27740a = null;
                    hVar.f27746g = false;
                }
                dVarE.d(false);
            }
            dVarE.a(4);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        try {
            h hVar = d.f23378r;
            if (hVar == null) {
                return false;
            }
            return hVar.b(keyEvent);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
