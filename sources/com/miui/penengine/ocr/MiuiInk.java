package com.miui.penengine.ocr;

import android.graphics.PointF;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class MiuiInk {
    private final List<List<PointF>> strokes;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static class Builder {
        private final List<List<PointF>> strokes = new LinkedList();

        public Builder addStroke(Stroke stroke) {
            this.strokes.add(stroke.b());
            return this;
        }

        public MiuiInk build() {
            return new MiuiInk(new ArrayList(this.strokes));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static class Stroke {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<PointF> f14803a;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static class Builder {
            private final List<PointF> points = new LinkedList();

            public Builder addPoint(MotionEvent motionEvent) {
                this.points.add(new PointF(motionEvent.getX(), motionEvent.getY()));
                return this;
            }

            public Stroke build() {
                return new Stroke(new ArrayList(this.points));
            }
        }

        public Stroke(List<PointF> list) {
            this.f14803a = list;
        }

        public static Builder a() {
            return new Builder();
        }

        public List<PointF> b() {
            return this.f14803a;
        }
    }

    private MiuiInk(List<List<PointF>> list) {
        this.strokes = list;
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<List<PointF>> getStrokes() {
        return this.strokes;
    }

    public int getStrokesCount() {
        return this.strokes.size();
    }
}
