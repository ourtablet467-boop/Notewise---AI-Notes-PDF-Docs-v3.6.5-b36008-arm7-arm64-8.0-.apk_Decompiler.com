package com.huawei.stylus.penengine.estimate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HwMotionEventInfo {
    private float mAxisX;
    private float mAxisY;
    private long mEventTime;
    private float mPress;
    private float mTilt;

    public HwMotionEventInfo(float f10, float f11, float f12, float f13, long j11) {
        this.mAxisX = f10;
        this.mAxisY = f11;
        this.mPress = f12;
        this.mTilt = f13;
        this.mEventTime = j11;
    }

    public long getEventTime() {
        return this.mEventTime;
    }

    public float getPress() {
        return this.mPress;
    }

    public float getTilt() {
        return this.mTilt;
    }

    public float getX() {
        return this.mAxisX;
    }

    public float getY() {
        return this.mAxisY;
    }

    public void setEventTime(long j11) {
        this.mEventTime = j11;
    }

    public void setPress(float f10) {
        this.mPress = f10;
    }

    public void setTilt(float f10) {
        this.mTilt = f10;
    }

    public void setX(float f10) {
        this.mAxisX = f10;
    }

    public void setY(float f10) {
        this.mAxisY = f10;
    }

    public String toString() {
        return "time: " + this.mEventTime + "point: " + this.mAxisX + ", " + this.mAxisY;
    }
}
