package es;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.activity.chatroom.chatlog.view.ChatLogRecyclerView;
import com.kakao.talk.activity.chatroom.input.modality.widget.ModalityPanelLayout;
import com.kakao.talk.activity.chatroom.linkify.LinkifyRiveContainer;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: renamed from: es.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2463x1 implements H5.a {
    public final ViewStub A;
    public final ViewStub B;
    public final FrameLayout C;
    public final ViewStub D;
    public final FrameLayout E;
    public final ModalityPanelLayout F;
    public final ViewStub G;
    public final ViewStub H;
    public final ViewStub I;
    public final ViewStub J;
    public final ViewStub K;
    public final LinkifyRiveContainer L;
    public final ViewStub M;
    public final ViewStub N;
    public final ViewStub O;
    public final ViewStub P;
    public final ViewStub Q;
    public final ViewStub R;
    public final ViewStub S;
    public final ViewStub T;
    public final Guideline U;
    public final ViewStub V;
    public final ViewStub W;
    public final ConstraintLayout a;
    public final TdAppBar b;
    public final ImageView c;
    public final ViewStub d;
    public final Guideline e;
    public final TextView f;
    public final ChatLogRecyclerView g;
    public final C2409u1 h;
    public final FrameLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final ViewStub l;
    public final C2432v6 m;
    public final C2450w6 n;
    public final C2468x6 o;
    public final C2486y6 p;
    public final C2504z6 q;
    public final LinearLayout r;
    public final ViewStub s;
    public final ViewStub t;
    public final ViewStub u;
    public final ViewStub v;
    public final ViewStub w;
    public final ThemeLinearLayout x;
    public final ViewStub y;
    public final ViewStub z;

    public C2463x1(ConstraintLayout constraintLayout, TdAppBar tdAppBar, ImageView imageView, ViewStub viewStub, Guideline guideline, TextView textView, ChatLogRecyclerView chatLogRecyclerView, C2409u1 c2409u1, FrameLayout frameLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ViewStub viewStub2, C2432v6 c2432v6, C2450w6 c2450w6, C2468x6 c2468x6, C2486y6 c2486y6, C2504z6 c2504z6, LinearLayout linearLayout, ViewStub viewStub3, ViewStub viewStub4, ViewStub viewStub5, ViewStub viewStub6, ViewStub viewStub7, ThemeLinearLayout themeLinearLayout, ViewStub viewStub8, ViewStub viewStub9, ViewStub viewStub10, ViewStub viewStub11, FrameLayout frameLayout2, ViewStub viewStub12, FrameLayout frameLayout3, ModalityPanelLayout modalityPanelLayout, ViewStub viewStub13, ViewStub viewStub14, ViewStub viewStub15, ViewStub viewStub16, ViewStub viewStub17, LinkifyRiveContainer linkifyRiveContainer, ViewStub viewStub18, ViewStub viewStub19, ViewStub viewStub20, ViewStub viewStub21, ViewStub viewStub22, ViewStub viewStub23, ViewStub viewStub24, ViewStub viewStub25, Guideline guideline2, ViewStub viewStub26, ViewStub viewStub27) {
        this.a = constraintLayout;
        this.b = tdAppBar;
        this.c = imageView;
        this.d = viewStub;
        this.e = guideline;
        this.f = textView;
        this.g = chatLogRecyclerView;
        this.h = c2409u1;
        this.i = frameLayout;
        this.j = constraintLayout2;
        this.k = constraintLayout3;
        this.l = viewStub2;
        this.m = c2432v6;
        this.n = c2450w6;
        this.o = c2468x6;
        this.p = c2486y6;
        this.q = c2504z6;
        this.r = linearLayout;
        this.s = viewStub3;
        this.t = viewStub4;
        this.u = viewStub5;
        this.v = viewStub6;
        this.w = viewStub7;
        this.x = themeLinearLayout;
        this.y = viewStub8;
        this.z = viewStub9;
        this.A = viewStub10;
        this.B = viewStub11;
        this.C = frameLayout2;
        this.D = viewStub12;
        this.E = frameLayout3;
        this.F = modalityPanelLayout;
        this.G = viewStub13;
        this.H = viewStub14;
        this.I = viewStub15;
        this.J = viewStub16;
        this.K = viewStub17;
        this.L = linkifyRiveContainer;
        this.M = viewStub18;
        this.N = viewStub19;
        this.O = viewStub20;
        this.P = viewStub21;
        this.Q = viewStub22;
        this.R = viewStub23;
        this.S = viewStub24;
        this.T = viewStub25;
        this.U = guideline2;
        this.V = viewStub26;
        this.W = viewStub27;
    }

    public static C2463x1 a(View view) {
        int i = 2131362077;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362077);
        if (tdAppBar != null) {
            i = 2131362200;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362200);
            if (imageView != null) {
                i = 2131362225;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131362225);
                if (viewStub != null) {
                    i = 2131362294;
                    Guideline guidelineA = H5.b.a(view, 2131362294);
                    if (guidelineA != null) {
                        i = 2131362647;
                        TextView textView = (TextView) H5.b.a(view, 2131362647);
                        if (textView != null) {
                            i = 2131362648;
                            ChatLogRecyclerView chatLogRecyclerViewA = H5.b.a(view, 2131362648);
                            if (chatLogRecyclerViewA != null) {
                                i = 2131362652;
                                View viewA = H5.b.a(view, 2131362652);
                                if (viewA != null) {
                                    C2409u1 c2409u1A = C2409u1.a(viewA);
                                    i = 2131362658;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362658);
                                    if (frameLayout != null) {
                                        i = 2131362660;
                                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362660);
                                        if (constraintLayoutA != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i = 2131362677;
                                            ViewStub viewStub2 = (ViewStub) H5.b.a(view, 2131362677);
                                            if (viewStub2 != null) {
                                                i = 2131363996;
                                                View viewA2 = H5.b.a(view, 2131363996);
                                                if (viewA2 != null) {
                                                    C2432v6 c2432v6A = C2432v6.a(viewA2);
                                                    i = 2131363997;
                                                    View viewA3 = H5.b.a(view, 2131363997);
                                                    if (viewA3 != null) {
                                                        C2450w6 c2450w6A = C2450w6.a(viewA3);
                                                        i = 2131363998;
                                                        View viewA4 = H5.b.a(view, 2131363998);
                                                        if (viewA4 != null) {
                                                            C2468x6 c2468x6A = C2468x6.a(viewA4);
                                                            i = 2131363999;
                                                            View viewA5 = H5.b.a(view, 2131363999);
                                                            if (viewA5 != null) {
                                                                C2486y6 c2486y6A = C2486y6.a(viewA5);
                                                                i = 2131364000;
                                                                View viewA6 = H5.b.a(view, 2131364000);
                                                                if (viewA6 != null) {
                                                                    C2504z6 c2504z6A = C2504z6.a(viewA6);
                                                                    i = 2131364434;
                                                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364434);
                                                                    if (linearLayout != null) {
                                                                        i = 2131364438;
                                                                        ViewStub viewStub3 = (ViewStub) H5.b.a(view, 2131364438);
                                                                        if (viewStub3 != null) {
                                                                            i = 2131364440;
                                                                            ViewStub viewStub4 = (ViewStub) H5.b.a(view, 2131364440);
                                                                            if (viewStub4 != null) {
                                                                                i = 2131364442;
                                                                                ViewStub viewStub5 = (ViewStub) H5.b.a(view, 2131364442);
                                                                                if (viewStub5 != null) {
                                                                                    i = 2131364443;
                                                                                    ViewStub viewStub6 = (ViewStub) H5.b.a(view, 2131364443);
                                                                                    if (viewStub6 != null) {
                                                                                        i = 2131364445;
                                                                                        ViewStub viewStub7 = (ViewStub) H5.b.a(view, 2131364445);
                                                                                        if (viewStub7 != null) {
                                                                                            i = 2131364446;
                                                                                            ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131364446);
                                                                                            if (themeLinearLayoutA != null) {
                                                                                                i = 2131364448;
                                                                                                ViewStub viewStub8 = (ViewStub) H5.b.a(view, 2131364448);
                                                                                                if (viewStub8 != null) {
                                                                                                    i = 2131364449;
                                                                                                    ViewStub viewStub9 = (ViewStub) H5.b.a(view, 2131364449);
                                                                                                    if (viewStub9 != null) {
                                                                                                        i = 2131364451;
                                                                                                        ViewStub viewStub10 = (ViewStub) H5.b.a(view, 2131364451);
                                                                                                        if (viewStub10 != null) {
                                                                                                            i = 2131364596;
                                                                                                            ViewStub viewStub11 = (ViewStub) H5.b.a(view, 2131364596);
                                                                                                            if (viewStub11 != null) {
                                                                                                                i = 2131365084;
                                                                                                                FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365084);
                                                                                                                if (frameLayout2 != null) {
                                                                                                                    i = 2131365243;
                                                                                                                    ViewStub viewStub12 = (ViewStub) H5.b.a(view, 2131365243);
                                                                                                                    if (viewStub12 != null) {
                                                                                                                        i = 2131365303;
                                                                                                                        FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, 2131365303);
                                                                                                                        if (frameLayout3 != null) {
                                                                                                                            i = 2131365304;
                                                                                                                            ModalityPanelLayout modalityPanelLayoutA = H5.b.a(view, 2131365304);
                                                                                                                            if (modalityPanelLayoutA != null) {
                                                                                                                                i = 2131365585;
                                                                                                                                ViewStub viewStub13 = (ViewStub) H5.b.a(view, 2131365585);
                                                                                                                                if (viewStub13 != null) {
                                                                                                                                    i = 2131365625;
                                                                                                                                    ViewStub viewStub14 = (ViewStub) H5.b.a(view, 2131365625);
                                                                                                                                    if (viewStub14 != null) {
                                                                                                                                        i = 2131365644;
                                                                                                                                        ViewStub viewStub15 = (ViewStub) H5.b.a(view, 2131365644);
                                                                                                                                        if (viewStub15 != null) {
                                                                                                                                            i = 2131365847;
                                                                                                                                            ViewStub viewStub16 = (ViewStub) H5.b.a(view, 2131365847);
                                                                                                                                            if (viewStub16 != null) {
                                                                                                                                                i = 2131365855;
                                                                                                                                                ViewStub viewStub17 = (ViewStub) H5.b.a(view, 2131365855);
                                                                                                                                                if (viewStub17 != null) {
                                                                                                                                                    i = 2131366255;
                                                                                                                                                    LinkifyRiveContainer linkifyRiveContainerA = H5.b.a(view, 2131366255);
                                                                                                                                                    if (linkifyRiveContainerA != null) {
                                                                                                                                                        i = 2131366376;
                                                                                                                                                        ViewStub viewStub18 = (ViewStub) H5.b.a(view, 2131366376);
                                                                                                                                                        if (viewStub18 != null) {
                                                                                                                                                            i = 2131366402;
                                                                                                                                                            ViewStub viewStub19 = (ViewStub) H5.b.a(view, 2131366402);
                                                                                                                                                            if (viewStub19 != null) {
                                                                                                                                                                i = 2131366457;
                                                                                                                                                                ViewStub viewStub20 = (ViewStub) H5.b.a(view, 2131366457);
                                                                                                                                                                if (viewStub20 != null) {
                                                                                                                                                                    i = 2131366526;
                                                                                                                                                                    ViewStub viewStub21 = (ViewStub) H5.b.a(view, 2131366526);
                                                                                                                                                                    if (viewStub21 != null) {
                                                                                                                                                                        i = 2131366557;
                                                                                                                                                                        ViewStub viewStub22 = (ViewStub) H5.b.a(view, 2131366557);
                                                                                                                                                                        if (viewStub22 != null) {
                                                                                                                                                                            i = 2131366625;
                                                                                                                                                                            ViewStub viewStub23 = (ViewStub) H5.b.a(view, 2131366625);
                                                                                                                                                                            if (viewStub23 != null) {
                                                                                                                                                                                i = 2131366786;
                                                                                                                                                                                ViewStub viewStub24 = (ViewStub) H5.b.a(view, 2131366786);
                                                                                                                                                                                if (viewStub24 != null) {
                                                                                                                                                                                    i = 2131366946;
                                                                                                                                                                                    ViewStub viewStub25 = (ViewStub) H5.b.a(view, 2131366946);
                                                                                                                                                                                    if (viewStub25 != null) {
                                                                                                                                                                                        i = 2131367215;
                                                                                                                                                                                        Guideline guidelineA2 = H5.b.a(view, 2131367215);
                                                                                                                                                                                        if (guidelineA2 != null) {
                                                                                                                                                                                            i = 2131367777;
                                                                                                                                                                                            ViewStub viewStub26 = (ViewStub) H5.b.a(view, 2131367777);
                                                                                                                                                                                            if (viewStub26 != null) {
                                                                                                                                                                                                i = 2131367884;
                                                                                                                                                                                                ViewStub viewStub27 = (ViewStub) H5.b.a(view, 2131367884);
                                                                                                                                                                                                if (viewStub27 != null) {
                                                                                                                                                                                                    return new C2463x1(constraintLayout, tdAppBar, imageView, viewStub, guidelineA, textView, chatLogRecyclerViewA, c2409u1A, frameLayout, constraintLayoutA, constraintLayout, viewStub2, c2432v6A, c2450w6A, c2468x6A, c2486y6A, c2504z6A, linearLayout, viewStub3, viewStub4, viewStub5, viewStub6, viewStub7, themeLinearLayoutA, viewStub8, viewStub9, viewStub10, viewStub11, frameLayout2, viewStub12, frameLayout3, modalityPanelLayoutA, viewStub13, viewStub14, viewStub15, viewStub16, viewStub17, linkifyRiveContainerA, viewStub18, viewStub19, viewStub20, viewStub21, viewStub22, viewStub23, viewStub24, viewStub25, guidelineA2, viewStub26, viewStub27);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
