package la;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k6 {
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static boolean a(int i11, Rect rect, Rect rect2, Rect rect3) {
        int i12;
        int i13;
        boolean zB = b(i11, rect, rect2);
        if (!b(i11, rect, rect3) && zB) {
            if (i11 == 17) {
                if (rect.left >= rect3.right) {
                    if (i11 == 17) {
                    }
                }
                return true;
            }
            if (i11 == 33) {
                if (rect.top >= rect3.bottom) {
                    if (i11 == 17) {
                    }
                }
                return true;
            }
            if (i11 == 66) {
                if (rect.right <= rect3.left) {
                    if (i11 == 17) {
                    }
                }
                return true;
            }
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            if (rect.bottom <= rect3.top) {
                if (i11 == 17 && i11 != 66) {
                    int iD = d(i11, rect, rect2);
                    if (i11 == 17) {
                        i12 = rect.left;
                        i13 = rect3.left;
                    } else if (i11 == 33) {
                        i12 = rect.top;
                        i13 = rect3.top;
                    } else if (i11 == 66) {
                        i12 = rect3.right;
                        i13 = rect.right;
                    } else {
                        if (i11 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i12 = rect3.bottom;
                        i13 = rect.bottom;
                    }
                    if (iD < Math.max(1, i12 - i13)) {
                    }
                }
            }
            return true;
            return true;
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean b(int i11, Rect rect, Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
            return false;
        }
        if (rect2.bottom >= rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean c(int i11, Rect rect, Rect rect2) {
        if (i11 == 17) {
            int i12 = rect.right;
            int i13 = rect2.right;
            if (i12 > i13 || rect.left >= i13) {
                if (rect.left > rect2.left) {
                    return true;
                }
            }
            return false;
        }
        if (i11 == 33) {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 > i15 || rect.top >= i15) {
                if (rect.top > rect2.top) {
                    return true;
                }
            }
            return false;
        }
        if (i11 == 66) {
            int i16 = rect.left;
            int i17 = rect2.left;
            if (i16 < i17 || rect.right <= i17) {
                if (rect.right < rect2.right) {
                    return true;
                }
            }
            return false;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        if (i18 < i19 || rect.bottom <= i19) {
            if (rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int d(int i11, Rect rect, Rect rect2) {
        int i12;
        int i13;
        if (i11 == 17) {
            i12 = rect.left;
            i13 = rect2.right;
        } else if (i11 == 33) {
            i12 = rect.top;
            i13 = rect2.bottom;
        } else if (i11 == 66) {
            i12 = rect2.left;
            i13 = rect.right;
        } else {
            if (i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i12 = rect2.top;
            i13 = rect.bottom;
        }
        return Math.max(0, i12 - i13);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int e(int i11, Rect rect, Rect rect2) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }
}
