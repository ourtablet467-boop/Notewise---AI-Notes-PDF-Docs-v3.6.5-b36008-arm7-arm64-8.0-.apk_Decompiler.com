package com.miui.penengine.ocr;

import android.content.Context;
import com.google.firebase.storage.j;
import ii.d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiRecognize {
    private static final String TAG = "MiuiRecognize";

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void destroyTextRecognize() {
        Method method;
        Object obj;
        try {
            j jVar = d.f23377q;
            if (jVar != null && j.f9718c != null && (method = j.f9720e) != null && (obj = jVar.f9722a) != null) {
                try {
                    method.invoke(obj, null);
                    jVar.f9723b = false;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean isFeatureEnable(Context context) {
        try {
            boolean z5 = false;
            if (!d.f()) {
                return false;
            }
            j jVar = d.f23377q;
            if (jVar == null) {
                return false;
            }
            Constructor constructor = j.f9721f;
            if (constructor != null) {
                if (!jVar.f9723b) {
                    try {
                        jVar.f9722a = constructor.newInstance(context);
                        jVar.f9723b = true;
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
                z5 = true;
            }
            return z5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized String recognizeText(MiuiInk miuiInk) {
        Method method;
        Object obj;
        try {
            j jVar = d.f23377q;
            String str = null;
            if (jVar == null) {
                return null;
            }
            if (j.f9718c != null && (method = j.f9719d) != null && (obj = jVar.f9722a) != null) {
                try {
                    str = (String) method.invoke(obj, miuiInk.getStrokes());
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return str;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
