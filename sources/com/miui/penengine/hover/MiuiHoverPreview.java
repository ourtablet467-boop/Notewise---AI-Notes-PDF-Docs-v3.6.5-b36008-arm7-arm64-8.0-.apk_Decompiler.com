package com.miui.penengine.hover;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import li.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiHoverPreview {
    private static final String TAG = "MiuiHoverPreview";
    private static d sBrushPreview;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void destroy() {
        try {
            d dVar = sBrushPreview;
            if (dVar != null) {
                ViewParent parent = dVar.f27727h.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    dVar.f27726g = viewGroup;
                    viewGroup.removeView(dVar);
                }
                Bitmap bitmap = dVar.f27721b;
                if (bitmap != null) {
                    bitmap.recycle();
                    dVar.f27721b = null;
                }
                sBrushPreview = null;
            }
        } finally {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized d getPreviewBrush() {
        try {
        } finally {
        }
        return sBrushPreview;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void init(Context context, View view) {
        try {
            if (sBrushPreview == null) {
                sBrushPreview = new d(context, view);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void setBrush(Bitmap bitmap) {
        try {
            d dVar = sBrushPreview;
            if (dVar != null) {
                dVar.setHoverBrush(bitmap);
            }
        } finally {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void sizeBrush(float f10) {
        try {
            d dVar = sBrushPreview;
            if (dVar != null) {
                dVar.f27725f = f10;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
