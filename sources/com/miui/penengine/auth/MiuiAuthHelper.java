package com.miui.penengine.auth;

import android.content.Context;
import ii.d;
import java.lang.reflect.Method;
import li.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiAuthHelper {
    private static final String TAG = "MiuiAuthHelper";

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public interface AuthResultListener {
        void onAuthComplete(boolean z5);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void destroyAuthService() {
        Method method;
        Object obj;
        try {
            f fVar = d.f23380t;
            if (fVar != null && (method = f.f27732f) != null && (obj = fVar.f27735a) != null) {
                fVar.f27737c = null;
                try {
                    method.invoke(obj, null);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean initAuthService(Context context, AuthResultListener authResultListener) {
        try {
            boolean z5 = false;
            if (!d.f()) {
                return false;
            }
            f fVar = d.f23380t;
            if (fVar == null) {
                return false;
            }
            Object obj = fVar.f27735a;
            if (f.f27731e != null && obj != null && authResultListener != null && context != null) {
                fVar.f27737c = authResultListener;
                try {
                    f.f27731e.invoke(obj, context, context.getPackageName(), 0, fVar.f27736b, Boolean.FALSE);
                    z5 = true;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return z5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void runAuthConnect() {
        Method method;
        Object obj;
        try {
            f fVar = d.f23380t;
            if (fVar != null && (method = f.f27733g) != null && (obj = fVar.f27735a) != null) {
                try {
                    method.invoke(obj, null);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
