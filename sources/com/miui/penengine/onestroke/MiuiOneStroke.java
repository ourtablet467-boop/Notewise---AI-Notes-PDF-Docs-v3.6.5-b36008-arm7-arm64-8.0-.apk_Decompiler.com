package com.miui.penengine.onestroke;

import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import ia.b;
import ii.d;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiOneStroke {
    private static final String TAG = "MiuiOneStroke";

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized int destroyShapeRecognize() {
        Object obj;
        try {
            b bVar = d.f23376p;
            int iIntValue = -1;
            if (bVar == null) {
                return -1;
            }
            Method method = b.f23229d;
            if (method != null && (obj = bVar.f23235a) != null) {
                try {
                    Object objInvoke = method.invoke(obj, null);
                    iIntValue = objInvoke != null ? ((Integer) objInvoke).intValue() : -10;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return iIntValue;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized Path getPath() {
        Object obj;
        try {
            b bVar = d.f23376p;
            Path path = null;
            if (bVar == null) {
                return null;
            }
            Method method = b.f23232g;
            if (method != null && (obj = bVar.f23235a) != null) {
                try {
                    path = (Path) method.invoke(obj, null);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return path;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004e A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:4:0x0005, B:12:0x0014, B:14:0x001a, B:16:0x0022, B:31:0x004e, B:33:0x0054, B:37:0x005c, B:39:0x0069, B:46:0x007b, B:20:0x002c, B:22:0x0034, B:29:0x0047), top: B:70:0x0005, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0078 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean isFeatureEnable(Context context) {
        boolean z5;
        Method method;
        Object obj;
        Object obj2;
        try {
            if (!d.f()) {
                return false;
            }
            b bVar = d.f23376p;
            if (bVar == null) {
                return false;
            }
            Method method2 = b.f23233h;
            boolean z11 = true;
            if (method2 != null && (obj2 = bVar.f23235a) != null) {
                try {
                    Object objInvoke = method2.invoke(obj2, null);
                    if (objInvoke != null && ((Boolean) objInvoke).booleanValue()) {
                        z5 = true;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                if (z5) {
                    method = b.f23228c;
                    if (method == null && (obj = bVar.f23235a) != null) {
                        try {
                            Object objInvoke2 = method.invoke(obj, context);
                            if (objInvoke2 == null || !((Boolean) objInvoke2).booleanValue()) {
                            }
                        } catch (Exception e11) {
                            e11.getMessage();
                        }
                        if (!z11) {
                            return false;
                        }
                    }
                    if (!z11) {
                        return false;
                    }
                }
                return z5;
            }
            z5 = false;
            if (z5) {
                method = b.f23228c;
                z11 = method == null ? false : false;
                if (!z11) {
                    return false;
                }
            }
            return z5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void processTouchEvent(MotionEvent motionEvent) {
        Method method;
        Object obj;
        try {
            b bVar = d.f23376p;
            if (bVar != null && (method = b.f23234i) != null && (obj = bVar.f23235a) != null) {
                try {
                    method.invoke(obj, motionEvent);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void setStopTime(int i11) {
        Method method;
        Object obj;
        try {
            b bVar = d.f23376p;
            if (bVar != null && (method = b.f23231f) != null && (obj = bVar.f23235a) != null) {
                try {
                    method.invoke(obj, Integer.valueOf(i11));
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
