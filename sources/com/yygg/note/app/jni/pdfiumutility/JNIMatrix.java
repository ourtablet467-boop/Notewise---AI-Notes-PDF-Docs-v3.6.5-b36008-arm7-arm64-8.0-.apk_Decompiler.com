package com.yygg.note.app.jni.pdfiumutility;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class JNIMatrix {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f15011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f15012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f15014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f15015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15016f;

    public JNIMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        this.f15011a = fArr[0];
        this.f15012b = fArr[3];
        this.f15013c = fArr[1];
        this.f15014d = fArr[4];
        this.f15015e = fArr[2];
        this.f15016f = fArr[5];
    }

    public Matrix toGraphicsMatrix() {
        float[] fArr = {this.f15011a, this.f15013c, this.f15015e, this.f15012b, this.f15014d, this.f15016f, 0.0f, 0.0f, 1.0f};
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public JNIMatrix(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f15011a = f10;
        this.f15012b = f11;
        this.f15013c = f12;
        this.f15014d = f13;
        this.f15015e = f14;
        this.f15016f = f15;
    }
}
