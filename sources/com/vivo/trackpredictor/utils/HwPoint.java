package com.vivo.trackpredictor.utils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HwPoint {
    private float pointX = 0.0f;
    private float pointY = 0.0f;
    private int actionCode = 0;
    private int pointTime = (int) System.currentTimeMillis();
    private float pressure = 0.0f;

    public int getActionCode() {
        return this.actionCode;
    }

    public float getPointPressure() {
        return this.pressure;
    }

    public int getPointTime() {
        return this.pointTime;
    }

    public float getPointX() {
        return this.pointX;
    }

    public float getPointY() {
        return this.pointY;
    }

    public void setActionCode(int i11) {
        this.actionCode = i11;
    }

    public void setPointTime(int i11) {
        this.pointTime = i11;
    }

    public void setPointX(float f10) {
        this.pointX = f10;
    }

    public void setPointY(float f10) {
        this.pointY = f10;
    }

    public void setPressure(float f10) {
        this.pressure = f10;
    }
}
