package com.miui.penengine.facade.algorithm;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class JNIPathEstimateInterface {
    static {
        System.loadLibrary("estimate_interface");
    }

    public static native int init(AssetManager assetManager, String str, int i11, boolean z5);

    public static native boolean isEstimateSystemSoEnable();

    public static native float[] runModel(float[] fArr, int i11, int i12);
}
