package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f2847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t1 f2849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k2 f2850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j2 f2851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u1 f2852j;
    public final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2853l;

    public j0(String str, String str2, String str3, long j11, Long l11, boolean z5, t1 t1Var, k2 k2Var, j2 j2Var, u1 u1Var, List list, int i11) {
        this.f2843a = str;
        this.f2844b = str2;
        this.f2845c = str3;
        this.f2846d = j11;
        this.f2847e = l11;
        this.f2848f = z5;
        this.f2849g = t1Var;
        this.f2850h = k2Var;
        this.f2851i = j2Var;
        this.f2852j = u1Var;
        this.k = list;
        this.f2853l = i11;
    }

    @Override // be.l2
    public final i0 a() {
        i0 i0Var = new i0();
        i0Var.f2818a = this.f2843a;
        i0Var.f2819b = this.f2844b;
        i0Var.f2820c = this.f2845c;
        i0Var.f2821d = this.f2846d;
        i0Var.f2822e = this.f2847e;
        i0Var.f2823f = this.f2848f;
        i0Var.f2824g = this.f2849g;
        i0Var.f2825h = this.f2850h;
        i0Var.f2826i = this.f2851i;
        i0Var.f2827j = this.f2852j;
        i0Var.k = this.k;
        i0Var.f2828l = this.f2853l;
        i0Var.f2829m = (byte) 7;
        return i0Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    public final boolean equals(Object obj) {
        Long l11;
        k2 k2Var;
        j2 j2Var;
        u1 u1Var;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l2) {
            j0 j0Var = (j0) ((l2) obj);
            List list2 = j0Var.k;
            u1 u1Var2 = j0Var.f2852j;
            j2 j2Var2 = j0Var.f2851i;
            k2 k2Var2 = j0Var.f2850h;
            Long l12 = j0Var.f2847e;
            String str = j0Var.f2845c;
            if (this.f2843a.equals(j0Var.f2843a) && this.f2844b.equals(j0Var.f2844b)) {
                String str2 = this.f2845c;
                if (str2 == null) {
                    if (str == null) {
                        if (this.f2846d == j0Var.f2846d) {
                            l11 = this.f2847e;
                            if (l11 == null) {
                                if (l12 == null) {
                                    if (this.f2848f == j0Var.f2848f && this.f2849g.equals(j0Var.f2849g)) {
                                        k2Var = this.f2850h;
                                        if (k2Var == null) {
                                            if (k2Var2 == null) {
                                                j2Var = this.f2851i;
                                                if (j2Var == null) {
                                                    if (j2Var2 == null) {
                                                        u1Var = this.f2852j;
                                                        if (u1Var == null) {
                                                            if (u1Var2 == null) {
                                                                list = this.k;
                                                                if (list == null) {
                                                                    if (list2 == null) {
                                                                        if (this.f2853l == j0Var.f2853l) {
                                                                            return true;
                                                                        }
                                                                    }
                                                                } else if (list.equals(list2)) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            }
                                                        } else if (u1Var.equals(u1Var2)) {
                                                            list = this.k;
                                                            if (list == null) {
                                                                if (list2 == null) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            } else if (list.equals(list2)) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (j2Var.equals(j2Var2)) {
                                                    u1Var = this.f2852j;
                                                    if (u1Var == null) {
                                                        if (u1Var2 == null) {
                                                            list = this.k;
                                                            if (list == null) {
                                                                if (list2 == null) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            } else if (list.equals(list2)) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        }
                                                    } else if (u1Var.equals(u1Var2)) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (k2Var.equals(k2Var2)) {
                                            j2Var = this.f2851i;
                                            if (j2Var == null) {
                                                if (j2Var2 == null) {
                                                    u1Var = this.f2852j;
                                                    if (u1Var == null) {
                                                        if (u1Var2 == null) {
                                                            list = this.k;
                                                            if (list == null) {
                                                                if (list2 == null) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            } else if (list.equals(list2)) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        }
                                                    } else if (u1Var.equals(u1Var2)) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (j2Var.equals(j2Var2)) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (l11.equals(l12)) {
                                if (this.f2848f == j0Var.f2848f) {
                                    k2Var = this.f2850h;
                                    if (k2Var == null) {
                                        if (k2Var2 == null) {
                                            j2Var = this.f2851i;
                                            if (j2Var == null) {
                                                if (j2Var2 == null) {
                                                    u1Var = this.f2852j;
                                                    if (u1Var == null) {
                                                        if (u1Var2 == null) {
                                                            list = this.k;
                                                            if (list == null) {
                                                                if (list2 == null) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            } else if (list.equals(list2)) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        }
                                                    } else if (u1Var.equals(u1Var2)) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (j2Var.equals(j2Var2)) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (k2Var.equals(k2Var2)) {
                                        j2Var = this.f2851i;
                                        if (j2Var == null) {
                                            if (j2Var2 == null) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (j2Var.equals(j2Var2)) {
                                            u1Var = this.f2852j;
                                            if (u1Var == null) {
                                                if (u1Var2 == null) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            } else if (u1Var.equals(u1Var2)) {
                                                list = this.k;
                                                if (list == null) {
                                                    if (list2 == null) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (list.equals(list2)) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (str2.equals(str)) {
                    if (this.f2846d == j0Var.f2846d) {
                        l11 = this.f2847e;
                        if (l11 == null) {
                            if (l12 == null) {
                                if (this.f2848f == j0Var.f2848f) {
                                    k2Var = this.f2850h;
                                    if (k2Var == null) {
                                        if (k2Var2 == null) {
                                            j2Var = this.f2851i;
                                            if (j2Var == null) {
                                                if (j2Var2 == null) {
                                                    u1Var = this.f2852j;
                                                    if (u1Var == null) {
                                                        if (u1Var2 == null) {
                                                            list = this.k;
                                                            if (list == null) {
                                                                if (list2 == null) {
                                                                    if (this.f2853l == j0Var.f2853l) {
                                                                        return true;
                                                                    }
                                                                }
                                                            } else if (list.equals(list2)) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        }
                                                    } else if (u1Var.equals(u1Var2)) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (j2Var.equals(j2Var2)) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (k2Var.equals(k2Var2)) {
                                        j2Var = this.f2851i;
                                        if (j2Var == null) {
                                            if (j2Var2 == null) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (j2Var.equals(j2Var2)) {
                                            u1Var = this.f2852j;
                                            if (u1Var == null) {
                                                if (u1Var2 == null) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            } else if (u1Var.equals(u1Var2)) {
                                                list = this.k;
                                                if (list == null) {
                                                    if (list2 == null) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (list.equals(list2)) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (l11.equals(l12)) {
                            if (this.f2848f == j0Var.f2848f) {
                                k2Var = this.f2850h;
                                if (k2Var == null) {
                                    if (k2Var2 == null) {
                                        j2Var = this.f2851i;
                                        if (j2Var == null) {
                                            if (j2Var2 == null) {
                                                u1Var = this.f2852j;
                                                if (u1Var == null) {
                                                    if (u1Var2 == null) {
                                                        list = this.k;
                                                        if (list == null) {
                                                            if (list2 == null) {
                                                                if (this.f2853l == j0Var.f2853l) {
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (list.equals(list2)) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                } else if (u1Var.equals(u1Var2)) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (j2Var.equals(j2Var2)) {
                                            u1Var = this.f2852j;
                                            if (u1Var == null) {
                                                if (u1Var2 == null) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            } else if (u1Var.equals(u1Var2)) {
                                                list = this.k;
                                                if (list == null) {
                                                    if (list2 == null) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (list.equals(list2)) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (k2Var.equals(k2Var2)) {
                                    j2Var = this.f2851i;
                                    if (j2Var == null) {
                                        if (j2Var2 == null) {
                                            u1Var = this.f2852j;
                                            if (u1Var == null) {
                                                if (u1Var2 == null) {
                                                    list = this.k;
                                                    if (list == null) {
                                                        if (list2 == null) {
                                                            if (this.f2853l == j0Var.f2853l) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (list.equals(list2)) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            } else if (u1Var.equals(u1Var2)) {
                                                list = this.k;
                                                if (list == null) {
                                                    if (list2 == null) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (list.equals(list2)) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (j2Var.equals(j2Var2)) {
                                        u1Var = this.f2852j;
                                        if (u1Var == null) {
                                            if (u1Var2 == null) {
                                                list = this.k;
                                                if (list == null) {
                                                    if (list2 == null) {
                                                        if (this.f2853l == j0Var.f2853l) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (list.equals(list2)) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        } else if (u1Var.equals(u1Var2)) {
                                            list = this.k;
                                            if (list == null) {
                                                if (list2 == null) {
                                                    if (this.f2853l == j0Var.f2853l) {
                                                        return true;
                                                    }
                                                }
                                            } else if (list.equals(list2)) {
                                                if (this.f2853l == j0Var.f2853l) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f2843a.hashCode() ^ 1000003) * 1000003) ^ this.f2844b.hashCode()) * 1000003;
        int iHashCode2 = 0;
        String str = this.f2845c;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j11 = this.f2846d;
        int i11 = (((iHashCode ^ iHashCode3) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        Long l11 = this.f2847e;
        int iHashCode4 = (((((i11 ^ (l11 == null ? 0 : l11.hashCode())) * 1000003) ^ (this.f2848f ? 1231 : 1237)) * 1000003) ^ this.f2849g.hashCode()) * 1000003;
        k2 k2Var = this.f2850h;
        int iHashCode5 = (iHashCode4 ^ (k2Var == null ? 0 : k2Var.hashCode())) * 1000003;
        j2 j2Var = this.f2851i;
        int iHashCode6 = (iHashCode5 ^ (j2Var == null ? 0 : j2Var.hashCode())) * 1000003;
        u1 u1Var = this.f2852j;
        int iHashCode7 = (iHashCode6 ^ (u1Var == null ? 0 : u1Var.hashCode())) * 1000003;
        List list = this.k;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return ((iHashCode7 ^ iHashCode2) * 1000003) ^ this.f2853l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f2843a);
        sb2.append(", identifier=");
        sb2.append(this.f2844b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f2845c);
        sb2.append(", startedAt=");
        sb2.append(this.f2846d);
        sb2.append(", endedAt=");
        sb2.append(this.f2847e);
        sb2.append(", crashed=");
        sb2.append(this.f2848f);
        sb2.append(", app=");
        sb2.append(this.f2849g);
        sb2.append(", user=");
        sb2.append(this.f2850h);
        sb2.append(", os=");
        sb2.append(this.f2851i);
        sb2.append(", device=");
        sb2.append(this.f2852j);
        sb2.append(", events=");
        sb2.append(this.k);
        sb2.append(", generatorType=");
        return a2.b.g(this.f2853l, "}", sb2);
    }
}
