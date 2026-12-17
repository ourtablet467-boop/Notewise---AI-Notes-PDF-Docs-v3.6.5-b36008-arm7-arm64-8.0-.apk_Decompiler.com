package com.miui.penengine.colorpick;

import android.content.Context;
import android.graphics.ColorSpace;
import android.os.RemoteException;
import ii.d;
import li.a;
import ni.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiColorPick {
    private static final String TAG = "MiuiColorPick";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public interface ColorListener {
        void onChange(ColorSpace colorSpace, int i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void destroy() {
        try {
            d dVarE = d.e();
            a aVar = dVarE.f23385d ? dVarE.f23390i : null;
            if (aVar != null) {
                aVar.f27716a = null;
                dVarE.a(2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean init(Context context) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return d.e().c(context, 2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void registerColorListener(ColorListener colorListener) {
        try {
            d dVarE = d.e();
            a aVar = dVarE.f23385d ? dVarE.f23390i : null;
            if (aVar != null) {
                aVar.f27716a = colorListener;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean triggerColorPicking() {
        int iG;
        try {
            c cVar = d.e().f23389h;
            iG = -1;
            if (cVar != null) {
                try {
                    iG = ((ni.a) cVar).G(0, 0);
                } catch (RemoteException e10) {
                    e10.toString();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return iG == 0;
    }
}
