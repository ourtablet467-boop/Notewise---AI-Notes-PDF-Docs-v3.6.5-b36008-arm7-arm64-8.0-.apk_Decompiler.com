package com.yygg.note.app.shared.ui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.yygg.note.app.R;
import oa.hd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class FlashcardView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FrameLayout f15470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f15471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Animator f15472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Animator f15473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15474f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public FlashcardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15474f = false;
        LayoutInflater.from(context).inflate(R.layout.view_flashcard, this);
        int i11 = R.id.card_back;
        FrameLayout frameLayout = (FrameLayout) hd.a(this, R.id.card_back);
        if (frameLayout != null) {
            i11 = R.id.card_front;
            FrameLayout frameLayout2 = (FrameLayout) hd.a(this, R.id.card_front);
            if (frameLayout2 != null) {
                this.f15470b = frameLayout2;
                this.f15471c = frameLayout;
                this.f15472d = AnimatorInflater.loadAnimator(context, R.animator.card_swipe_out);
                this.f15473e = AnimatorInflater.loadAnimator(context, R.animator.card_scale_in);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i11)));
    }

    public void setInitialCard(View view) {
        this.f15470b.removeAllViews();
        this.f15470b.addView(view);
    }
}
