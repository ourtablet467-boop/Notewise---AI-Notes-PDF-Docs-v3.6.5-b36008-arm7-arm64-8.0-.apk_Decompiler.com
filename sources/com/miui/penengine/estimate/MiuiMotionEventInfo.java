package com.miui.penengine.estimate;

import android.view.MotionEvent;
import ii.d;
import java.lang.reflect.Constructor;
import ki.a;
import ki.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiMotionEventInfo {
    public static final float DEFAULT_ORIENTATION = 0.7853982f;
    public static final float DEFAULT_PRESSURE = 1.0f;
    public static final float DEFAULT_TILT = 0.5f;
    private a miuiMotionEvent;

    public MiuiMotionEventInfo(float f10, float f11, long j11) {
        this(f10, f11, j11, 2);
    }

    public static MiuiMotionEventInfo createByMotionEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action != 2 && action != 0 && action != 1) {
            return null;
        }
        if (motionEvent.getToolType(0) != 1) {
            z5 = false;
        }
        return new MiuiMotionEventInfo(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime(), z5 ? 1.0f : motionEvent.getPressure(), z5 ? 0.5f : motionEvent.getAxisValue(25), z5 ? 0.7853982f : motionEvent.getOrientation(), motionEvent.getAction(), false);
    }

    public float distanceTo(MiuiMotionEventInfo miuiMotionEventInfo) {
        if (miuiMotionEventInfo == null) {
            return 0.0f;
        }
        float x8 = miuiMotionEventInfo.getX();
        float y7 = miuiMotionEventInfo.getY();
        float x11 = getX();
        return (float) Math.sqrt(Math.pow(y7 - getY(), 2.0d) + Math.pow(x8 - x11, 2.0d));
    }

    public Object getMiuiMotionEvent() {
        if (d.f()) {
            return this.miuiMotionEvent.e();
        }
        return null;
    }

    public int getMotionAction() {
        return this.miuiMotionEvent.g();
    }

    public float getOrientation() {
        return this.miuiMotionEvent.c();
    }

    public float getPressure() {
        return this.miuiMotionEvent.b();
    }

    public float getTilt() {
        return this.miuiMotionEvent.h();
    }

    public long getTime() {
        return this.miuiMotionEvent.i();
    }

    public float getX() {
        return this.miuiMotionEvent.a();
    }

    public float getY() {
        return this.miuiMotionEvent.f();
    }

    public boolean isHistoryPoint() {
        return this.miuiMotionEvent.d();
    }

    public float timeDifferenceTo(MiuiMotionEventInfo miuiMotionEventInfo) {
        if (miuiMotionEventInfo == null) {
            return 0.0f;
        }
        return Math.abs(miuiMotionEventInfo.getTime() - getTime());
    }

    public String toString() {
        float x8 = getX();
        float y7 = getY();
        long time = getTime();
        float tilt = getTilt();
        return "MiuiMotionEventInfo{x=" + x8 + ", y=" + y7 + ", time=" + time + ", pressure=" + getPressure() + ", tilt=" + tilt + ", motionAction=" + getMotionAction() + ", historyPoint=" + isHistoryPoint() + '}';
    }

    public MiuiMotionEventInfo(float f10, float f11, long j11, float f12, float f13, float f14, int i11, boolean z5) {
        if (!d.f()) {
            this.miuiMotionEvent = new b(f10, f11, j11, f12, f13, f14, i11, z5);
            return;
        }
        ki.d dVar = new ki.d();
        Constructor constructor = ki.d.f26527j;
        if (constructor != null && ki.d.k != null) {
            try {
                dVar.f26528a = constructor.newInstance(Float.valueOf(f10), Float.valueOf(f11), Long.valueOf(j11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Integer.valueOf(i11), Boolean.valueOf(z5));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        this.miuiMotionEvent = dVar;
    }

    public static MiuiMotionEventInfo createByMotionEvent(MotionEvent motionEvent, int i11) {
        if (motionEvent.getAction() != 2) {
            return null;
        }
        boolean z5 = false;
        if (motionEvent.getToolType(0) == 1) {
            z5 = true;
        }
        return new MiuiMotionEventInfo(motionEvent.getHistoricalX(i11), motionEvent.getHistoricalY(i11), motionEvent.getHistoricalEventTime(i11), z5 ? 1.0f : motionEvent.getHistoricalPressure(i11), z5 ? 0.5f : motionEvent.getHistoricalAxisValue(25, i11), z5 ? 0.7853982f : motionEvent.getHistoricalOrientation(i11), 2, true);
    }

    public MiuiMotionEventInfo(float f10, float f11, long j11, int i11) {
        this(f10, f11, j11, 1.0f, 0.5f, 0.7853982f, i11, false);
    }

    public MiuiMotionEventInfo(Object obj) {
        if (d.f()) {
            ki.d dVar = new ki.d();
            dVar.f26528a = obj;
            this.miuiMotionEvent = dVar;
        }
    }
}
