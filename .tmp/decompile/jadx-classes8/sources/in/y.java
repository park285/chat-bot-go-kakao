package in;

import L00.Y0;
import an.C1579a;
import an.C1582d;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import cn.EnumC1821a;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.view.component.PlusThumbnailAspectRatioLayout;
import com.kakao.talk.bubble.plusleverage.view.content.n;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.widget.RoundedImageView;
import gC.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1560c;
import ry0.InterfaceC1569i;

/* JADX INFO: compiled from: PlusThumbnailListLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002/\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010#\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0001H\u0003¢\u0006\u0004\b#\u0010$J'\u0010*\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100J)\u00102\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b2\u00103J)\u00104\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0014\u001a\u00020\u0001H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00107R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010;\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010:R\u0014\u0010<\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0014\u0010>\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010=¨\u0006?"}, d2 = {"Lin/y;", "", "", "thumbnailCnt", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailList", "<init>", "(ILjava/util/List;)V", "Lin/y$b;", "listener", "", "k", "(Lin/y$b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "layout", "a", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V", "viewItem", "e", "(Landroid/view/ViewGroup;Ljava/lang/Object;)V", "", "onlyThumbnail", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "item", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "isTopHD", "f", "(Landroid/view/ViewGroup;ZLcom/kakao/talk/bubble/plusleverage/view/content/n;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Z)V", "thumbnailListItem", "index", "hasMore", "h", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;IZLjava/lang/Object;)V", "roundFlag", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "Landroid/widget/ImageView;", "imageView", "i", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Landroid/widget/ImageView;)V", "d", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;)V", "LgC/d$b;", "b", "(I)LgC/d$b;", "flag", "j", "(Landroid/view/ViewGroup;ILcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;)V", "l", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)V", "I", "Ljava/util/List;", "c", "viewType", "Lin/y$b;", "aspectRatioListener", "defaultRadius", "()I", "imageViewType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class y {
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int thumbnailCnt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public b aspectRatioListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int defaultRadius = (int) (14 * Resources.getSystem().getDisplayMetrics().density);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int viewType = c();

    /* JADX INFO: compiled from: PlusThumbnailListLayout.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/y$b;", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        float a(PlusThumbnail thumbnail, Object viewItem);
    }

    public y(int i, List<PlusThumbnailListItem> list) {
        this.thumbnailCnt = i;
        this.thumbnailList = list;
    }

    public static /* synthetic */ void g(y yVar, ViewGroup viewGroup, boolean z, com.kakao.talk.bubble.plusleverage.view.content.n nVar, PlusLeverageInfo plusLeverageInfo, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            plusLeverageInfo = null;
        }
        PlusLeverageInfo plusLeverageInfo2 = plusLeverageInfo;
        if ((i & 16) != 0) {
            z2 = false;
        }
        yVar.f(viewGroup, z, nVar, plusLeverageInfo2, z2);
    }

    public final void a(LayoutInflater inflater, ViewGroup layout) {
        Intrinsics.j(inflater, "inflater");
        Intrinsics.j(layout, "layout");
        int i = this.viewType;
        View viewInflate = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? null : inflater.inflate(2131558953, layout, false) : inflater.inflate(2131558954, layout, false) : inflater.inflate(2131558950, layout, false) : inflater.inflate(2131558951, layout, false) : inflater.inflate(2131558952, layout, false);
        if (viewInflate != null) {
            layout.addView(viewInflate);
        }
    }

    public final d.b b(int roundFlag) {
        return roundFlag == 1 ? d.b.TOP_LEFT : roundFlag == 2 ? d.b.TOP_RIGHT : roundFlag == 8 ? d.b.BOTTOM_LEFT : roundFlag == 4 ? d.b.BOTTOM_RIGHT : roundFlag == 3 ? d.b.TOP_ONLY : roundFlag == 12 ? d.b.BOTTOM_ONLY : roundFlag == 9 ? d.b.LEFT_ONLY : roundFlag == 6 ? d.b.RIGHT_ONLY : roundFlag == RoundedImageView.Companion.getROUND_ALL() ? d.b.NORMAL : d.b.NORMAL;
    }

    public final int c() {
        int size;
        List<PlusThumbnailListItem> list = this.thumbnailList;
        if (list != null && (size = list.size()) != 0) {
            if (size == 1) {
                return 1;
            }
            if (size != 2) {
                PlusThumbnail thumbnail = this.thumbnailList.get(0).getThumbnail();
                if (thumbnail != null) {
                    return thumbnail.getWidth() > thumbnail.getHeight() ? 4 : 5;
                }
            } else {
                PlusThumbnail thumbnail2 = this.thumbnailList.get(0).getThumbnail();
                if (thumbnail2 != null) {
                    return thumbnail2.getWidth() > thumbnail2.getHeight() ? 2 : 3;
                }
            }
        }
        return 0;
    }

    public final void d(int roundFlag, PlusThumbnail thumbnail) {
        InterfaceC1569i.a.a(C1560c.a, new NonCrashLogException("thumbnail roundFlag : " + roundFlag + "thumbnail width : " + thumbnail.getWidth() + "thumbnail height : " + thumbnail.getHeight() + "thumbnail url : " + thumbnail.getThumbnailUrl()), null, 2, null);
    }

    public final void e(ViewGroup layout, Object viewItem) {
        List<PlusThumbnailListItem> list;
        Intrinsics.j(layout, "layout");
        Intrinsics.j(viewItem, "viewItem");
        int i = this.viewType;
        if (i == 1) {
            List<PlusThumbnailListItem> list2 = this.thumbnailList;
            if (list2 != null) {
                l(layout, list2.get(0).getThumbnail(), viewItem);
                View viewFindViewById = layout.findViewById(2131367125);
                Intrinsics.i(viewFindViewById, "findViewById(...)");
                h((ViewGroup) viewFindViewById, list2.get(0), 0, false, viewItem);
                return;
            }
            return;
        }
        if (i == 2 || i == 3) {
            List<PlusThumbnailListItem> list3 = this.thumbnailList;
            if (list3 != null) {
                View viewFindViewById2 = layout.findViewById(2131367125);
                Intrinsics.i(viewFindViewById2, "findViewById(...)");
                h((ViewGroup) viewFindViewById2, list3.get(0), 0, false, viewItem);
                View viewFindViewById3 = layout.findViewById(2131367126);
                Intrinsics.i(viewFindViewById3, "findViewById(...)");
                h((ViewGroup) viewFindViewById3, list3.get(1), 1, false, viewItem);
                return;
            }
            return;
        }
        if ((i == 4 || i == 5) && (list = this.thumbnailList) != null) {
            View viewFindViewById4 = layout.findViewById(2131367125);
            Intrinsics.i(viewFindViewById4, "findViewById(...)");
            h((ViewGroup) viewFindViewById4, list.get(0), 0, false, viewItem);
            View viewFindViewById5 = layout.findViewById(2131367126);
            Intrinsics.i(viewFindViewById5, "findViewById(...)");
            h((ViewGroup) viewFindViewById5, list.get(1), 1, false, viewItem);
            View viewFindViewById6 = layout.findViewById(2131367127);
            Intrinsics.i(viewFindViewById6, "findViewById(...)");
            h((ViewGroup) viewFindViewById6, list.get(2), 2, true, viewItem);
        }
    }

    public final void f(ViewGroup layout, boolean onlyThumbnail, com.kakao.talk.bubble.plusleverage.view.content.n item, PlusLeverageInfo leverageInfo, boolean isTopHD) {
        Intrinsics.j(layout, "layout");
        int i = this.viewType;
        if (i == 1) {
            FrameLayout frameLayout = (FrameLayout) layout.findViewById(2131367125);
            if (onlyThumbnail) {
                if (isTopHD) {
                    Intrinsics.g(frameLayout);
                    List<PlusThumbnailListItem> list = this.thumbnailList;
                    j(frameLayout, 12, list != null ? list.get(0) : null);
                } else {
                    Intrinsics.g(frameLayout);
                    int round_all = RoundedImageView.Companion.getROUND_ALL();
                    List<PlusThumbnailListItem> list2 = this.thumbnailList;
                    j(frameLayout, round_all, list2 != null ? list2.get(0) : null);
                }
            } else if (isTopHD) {
                Intrinsics.g(frameLayout);
                List<PlusThumbnailListItem> list3 = this.thumbnailList;
                j(frameLayout, 0, list3 != null ? list3.get(0) : null);
            } else {
                Intrinsics.g(frameLayout);
                List<PlusThumbnailListItem> list4 = this.thumbnailList;
                j(frameLayout, 3, list4 != null ? list4.get(0) : null);
            }
            if (item != null && item.c0() && EnumC1821a.INSTANCE.c(leverageInfo) == EnumC1821a.LIST) {
                frameLayout.findViewById(2131367124).setBorderStrokeWidth(Resources.getSystem().getDisplayMetrics().density * 0.5f);
                return;
            } else {
                frameLayout.findViewById(2131367124).setBorderStrokeWidth(0.0f);
                return;
            }
        }
        if (i == 2) {
            FrameLayout frameLayout2 = (FrameLayout) layout.findViewById(2131367125);
            FrameLayout frameLayout3 = (FrameLayout) layout.findViewById(2131367126);
            if (isTopHD) {
                Intrinsics.g(frameLayout2);
                List<PlusThumbnailListItem> list5 = this.thumbnailList;
                j(frameLayout2, 0, list5 != null ? list5.get(0) : null);
            } else {
                Intrinsics.g(frameLayout2);
                List<PlusThumbnailListItem> list6 = this.thumbnailList;
                j(frameLayout2, 3, list6 != null ? list6.get(0) : null);
            }
            if (onlyThumbnail) {
                Intrinsics.g(frameLayout3);
                List<PlusThumbnailListItem> list7 = this.thumbnailList;
                j(frameLayout3, 12, list7 != null ? list7.get(1) : null);
                return;
            } else {
                Intrinsics.g(frameLayout3);
                List<PlusThumbnailListItem> list8 = this.thumbnailList;
                j(frameLayout3, 0, list8 != null ? list8.get(1) : null);
                return;
            }
        }
        if (i == 3) {
            FrameLayout frameLayout4 = (FrameLayout) layout.findViewById(2131367125);
            FrameLayout frameLayout5 = (FrameLayout) layout.findViewById(2131367126);
            if (onlyThumbnail) {
                if (isTopHD) {
                    Intrinsics.g(frameLayout4);
                    List<PlusThumbnailListItem> list9 = this.thumbnailList;
                    j(frameLayout4, 8, list9 != null ? list9.get(0) : null);
                    Intrinsics.g(frameLayout5);
                    List<PlusThumbnailListItem> list10 = this.thumbnailList;
                    j(frameLayout5, 4, list10 != null ? list10.get(1) : null);
                    return;
                }
                Intrinsics.g(frameLayout4);
                List<PlusThumbnailListItem> list11 = this.thumbnailList;
                j(frameLayout4, 9, list11 != null ? list11.get(0) : null);
                Intrinsics.g(frameLayout5);
                List<PlusThumbnailListItem> list12 = this.thumbnailList;
                j(frameLayout5, 6, list12 != null ? list12.get(1) : null);
                return;
            }
            if (isTopHD) {
                Intrinsics.g(frameLayout4);
                List<PlusThumbnailListItem> list13 = this.thumbnailList;
                j(frameLayout4, 0, list13 != null ? list13.get(0) : null);
                Intrinsics.g(frameLayout5);
                List<PlusThumbnailListItem> list14 = this.thumbnailList;
                j(frameLayout5, 0, list14 != null ? list14.get(1) : null);
                return;
            }
            Intrinsics.g(frameLayout4);
            List<PlusThumbnailListItem> list15 = this.thumbnailList;
            j(frameLayout4, 1, list15 != null ? list15.get(0) : null);
            Intrinsics.g(frameLayout5);
            List<PlusThumbnailListItem> list16 = this.thumbnailList;
            j(frameLayout5, 2, list16 != null ? list16.get(1) : null);
            return;
        }
        if (i == 4) {
            FrameLayout frameLayout6 = (FrameLayout) layout.findViewById(2131367125);
            FrameLayout frameLayout7 = (FrameLayout) layout.findViewById(2131367126);
            FrameLayout frameLayout8 = (FrameLayout) layout.findViewById(2131367127);
            if (isTopHD) {
                Intrinsics.g(frameLayout6);
                List<PlusThumbnailListItem> list17 = this.thumbnailList;
                j(frameLayout6, 0, list17 != null ? list17.get(0) : null);
            } else {
                Intrinsics.g(frameLayout6);
                List<PlusThumbnailListItem> list18 = this.thumbnailList;
                j(frameLayout6, 3, list18 != null ? list18.get(0) : null);
            }
            if (onlyThumbnail) {
                Intrinsics.g(frameLayout7);
                List<PlusThumbnailListItem> list19 = this.thumbnailList;
                j(frameLayout7, 8, list19 != null ? list19.get(1) : null);
                Intrinsics.g(frameLayout8);
                List<PlusThumbnailListItem> list20 = this.thumbnailList;
                j(frameLayout8, 4, list20 != null ? list20.get(2) : null);
                return;
            }
            Intrinsics.g(frameLayout7);
            List<PlusThumbnailListItem> list21 = this.thumbnailList;
            j(frameLayout7, 0, list21 != null ? list21.get(1) : null);
            Intrinsics.g(frameLayout8);
            List<PlusThumbnailListItem> list22 = this.thumbnailList;
            j(frameLayout8, 0, list22 != null ? list22.get(2) : null);
            return;
        }
        if (i != 5) {
            return;
        }
        FrameLayout frameLayout9 = (FrameLayout) layout.findViewById(2131367125);
        FrameLayout frameLayout10 = (FrameLayout) layout.findViewById(2131367126);
        FrameLayout frameLayout11 = (FrameLayout) layout.findViewById(2131367127);
        if (onlyThumbnail) {
            if (isTopHD) {
                Intrinsics.g(frameLayout9);
                List<PlusThumbnailListItem> list23 = this.thumbnailList;
                j(frameLayout9, 8, list23 != null ? list23.get(0) : null);
                Intrinsics.g(frameLayout10);
                List<PlusThumbnailListItem> list24 = this.thumbnailList;
                j(frameLayout10, 0, list24 != null ? list24.get(1) : null);
            } else {
                Intrinsics.g(frameLayout9);
                List<PlusThumbnailListItem> list25 = this.thumbnailList;
                j(frameLayout9, 9, list25 != null ? list25.get(0) : null);
                Intrinsics.g(frameLayout10);
                List<PlusThumbnailListItem> list26 = this.thumbnailList;
                j(frameLayout10, 2, list26 != null ? list26.get(1) : null);
            }
            Intrinsics.g(frameLayout11);
            List<PlusThumbnailListItem> list27 = this.thumbnailList;
            j(frameLayout11, 4, list27 != null ? list27.get(2) : null);
            return;
        }
        if (isTopHD) {
            Intrinsics.g(frameLayout9);
            List<PlusThumbnailListItem> list28 = this.thumbnailList;
            j(frameLayout9, 0, list28 != null ? list28.get(0) : null);
            Intrinsics.g(frameLayout10);
            List<PlusThumbnailListItem> list29 = this.thumbnailList;
            j(frameLayout10, 0, list29 != null ? list29.get(1) : null);
        } else {
            Intrinsics.g(frameLayout9);
            List<PlusThumbnailListItem> list30 = this.thumbnailList;
            j(frameLayout9, 1, list30 != null ? list30.get(0) : null);
            Intrinsics.g(frameLayout10);
            List<PlusThumbnailListItem> list31 = this.thumbnailList;
            j(frameLayout10, 2, list31 != null ? list31.get(1) : null);
        }
        Intrinsics.g(frameLayout11);
        List<PlusThumbnailListItem> list32 = this.thumbnailList;
        j(frameLayout11, 0, list32 != null ? list32.get(2) : null);
    }

    @SuppressLint({"SetTextI18n"})
    public final void h(ViewGroup layout, PlusThumbnailListItem thumbnailListItem, int index, boolean hasMore, Object viewItem) {
        View view;
        int i;
        PlusThumbnail thumbnail = thumbnailListItem.getThumbnail();
        if (thumbnail == null) {
            return;
        }
        ImageView imageView = (ImageView) layout.findViewById(2131367124);
        View viewFindViewById = layout.findViewById(2131363946);
        FrameLayout frameLayout = (FrameLayout) layout.findViewById(2131363090);
        boolean z = viewItem instanceof com.kakao.talk.bubble.plusleverage.view.content.n;
        if (z) {
            n.Companion companion = com.kakao.talk.bubble.plusleverage.view.content.n.INSTANCE;
            int iA = companion.a();
            C1582d.a aVar = C1582d.a.ThumbnailListItem;
            int i2 = index + 1;
            imageView.setTag(iA, aVar.value(i2));
            if (viewFindViewById != null) {
                viewFindViewById.setTag(companion.a(), aVar.value(i2));
            }
        } else if (viewItem instanceof Pm.e) {
            C1579a.EnumC0202a enumC0202a = C1579a.EnumC0202a.ThumbnailListItem;
            int i3 = index + 1;
            imageView.setTag(2131362048, enumC0202a.getValue(i3));
            if (viewFindViewById != null) {
                viewFindViewById.setTag(2131362048, enumC0202a.getValue(i3));
            }
        }
        if (z) {
            PlusLink link = thumbnailListItem.getLink();
            com.kakao.talk.bubble.plusleverage.view.content.n nVar = (com.kakao.talk.bubble.plusleverage.view.content.n) viewItem;
            com.kakao.talk.bubble.plusleverage.view.content.n.W0(nVar, imageView, link, false, 4, null);
            view = viewFindViewById;
            com.kakao.talk.bubble.plusleverage.view.content.n.W0(nVar, view, link, false, 4, null);
        } else {
            view = viewFindViewById;
            if (viewItem instanceof Pm.e) {
                PlusLink link2 = thumbnailListItem.getLink();
                Pm.e eVar = (Pm.e) viewItem;
                eVar.r0(imageView, link2);
                eVar.r0(view, link2);
            }
        }
        if (thumbnail.h()) {
            Intrinsics.g(frameLayout);
            s50.h.o(frameLayout);
            Intrinsics.g(imageView);
            s50.h.e(imageView);
        } else {
            Intrinsics.g(imageView);
            s50.h.o(imageView);
            Intrinsics.g(frameLayout);
            s50.h.e(frameLayout);
            if (z) {
                ((com.kakao.talk.bubble.plusleverage.view.content.n) viewItem).w0(imageView, thumbnail, thumbnail.c());
            } else if (viewItem instanceof Pm.e) {
                ((Pm.e) viewItem).j0(imageView, thumbnail, thumbnail.c());
            }
        }
        imageView.setImportantForAccessibility(2);
        if (view != null) {
            view.setImportantForAccessibility(2);
        }
        if (hasMore && (i = this.thumbnailCnt) > 3) {
            View viewFindViewById2 = layout.findViewById(2131367140);
            Intrinsics.i(viewFindViewById2, "findViewById(...)");
            s50.h.o(viewFindViewById2);
            ((TextView) layout.findViewById(2131367141)).setText("+" + (i - 3));
            return;
        }
        if (thumbnail.i()) {
            View viewFindViewById3 = layout.findViewById(2131364364);
            Intrinsics.i(viewFindViewById3, "findViewById(...)");
            s50.h.o(viewFindViewById3);
        } else if (thumbnail.b() > 0) {
            View viewFindViewById4 = layout.findViewById(2131365822);
            Intrinsics.i(viewFindViewById4, "findViewById(...)");
            s50.h.o(viewFindViewById4);
            TextView textView = (TextView) layout.findViewById(2131367582);
            Intrinsics.g(textView);
            s50.h.o(textView);
            textView.setText(Y0.a.i(thumbnail.b()));
        }
    }

    public final void i(int roundFlag, PlusThumbnail thumbnail, ImageView imageView) {
        if (thumbnail.i() || thumbnail.b() > 0) {
            if (thumbnail.getWidth() <= 0 || thumbnail.getHeight() <= 0) {
                d(roundFlag, thumbnail);
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(thumbnail.getWidth(), thumbnail.getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawColor(-16777216);
            gC.d dVar = new gC.d(imageView.getResources(), bitmapCreateBitmap, this.defaultRadius);
            if (roundFlag != 0) {
                dVar.n(b(roundFlag));
            }
            imageView.setBackground(dVar);
        }
    }

    public final void j(ViewGroup layout, int flag, PlusThumbnailListItem thumbnailListItem) {
        PlusThumbnail thumbnail;
        RoundedImageView roundedImageViewFindViewById = layout.findViewById(2131367124);
        if (thumbnailListItem != null && (thumbnail = thumbnailListItem.getThumbnail()) != null) {
            Intrinsics.g(roundedImageViewFindViewById);
            i(flag, thumbnail, roundedImageViewFindViewById);
        }
        if (flag != 0) {
            roundedImageViewFindViewById.updateRadius(this.defaultRadius);
            roundedImageViewFindViewById.setRound(flag);
        }
        RoundedImageView roundedImageViewFindViewById2 = layout.findViewById(2131363946);
        if (roundedImageViewFindViewById2 == null || flag == 0) {
            return;
        }
        roundedImageViewFindViewById2.updateRadius(this.defaultRadius);
        roundedImageViewFindViewById2.setRound(flag);
    }

    public final void k(b listener) {
        Intrinsics.j(listener, "listener");
        this.aspectRatioListener = listener;
    }

    public final void l(ViewGroup layout, PlusThumbnail thumbnail, Object viewItem) {
        b bVar = this.aspectRatioListener;
        ((PlusThumbnailAspectRatioLayout) layout.findViewById(2131367122)).setAspectRatio(bVar != null ? bVar.a(thumbnail, viewItem) : 1.0f);
    }
}
