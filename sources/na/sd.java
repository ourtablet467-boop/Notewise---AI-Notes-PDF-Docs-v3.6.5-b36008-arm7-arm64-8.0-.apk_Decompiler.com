package na;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class sd {
    public static g5.s1 a(g5.s1 s1Var, List list, int i11, int i12) {
        int bottom;
        int iAbs;
        int top;
        int iAbs2;
        int left;
        int iAbs3;
        int right;
        int iAbs4;
        int width = s1Var.f20180a.getWidth() + i11;
        View view = s1Var.f20180a;
        int height = view.getHeight() + i12;
        int left2 = i11 - view.getLeft();
        int top2 = i12 - view.getTop();
        int size = list.size();
        int width2 = (int) (((double) view.getWidth()) * 0.75d);
        int height2 = (int) (0.75d * ((double) view.getHeight()));
        g5.s1 s1Var2 = null;
        int i13 = -1;
        for (int i14 = 0; i14 < size; i14++) {
            g5.s1 s1Var3 = (g5.s1) list.get(i14);
            if (left2 > 0 && (right = (s1Var3.f20180a.getRight() - width) - width2) < 0 && s1Var3.f20180a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i13) {
                s1Var2 = s1Var3;
                i13 = iAbs4;
            }
            if (left2 < 0 && (left = (s1Var3.f20180a.getLeft() - i11) + width2) > 0 && s1Var3.f20180a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i13) {
                s1Var2 = s1Var3;
                i13 = iAbs3;
            }
            if (top2 < 0 && (top = (s1Var3.f20180a.getTop() - i12) + height2) > 0 && s1Var3.f20180a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i13) {
                s1Var2 = s1Var3;
                i13 = iAbs2;
            }
            if (top2 > 0 && (bottom = (s1Var3.f20180a.getBottom() - height) - height2) < 0 && s1Var3.f20180a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i13) {
                s1Var2 = s1Var3;
                i13 = iAbs;
            }
        }
        return s1Var2;
    }
}
