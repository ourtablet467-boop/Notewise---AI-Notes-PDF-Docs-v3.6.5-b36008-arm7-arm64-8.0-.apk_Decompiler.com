package com.yygg.note.app.note.sketchengine.motion.data;

import a2.b;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class SimpleMotionData extends a {
    public static final SimpleMotionData[] EMPTY_ARRAY = new SimpleMotionData[0];
    private final float pressure;
    private final double timeMs;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f15199x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f15200y;

    public SimpleMotionData(float f10, float f11, float f12, double d11) {
        this.f15199x = f10;
        this.f15200y = f11;
        this.pressure = f12;
        this.timeMs = d11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SimpleMotionData) {
            SimpleMotionData simpleMotionData = (SimpleMotionData) obj;
            if (this.f15199x == simpleMotionData.f15199x && this.f15200y == simpleMotionData.f15200y && this.pressure == simpleMotionData.pressure && this.timeMs == simpleMotionData.timeMs) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f10 = this.f15199x;
        float f11 = this.f15200y;
        float f12 = this.pressure;
        double d11 = this.timeMs;
        return Double.hashCode(d11) + b.a(b.a(Float.hashCode(f10) * 31, f11, 31), f12, 31);
    }

    public float pressure() {
        return this.pressure;
    }

    public double timeMs() {
        return this.timeMs;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f15199x), Float.valueOf(this.f15200y), Float.valueOf(this.pressure), Double.valueOf(this.timeMs)};
        String[] strArrSplit = "x;y;pressure;timeMs".length() == 0 ? new String[0] : "x;y;pressure;timeMs".split(";");
        StringBuilder sb2 = new StringBuilder("SimpleMotionData[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public float x() {
        return this.f15199x;
    }

    public float y() {
        return this.f15200y;
    }
}
