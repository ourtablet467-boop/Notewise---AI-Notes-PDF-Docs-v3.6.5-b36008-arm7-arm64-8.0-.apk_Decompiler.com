package com.yygg.note.app.note.indicator;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class ImageScanIndicatorView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f15108b;

    public ImageScanIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ImageView imageView = new ImageView(context);
        this.f15108b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f15108b.setImageResource(R.drawable.image_scan_indicator);
        addView(this.f15108b);
    }
}
