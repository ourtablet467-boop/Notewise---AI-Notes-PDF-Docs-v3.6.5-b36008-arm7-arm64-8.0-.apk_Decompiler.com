package com.yygg.note.app.home.breadcrumb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import cy.f2;
import java.util.function.Consumer;
import kp.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class BreadcrumbView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Consumer f14990b;

    public BreadcrumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        setGravity(16);
    }

    public void setOnItemClickedListener(Consumer<f2> consumer) {
        this.f14990b = consumer;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof a) {
                ((a) childAt).setOnClickListener(consumer);
            }
        }
    }
}
